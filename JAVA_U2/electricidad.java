import java.util.Scanner;

public class electricidad{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            int cant_medidores = 0;
            float consumo = 0;
            int registros_validos = 0;
            int registros_rechazados = 0;
            float suma_consumo = 0;
            float valor_max = 0;
            float valor_min = 1000;
            int bajos = 0;
            int medios = 0;
            int altos = 0;
            int muy_altos = 0;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de medidores: ");
            cant_medidores = sc.nextInt();

            while (cant_medidores <= 0) {
                System.out.println("Cantidad invalida. Ingrese nuevamente");
                cant_medidores = sc.nextInt();
            }

            for (int i = 1; i <= cant_medidores; i++) {
                float suma_parcial = 0;

                System.out.println("Medidor " + i);

                //profe me confundo mucho desde aqui :c

                for (int j = 1; j <= 12; j++) {
                    System.out.println("Ingrese el consumo del registro " + j);
                    consumo = sc.nextFloat();

                    while (consumo < 1 || consumo > 1000) {
                        registros_rechazados++;
                        System.out.println("Registro invalido");
                        consumo = sc.nextFloat();
                    }

                    registros_validos++;
                    suma_consumo += consumo;
                    suma_parcial += consumo;

                    if (consumo > valor_max) {
                        valor_max = consumo;
                    }

                    if (consumo < valor_min) {
                        valor_min = consumo;
                    }

                    if (consumo <= 250) {
                        clasificacion = "Bajo";
                        bajos++;
                    } else if (consumo <= 500) {
                        clasificacion = "Medio";
                        medios++;
                    } else if (consumo <= 750) {
                        clasificacion = "Alto";
                        altos++;
                    } else {
                        clasificacion = "Muy alto";
                        muy_altos++;
                    }

                    System.out.println("Clasificacion: " + clasificacion);

                    if (consumo > 500) {
                        if (consumo > 750) {
                            System.out.println("Consumo excesivo");
                        } else {
                            System.out.println("Consumo elevado");
                        }
                    } else {
                        System.out.println("Consumo moderado");
                    }
                }

                float promedio_parcial = suma_parcial / 12;

                System.out.println("Total del medidor: " + suma_parcial + " kWh");
                System.out.printf("Promedio parcial: %.2f kWh%n", promedio_parcial);
            }

            promedio = suma_consumo / registros_validos;

            if (promedio <= 250) {
                clasificacion = "Bajo";
            } else if (promedio <= 500) {
                clasificacion = "Medio";
            } else if (promedio <= 750) {
                clasificacion = "Alto";
            } else {
                clasificacion = "Muy alto";
            }

            System.out.println(" INFORME GENERAL <3 ");
            System.out.println("Cantidad de medidores: " + cant_medidores);
            System.out.println("Consumo total: " + suma_consumo + " kWh");
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
            System.out.printf("Promedio general: %.2f kWh%n", promedio);
            System.out.println("Mayor valor: " + valor_max + " kWh");
            System.out.println("Menor valor: " + valor_min + " kWh");
            System.out.println("Clasificacion final: " + clasificacion);

            System.out.println(" DISTRIBUCION :D ");
            System.out.println("Bajos: " + bajos);
            System.out.println("Medios: " + medios);
            System.out.println("Altos: " + altos);
            System.out.println("Muy altos: " + muy_altos);

            System.out.println("1. Repetir programa");
            System.out.println("2. Salir");
            opcion = sc.nextInt();

        } while (opcion == 1);

        sc.close();
    }
}

