package practica06;

import java.util.Random;

public class RegistroCurso {
    public int totalEstudiantes = 30;
    public int totalDocentes = 5;
    public int totalNotas = 10;

    public double[][] notas = new double[30][10];
    public double[] promedios = new double[30];
    public String[] estados = new String[30];

    private Random random = new Random();

    public synchronized void registrarEstudiante(int est, int docente) {
        double suma = 0;

        for (int n = 0; n < totalNotas; n++) {
            double nota = Math.round((random.nextDouble() * 10) * 10.0) / 10.0;

            while (nota <= 2) {
                nota = Math.round((2.1 + random.nextDouble() * 7.9) * 10.0) / 10.0;
                System.out.println("Docente " + docente + " - Estudiante " + (est + 1) + ": nota <= 2, nuevo trabajo -> " + nota);
            }

            notas[est][n] = nota;
            suma += nota;
        }

        double promedio = Math.round(((suma / totalNotas) * 10) * 10.0) / 10.0;
        promedios[est] = promedio;
        estados[est] = calcularEstado(promedio);
    }

    public String calcularEstado(double promedio) {
        if (promedio >= 70) {
            return "APROBADO";
        } else if (promedio >= 65) {
            return "SUSPENSO";
        } else {
            return "REPROBADO";
        }
    }

    public double calcularPromedioTotal() {
        double suma = 0;
        for (int i = 0; i < totalEstudiantes; i++) {
            suma += promedios[i];
        }
        return Math.round((suma / totalEstudiantes) * 10.0) / 10.0;
    }

    public double calcularPorcentaje(String estadoBuscado) {
        int contador = 0;
        for (int i = 0; i < totalEstudiantes; i++) {
            if (estados[i].equals(estadoBuscado)) {
                contador++;
            }
        }
        return Math.round(((contador * 100.0) / totalEstudiantes) * 10.0) / 10.0;
    }
}