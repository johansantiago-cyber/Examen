package app;

import controlador.ControladorMotoTaller;
import modelo.Taller;
import vista.VentanaMotoTaller;

public class Main {
    public static void main(String[] args) {
        Taller modelo = new Taller();
        VentanaMotoTaller vista = new VentanaMotoTaller();
        ControladorMotoTaller controlador = new ControladorMotoTaller(modelo, vista);
        controlador.iniciar();
    }
}
