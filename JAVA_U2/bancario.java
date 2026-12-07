import java.util.Scanner;

public class bancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            int cant_clientes;
            int registros_validos = 0;
            int registros_rechazados = 0;
            float valor_max = 0;
            float valor_min = 10000;
            float saldo;
            float suma_saldo = 0;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de clientes: ");
            cant_clientes = sc.nextInt();

            while (cant_clientes <= 0) {
                System.out.println("Cantidad invalida. Ingrese nuevamente");
                cant_clientes = sc.nextInt();
            }

            for (int i = 1; i <= cant_clientes; i++) {
                float suma_parcial = 0;
                float promedio_parcial;

                System.out.println("Clientes " + i);

                for (int j = 1; j <= 12; j++) {
                    System.out.println("Escriba el saldo del cliente");
                    saldo = sc.nextFloat();

                    while (saldo < 0 || saldo > 10000) {
                        registros_rechazados++;
                        System.out.println("Saldo ingresado incorrecto. Intente nuevamente");
                        saldo = sc.nextFloat();

                    }

                    registros_validos++;
                    suma_parcial += saldo;
                    suma_saldo += saldo;

                    if (saldo > valor_max) {
                        valor_max = saldo;

                    }
                    if (saldo < valor_min) {
                        valor_min = saldo;

                    }

                    if (saldo == 0) {
                        clasificacion = "Saldo insuficiente";
                    } else if (saldo < 2500) {
                        clasificacion = "Bajo en saldo";
                    } else if (saldo < 5000) {
                        clasificacion = "Saldo medio";
                    } else if (saldo < 7500) {
                        clasificacion = "Saldo suficiente";
                    } else {
                        clasificacion = "Saldo excelente";
                    }

                    System.out.println("Clasificacion: " + clasificacion);

                    if (saldo < 2500) {
                        if (saldo == 0) {
                            System.out.println("No dispone saldo");

                        } else {
                            System.out.println("Saldo bajo");
                        }

                    } else {
                        System.out.println("Saldo adecuado");
                    }
                }

                promedio_parcial = suma_parcial / 12;

                System.out.println("INFORME PARCIAL");
                System.out.println("Cliente: " + i);
                System.out.println("Saldo acumulado: $" + suma_parcial);
                System.out.printf("Promedio: %.2f%n", promedio_parcial);

            }

            promedio = suma_saldo / registros_validos;

            if (promedio == 0) {
                clasificacion = "Saldo insuficiente";
            } else if (promedio < 2500) {
                clasificacion = "Bajo en saldo";
            } else if (promedio < 5000) {
                clasificacion = "Saldo medio";
            } else if (promedio < 7500) {
                clasificacion = "Saldo suficiente";

            } else {
                clasificacion = "Saldo excelente";
            }

            System.out.println("INFORME GENERAL");
            System.out.println("Clientes: " + cant_clientes);
            System.out.printf("Saldo total: $%.2f%n", suma_saldo);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Regsitros rechazados: " + registros_rechazados);
            System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
            System.out.printf("Promedio general: %.2f%n", promedio);
            System.out.println("Mayor valor: " + valor_max);
            System.out.println("Menor valor: " + valor_min);
            System.out.println("Clasificacion final: " + clasificacion);
            System.out.println("Repetir el programa");
            System.out.println("1. Si");
            System.out.println("2. No");
            opcion = sc.nextInt();

            while (opcion != 1 && opcion != 2) {
                System.out.println("Elige bien xD");
                opcion = sc.nextInt();

            }

        } while (opcion == 1);

        sc.close();
    }

}
