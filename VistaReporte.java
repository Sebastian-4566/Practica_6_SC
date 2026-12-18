package practica06;

public class VistaReporte {

    public void mostrarTablaDocente(int docente, RegistroCurso modelo) {
        System.out.println("\nDOCENTE " + docente);
        System.out.printf("%-14s %-7s %-7s %-10s %-12s%n", "ESTUDIANTE", "NOTA1", "NOTA10", "PROMEDIO", "ESTADO");

        for (int i = 0; i < modelo.totalEstudiantes; i++) {
            System.out.printf("%-14s %-7.1f %-7.1f %-10.1f %-12s%n",
                    "estudiante" + (i + 1),
                    modelo.notas[i][0],
                    modelo.notas[i][9],
                    modelo.promedios[i],
                    modelo.estados[i]);
        }

        System.out.println("Promedio total: " + modelo.calcularPromedioTotal() + "/100");
        System.out.println("% de Aprobados: " + modelo.calcularPorcentaje("APROBADO") + "%");
        System.out.println("% de Suspensos: " + modelo.calcularPorcentaje("SUSPENSO") + "%");
        System.out.println("% de Reprobados: " + modelo.calcularPorcentaje("REPROBADO") + "%");
    }
}