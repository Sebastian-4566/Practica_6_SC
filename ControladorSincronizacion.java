package practica06;

public class ControladorSincronizacion {
    private RegistroCurso modelo;
    private VistaReporte vista;

    public ControladorSincronizacion(RegistroCurso modelo, VistaReporte vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciarProceso() {
        Thread hilo1 = new Thread(() -> {
            for (int est = 0; est < 6; est++) {
                modelo.registrarEstudiante(est, 1);
            }
        });

        Thread hilo2 = new Thread(() -> {
            for (int est = 6; est < 12; est++) {
                modelo.registrarEstudiante(est, 2);
            }
        });

        Thread hilo3 = new Thread(() -> {
            for (int est = 12; est < 18; est++) {
                modelo.registrarEstudiante(est, 3);
            }
        });

        Thread hilo4 = new Thread(() -> {
            for (int est = 18; est < 24; est++) {
                modelo.registrarEstudiante(est, 4);
            }
        });

        Thread hilo5 = new Thread(() -> {
            for (int est = 24; est < 30; est++) {
                modelo.registrarEstudiante(est, 5);
            }
        });

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();
        hilo5.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
            hilo4.join();
            hilo5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Thread reporte1 = new Thread(() -> vista.mostrarTablaDocente(1, modelo));
        Thread reporte2 = new Thread(() -> vista.mostrarTablaDocente(2, modelo));
        Thread reporte3 = new Thread(() -> vista.mostrarTablaDocente(3, modelo));
        Thread reporte4 = new Thread(() -> vista.mostrarTablaDocente(4, modelo));
        Thread reporte5 = new Thread(() -> vista.mostrarTablaDocente(5, modelo));

        try {
            reporte1.start();
            reporte1.join();

            reporte2.start();
            reporte2.join();

            reporte3.start();
            reporte3.join();

            reporte4.start();
            reporte4.join();

            reporte5.start();
            reporte5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}