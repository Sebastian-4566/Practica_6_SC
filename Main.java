package practica06;

public class Main {
    public static void main(String[] args) {
        RegistroCurso modelo = new RegistroCurso();
        VistaReporte vista = new VistaReporte();
        ControladorSincronizacion controlador = new ControladorSincronizacion(modelo, vista);

        controlador.iniciarProceso();
    }
}