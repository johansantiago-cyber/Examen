package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Taller;
import vista.VentanaMotoTaller;

/**
 * Controlador. ENTREGADO POR EL DOCENTE: no necesita modificarlo.
 * Lee los datos de la ventana, llama al modelo y muestra lo que el modelo responde.
 * Si un campo numerico no es un numero, se envia -1 al modelo: el modelo debe rechazarlo.
 */
public class ControladorMotoTaller implements ActionListener {

    private Taller modelo;
    private VentanaMotoTaller vista;

    public ControladorMotoTaller(Taller modelo, VentanaMotoTaller vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.agregarOyente(this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "REGISTRAR_MECANICO":
                vista.mostrar(modelo.registrarMecanico(vista.getCodigo(), vista.getNombre(), vista.getEspecialidad(), vista.getNivel(), leerEntero(vista.getMaxOrdenes())));
                break;
            case "VER_ESTADO":
                vista.mostrar(modelo.verEstado());
                break;
            case "REGISTRAR_ORDEN":
                vista.mostrar(modelo.registrarOrden(vista.getPlaca(), vista.getCliente(), leerEntero(vista.getCilindraje()), vista.getEspOrden()));
                break;
            case "INCAPACITAR":
                vista.mostrar(modelo.incapacitarMecanico(vista.getCodigoIncapacidad()));
                break;
        }
    }

    private int leerEntero(String texto) {
        System.out.println("Implementar leerEntero");
        return -1;
    }

    private double leerDecimal(String texto) {
        if (texto.isEmpty()) return -1;
        int puntos = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '.') puntos++;
            else if (!Character.isDigit(c)) return -1;
        }
        if (puntos > 1 || texto.equals(".")) return -1;
        return Double.parseDouble(texto);
    }
}
