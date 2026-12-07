import java.util.Scanner;

public class deportivos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            int cant_participantes = 0;
            int puntuacion = 0;
            int registros_validos = 0;
            int registros_rechazados = 0;
            int suma_puntuacion = 0;
            int valor_max = 0;
            int valor_min = 500;
            int bajos = 0;
            int medios = 0;
            int altos = 0;
            int excelentes = 0;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de participantes: ");
            cant_participantes = sc.nextInt();

            while (cant_participantes <= 0) {
                System.out.println("Cantidad invalida. Ingrese nuevamente");
                cant_participantes = sc.nextInt();
            }

            for (int i = 1; i <= cant_participantes; i++) {
                int suma_parcial = 0;

                System.out.println("Participante " + i);

                for (int j = 1; j <= 12; j++) {
                    System.out.println("Ingrese la puntuacion del registro " + j);
                    puntuacion = sc.nextInt();

                    while (puntuacion < 0 || puntuacion > 500) {
                        registros_rechazados++;
                        System.out.println("Registro invalido");
                        puntuacion = sc.nextInt();
                    }

                    registros_validos++;
                    suma_puntuacion += puntuacion;
                    suma_parcial += puntuacion;

                    if (puntuacion > valor_max) {
                        valor_max = puntuacion;
                    }

                    if (puntuacion < valor_min) {
                        valor_min = puntuacion;
                    }

                    if (puntuacion <= 125) {
                        clasificacion = "Bajo";
                        bajos++;
                    } else if (puntuacion <= 250) {
                        clasificacion = "Medio";
                        medios++;
                    } else if (puntuacion <= 375) {
                        clasificacion = "Alto";
                        altos++;
                    } else {
                        clasificacion = "Excelente";
                        excelentes++;
                    }

                    System.out.println("Clasificacion: " + clasificacion);

                    if (puntuacion > 250) {
                        if (puntuacion == 500) {
                            System.out.println("Puntuacion maxima alcanzada");
                        } else {
                            System.out.println("Desempeno favorable");
                        }
                    } else {
                        System.out.println("Desempeno por mejorar");
                    }
                }

                float promedio_parcial = suma_parcial / 12.0f;

                System.out.println("Total de puntos del participante: " + suma_parcial);
                System.out.printf("Promedio parcial: %.2f%n", promedio_parcial);
            }

            promedio = (float) suma_puntuacion / registros_validos;

            if (promedio <= 125) {
                clasificacion = "Bajo";
            } else if (promedio <= 250) {
                clasificacion = "Medio";
            } else if (promedio <= 375) {
                clasificacion = "Alto";
            } else {
                clasificacion = "Excelente";
            }

            System.out.println(" INFORME GENERAL ");
            System.out.println("Cantidad de participantes: " + cant_participantes);
            System.out.println("Total de puntos: " + suma_puntuacion);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
            System.out.printf("Promedio general: %.2f%n", promedio);
            System.out.println("Mayor valor: " + valor_max);
            System.out.println("Menor valor: " + valor_min);
            System.out.println("Clasificacion final: " + clasificacion);

            System.out.println(" DISTRIBUCION ");
            System.out.println("Bajos: " + bajos);
            System.out.println("Medios: " + medios);
            System.out.println("Altos: " + altos);
            System.out.println("Excelentes: " + excelentes);

            System.out.println("1. Repetir programa");
            System.out.println("2. Salir");
            opcion = sc.nextInt();

        } while (opcion == 1);

        sc.close();
    }
}

