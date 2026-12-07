import java.util.Scanner;

public class hospital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            int cant_pacientes = 0;
            int prioridad = 0;
            int registros_validos = 0;
            int registros_rechazados = 0;
            int suma_prioridad = 0;
            int valor_max = 0;
            int valor_min = 100;
            int bajas = 0;
            int medias = 0;
            int altas = 0;
            int muy_altas = 0;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de enfermos xD: ");
            cant_pacientes = sc.nextInt();

            while (cant_pacientes <= 0) {
                System.out.println("Cantidad invalida. Ingrese nuevamente");
                cant_pacientes = sc.nextInt();
            }

            for (int i = 1; i <= cant_pacientes; i++) {
                int suma_parcial = 0;

                System.out.println("Paciente " + i);

                for (int j = 1; j <= 12; j++) {
                    System.out.println("Ingrese la prioridad del registro " + j);
                    prioridad = sc.nextInt();

                    while (prioridad < 1 || prioridad > 100) {
                        registros_rechazados++;
                        System.out.println("Registro invalido");
                        prioridad = sc.nextInt();
                    }

                    registros_validos++;
                    suma_prioridad += prioridad;
                    suma_parcial += prioridad;

                    if (prioridad > valor_max) {
                        valor_max = prioridad;
                    }

                    if (prioridad < valor_min) {
                        valor_min = prioridad;
                    }

                    if (prioridad <= 25) {
                        clasificacion = "Baja";
                        bajas++;
                    } else if (prioridad <= 50) {
                        clasificacion = "Media";
                        medias++;
                    } else if (prioridad <= 75) {
                        clasificacion = "Alta";
                        altas++;
                    } else {
                        clasificacion = "Muy alta";
                        muy_altas++;
                    }

                    System.out.println("Clasificacion: " + clasificacion);

                    if (prioridad > 50) {
                        if (prioridad > 75) {
                            System.out.println("Registro de prioridad muy alta");
                        } else {
                            System.out.println("Registro de prioridad alta");
                        }
                    } else {
                        System.out.println("Registro de prioridad baja o media");
                    }
                }

                float promedio_parcial = suma_parcial / 12.0f;

                System.out.println("Total de puntos del paciente: " + suma_parcial);
                System.out.printf("Promedio parcial: %.2f%n", promedio_parcial);
            }

            promedio = (float) suma_prioridad / registros_validos;

            if (promedio <= 25) {
                clasificacion = "Baja";
            } else if (promedio <= 50) {
                clasificacion = "Media";
            } else if (promedio <= 75) {
                clasificacion = "Alta";
            } else {
                clasificacion = "Muy alta";
            }

            System.out.println(" INFORME GENERAL ");
            System.out.println("Cantidad de pacientes: " + cant_pacientes);
            System.out.println("Total de puntos: " + suma_prioridad);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
            System.out.printf("Promedio general: %.2f%n", promedio);
            System.out.println("Mayor valor: " + valor_max);
            System.out.println("Menor valor: " + valor_min);
            System.out.println("Clasificacion final: " + clasificacion);

            System.out.println(" DISTRIBUCION ");
            System.out.println("Bajas: " + bajas);
            System.out.println("Medias: " + medias);
            System.out.println("Altas: " + altas);
            System.out.println("Muy altas: " + muy_altas);

            System.out.println("1. Repetir programa");
            System.out.println("2. Salir");
            opcion = sc.nextInt();

        } while (opcion == 1);

        sc.close();
    }
}

