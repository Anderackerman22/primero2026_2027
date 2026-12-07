
import java.util.Scanner;

public class NotaFinalUnidad1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double individual, grupal, evaluacionFinal, promedio;
        String desempeno, estado;

        // Ingreso y validación de calificaciones
        do {
            System.out.print("Ingrese la evaluación individual (0-10): ");
            individual = entrada.nextDouble();
        } while (individual < 0 || individual > 10);

        do {
            System.out.print("Ingrese el trabajo grupal (0-10): ");
            grupal = entrada.nextDouble();
        } while (grupal < 0 || grupal > 10);

        do {
            System.out.print("Ingrese la evaluación final (0-10): ");
            evaluacionFinal = entrada.nextDouble();
        } while (evaluacionFinal < 0 || evaluacionFinal > 10);

        // Cálculo del promedio ponderado
        promedio = individual * 0.30
                 + grupal * 0.30
                 + evaluacionFinal * 0.40;

        // Determinar el nivel de desempeño
        if (promedio >= 9) {
            desempeno = "Excelente";
        } else if (promedio >= 8) {
            desempeno = "Muy bueno";
        } else if (promedio >= 7) {
            desempeno = "Bueno";
        } else if (promedio >= 5) {
            desempeno = "Regular";
        } else {
            desempeno = "Deficiente";
        }

        // Determinar aprobación o reprobación
        if (promedio >= 7) {
            estado = "Aprobado";
        } else {
            estado = "Reprobado";
        }

        // Mostrar reporte final
<<<<<<< HEAD
        System.out.println("\n===== REPORTE FINAL =====");
=======
        System.out.println("\n REPORTE FINAL ");
>>>>>>> ce59604 (Ejercicios de programacion Unidad 2)
        System.out.printf("Evaluación individual: %.2f%n", individual);
        System.out.printf("Trabajo grupal: %.2f%n", grupal);
        System.out.printf("Evaluación final: %.2f%n", evaluacionFinal);
        System.out.printf("Promedio ponderado: %.2f%n", promedio);
        System.out.println("Nivel de desempeño: " + desempeno);
        System.out.println("Estado final: " + estado);

        // Mensajes adicionales
        if (promedio < 7) {
            System.out.println("El estudiante requiere refuerzo académico");
        }

        if (promedio >= 9) {
            System.out.println("¡Felicitaciones! Rendimiento sobresaliente");
        }

        entrada.close();
    }
}
