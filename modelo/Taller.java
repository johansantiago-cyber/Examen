package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Taller {
    private ArrayList<Mecanico> mecanicos;
    private ArrayList<Orden> ordenes;
    private int consecutivo;

    public Taller() {
        mecanicos = new ArrayList<>();
        ordenes = new ArrayList<>();
        consecutivo = 1;
    }

    private Mecanico buscarMecanico(String codigo) {
        for (Mecanico m : mecanicos) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) {
                return m;
            }
        }
        return null;
    }

    private boolean existePlaca(String placa) {
        for (Orden o : ordenes) {
            if (o.getPlaca().equalsIgnoreCase(placa)) {
                return true;
            }
        }
        return false;
    }

    private boolean especialidadValida(String especialidad) {
        return especialidad.equals("MOTOR") || especialidad.equals("FRENOS") || especialidad.equals("ELECTRICO");
    }

    private Mecanico buscarMejorMecanico(Orden orden) {
        Mecanico mejor = null;
        for (Mecanico m : mecanicos) {
            if (m.getEstado().equals("DISPONIBLE")
                    && m.getEspecialidad().equals(orden.getEspecialidad())
                    && m.getOrdenes().size() < m.getMaxOrdenes()
                    && (orden.getCilindraje() <= 600 || m.getNivel().equals("SENIOR"))) {
                if (mejor == null || m.getOrdenes().size() < mejor.getOrdenes().size()) {
                    mejor = m;
                }
            }
        }
        return mejor;
    }

    private String listar(ArrayList<Orden> lista) {
        if (lista.isEmpty()) {
            return "ninguna";
        }
        String r = "";
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) {
                r += ", ";
            }
            r += lista.get(i).getNumero() + " (" + lista.get(i).getPlaca() + ")";
        }
        return r;
    }


    // RF1. Mecanicos - boton "Registrar mecanico"
    public String registrarMecanico(String codigo, String nombre, String especialidad, String nivel, int maxOrdenes) {
        if (codigo.isEmpty() || nombre.isEmpty()) {
            return "ERROR: el codigo y el nombre son obligatorios";
        }
        if (buscarMecanico(codigo) != null) {
            return "ERROR: el mecanico " + codigo + " ya existe";
        }
        if (!especialidadValida(especialidad)) {
            return "ERROR: la especialidad debe ser MOTOR, FRENOS o ELECTRICO";
        }
        if (!nivel.equals("JUNIOR") && !nivel.equals("SENIOR")) {
            return "ERROR: el nivel debe ser JUNIOR o SENIOR";
        }
        if (maxOrdenes < 1 || maxOrdenes > 8) {
            return "ERROR: el maximo de ordenes debe estar entre 1 y 8";
        }
        
        mecanicos.add(new Mecanico(codigo, nombre, especialidad, nivel, maxOrdenes));
        return "MECANICO REGISTRADO\n" + codigo + " | " + nombre + " | " + especialidad + " | " + nivel
                + " | max " + maxOrdenes + " | DISPONIBLE";
    }
    // RF1. Mecanicos - boton "Ver estado"
    public String verEstado() {
        if (mecanicos.isEmpty() && ordenes.isEmpty()) {
            return "No hay mecanicos ni ordenes";
        }
        String r = "MECANICOS";
        for (Mecanico m : mecanicos) {
            r += "\n" + m.getCodigo() + " - " + m.getNombre() + " [" + m.getEstado() + "] " + m.getEspecialidad()
                    + " " + m.getNivel() + " ordenes " + m.getOrdenes().size() + "/" + m.getMaxOrdenes();
            r += "\n   Ordenes: " + listar(m.getOrdenes());
        }
        ArrayList<Orden> enEspera = new ArrayList<>();
        for (Orden o : ordenes) {
            if (o.getEstado().equals("EN ESPERA")) {
                enEspera.add(o);
            }
        }
        r += "\nEN ESPERA: " + listar(enEspera);
        return r;
    }
    // RF2. Registrar orden - boton "Registrar orden"
    public String registrarOrden(String placa, String cliente, int cilindraje, String especialidad) {
        if (placa.isEmpty() || cliente.isEmpty()) {
            return "ERROR: la placa y el cliente son obligatorios";
        }
        if (existePlaca(placa)) {
            return "ERROR: la placa " + placa + " ya esta registrada";
        }
        if (cilindraje < 50 && cilindraje > 1500) {
            return "ERROR: el cilindraje debe estar entre 50 y 1500";
        }
        if (!especialidadValida(especialidad)) {
            return "ERROR: la especialidad debe ser MOTOR, FRENOS o ELECTRICO";
        }
        Orden orden = new Orden(consecutivo, placa, cliente, cilindraje, especialidad);
        consecutivo++;
        ordenes.add(orden);
        Mecanico mecanico = buscarMejorMecanico(orden);
        if (mecanico == null) {
            return "ORDEN EN ESPERA\n" + orden.getNumero() + " (" + placa + ") no tiene mecanico disponible";
        }
        orden.setMecanico(mecanico);
        orden.setEstado("ASIGNADA");
        mecanico.getOrdenes().add(orden);
        return "ORDEN ASIGNADA\n" + orden.getNumero() + " (" + placa + ") -> " + mecanico.getNombre()
                + " (" + mecanico.getOrdenes().size() + "/" + mecanico.getMaxOrdenes() + ")";
    }
    // RF3. Incapacidad de mecanico - boton "Registrar incapacidad"
    public String incapacitarMecanico(String codigo) {
        Mecanico mecanico = buscarMecanico(codigo);
        if (mecanico == null) {
            return "ERROR: el mecanico " + codigo + " no existe";
        }
        if (mecanico.getEstado().equals("INCAPACITADO")) {
            return "ERROR: el mecanico " + mecanico.getNombre() + " ya esta incapacitado";
        }
        mecanico.setEstado("INCAPACITADO");
        ArrayList<Orden> copia = new ArrayList<>(mecanico.getOrdenes());
        mecanico.getOrdenes().clear();
        int reasignadas = 0;
        int enEspera = 0;
        String r = "MECANICO INCAPACITADO: " + mecanico.getNombre();
        for (Orden o : copia) {
            Mecanico destino = buscarMejorMecanico(o);
            if (destino != null) {
                o.setMecanico(destino);
                o.setEstado("REASIGNADA");
                destino.getOrdenes().add(o);
                reasignadas++;
                r += "\n" + o.getNumero() + " (" + o.getPlaca() + ") pasa a " + destino.getNombre();
            } else {
                o.setMecanico(null);
                o.setEstado("EN ESPERA");
                enEspera++;
                r += "\n" + o.getNumero() + " (" + o.getPlaca() + ") queda en espera";
            }
        }
        return r + "\nReasignadas: " + reasignadas + " | En espera: " + enEspera;
    }
}
