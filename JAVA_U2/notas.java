import java.util.Scanner;

public class notas {
    public static String clasificar(double promedio){
        int nivel = (int) (promedio/10);
        switch (nivel) {
            case 10:
            case 9:
                return "Excelente";
            case 8:
                return "Muy bueno";
            case 7:
                return "Bueno";
            case 6:
                return "Regular";
            default:
                return "Insuficiente";
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String opcion;

        do {
            int cantidad = 0;
            int validos = 0;
            int rechazados = 0;

            double sumaGeneral = 0;
            double mayor = 0;
            double menor = 100;

            System.out.println("Sistema de calificaciones");

            //Validacion de cantidad de estudiantes
            boolean cantidadCorrecta = false;

            while (!cantidadCorrecta) {
                System.out.println("Cantidad de estudiantes: ");

                try {
                    cantidad = Integer.parseInt(entrada.nextLine().trim());

                    if (cantidad > 0) {
                        cantidadCorrecta = true;
                    } else {
                        System.out.println("Error: ingrese un entero positivo");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: debe ingresar un numero entero");
                }
            }

            int grupos = cantidad / 12;
            if (cantidad % 12 != 0) {
                grupos++;
            }

            //Ciclo para principal
            for (int grupo = 1; grupo <= grupos; grupo++) {
                double sumaGrupo = 0;
                int validosGrupos = 0;

                int cantidadGrupos = Math.min(12, cantidad - (grupo - 1) * 12);
                System.out.println("Grupo " + grupo);

                //Ciclo para anidado
                for (int estudiante = 1; estudiante <= cantidadGrupos; estudiante++) {
                    double promedio = 0;
                    boolean datoValido = false;

                    //Ciclo mientras para validar
                    while (!datoValido) {
                        System.out.println("Promedio del estudiante " + (validos + 1) + " (0-100):");

                        try {
                            promedio = Double.parseDouble(entrada.nextLine().trim());

                            if (Double.isFinite(promedio) && promedio >= 0 && promedio <= 100) {
                                datoValido = true;
                            } else {
                                rechazados++;
                                System.out.println("Registro rechazado. Ingrese un valor de 0 a 100");
                            }
                        } catch (NumberFormatException e) {
                            rechazados++;
                            System.out.println("Registro rechazado. Ingrese un numero valido");
                        }
                    }

                    validos++;
                    validosGrupos++;

                    sumaGeneral += promedio;
                    sumaGrupo += promedio;

                    //Condiciones simples
                    if (promedio > mayor) {
                        mayor = promedio;
                    }

                    if (promedio < menor) {
                        menor = promedio;
                    }

                    if (promedio == 100) {
                        System.out.println("Calificacion perfecta");
                    }

                    //Condicion doble
                    if (promedio >= 70) {
                        System.out.println("Estado: Aprobado");
                    } else {
                        System.out.println("Estado: Requiere mejorar");
                    }

                    //Condiciones anidadas
                    if (promedio >= 70) {
                        if (promedio >= 90) {
                            System.out.println("Rendimiento: destacado");
                        } else {
                            System.out.println("Rendimiento: satisfactorio");
                        }
                    } else {
                        if (promedio >= 60) {
                            System.out.println("Necesita refuerzo");
                        } else {
                            System.out.println("Necesita apoyo academico");
                        }
                    }

                    System.out.println("Clasificacion: " + clasificar(promedio));
                }

                double promedioGrupo = sumaGrupo / validosGrupos;
                System.out.println("\nRESUMEN DEL GRUPO " + grupo);
                System.out.println("Registros validos: " + validosGrupos);
                System.out.printf("Promedio grupal: %.2f%n", promedioGrupo);
            }

            double promedioGeneral = sumaGeneral / validos;
            int totalProcesado = validos + rechazados;

            System.out.println("\nINFORME GENERAL");
            System.out.println("Estudiantes registrados: " + validos);
            System.out.println("Total de intentos: " + totalProcesado);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.printf("Promedio general: %.2f%n", promedioGeneral);
            System.out.printf("Mayor calificacion: %.2f%n", mayor);
            System.out.printf("Menor calificacion: %.2f%n", menor);
            System.out.println("Clasificacion final: " + clasificar(promedioGeneral));

            //Validar opcion para repetir
            do {
                System.out.println("\nDesea repetir el proceso? (S/N): ");
                opcion = entrada.nextLine().trim().toUpperCase();

                if (!opcion.equals("S") && !opcion.equals("N")) {
                    System.out.println("Opcion invalida. Ingrese S o N.");
                }
            } while (!opcion.equals("S") && !opcion.equals("N"));

        } while (opcion.equals("S"));

        System.out.println("Programa finalizado.");
        entrada.close();
    }
}
