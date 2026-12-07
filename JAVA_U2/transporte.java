import java.util.Scanner;

public class transporte {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            int cant_conductores = 0;
            int registros_validos = 0;
            int registros_rechazados = 0;
            float valor_max = 0;
            float valor_min = 500;
            float distancia;
            float suma_distancia = 0;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de conductores");
            cant_conductores = sc.nextInt();

            while (cant_conductores <= 0) {
                System.out.println("Cantidad invalida, intente nuevamente");
                cant_conductores = sc.nextInt();
            }

            for (int i = 1; i <= cant_conductores; i++) {
                float suma_parcial = 0;
                float promedio_parcial;

                System.out.println("Conductor " + i);

                for (int j = 1; j <= 12; j++) {
                    System.out.println("Ingrese la distancia recorrida en km:");
                    distancia = sc.nextFloat();

                    while (distancia < 1 || distancia > 500) {
                        registros_rechazados++;
                        System.out.println("Distancia incorrecta. Intente nuevamente");
                        distancia = sc.nextFloat();
                    }

                    registros_validos++;
                    suma_parcial += distancia;
                    suma_distancia += distancia;

                    if (distancia > valor_max) {
                        valor_max = distancia;
                    }

                    if (distancia < valor_min) {
                        valor_min = distancia;
                    }

                    if (distancia < 100) {
                        clasificacion = "Corta";
                    } else if (distancia < 250) {
                        clasificacion = "Media";
                    } else if (distancia < 400) {
                        clasificacion = "Larga";
                    } else {
                        clasificacion = "Muy larga";
                    }

                    System.out.println("Clasificacion: " + clasificacion);

                    if (distancia >= 250) {
                        if (distancia >= 400) {
                            System.out.println("Recorrido de muy larga distancia");
                        } else {
                            System.out.println("Recorrido de larga distancia");
                        }
                    } else {
                        System.out.println("Recorrido inferior a 250 km");
                    }
                }

                promedio_parcial = suma_parcial / 12;

                System.out.println(" INFORME PARCIAL ");
                System.out.println("Conductor: " + i);
                System.out.println("Suma parcial: " + suma_parcial + " km");
                System.out.println("Promedio parcial: " + promedio_parcial + " km");
            }

            promedio = suma_distancia / registros_validos;

            if (promedio < 100) {
                clasificacion = "Corta";
            } else if (promedio < 250) {
                clasificacion = "Media";
            } else if (promedio < 400) {
                clasificacion = "Larga";
            } else {
                clasificacion = "Muy larga";
            }

            System.out.println(" INFORME GENERAL ");
            System.out.println("Cantidad de conductores: " + cant_conductores);
            System.out.println("Total de kilometros recorridos: " + suma_distancia);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
            System.out.printf("Promedio general: %.2f km%n", promedio);
            System.out.println("Mayor valor: " + valor_max + " km");
            System.out.println("Menor valor: " + valor_min + " km");
            System.out.println("Clasificacion final: " + clasificacion);

            System.out.println("Desea volver a repetir el programa?");
            System.out.println("1. Si");
            System.out.println("2. No");
            opcion = sc.nextInt();

        } while (opcion == 1);

        sc.close();
    }
}
