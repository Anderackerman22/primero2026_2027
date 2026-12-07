import java.util.Scanner;

public class existencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do{
            int productos;
            int stock;
            int registros_validos = 0;
            int registros_rechazados = 0;
            int suma_stock = 0;
            int valor_max = 0;
            int valor_min = 1000;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de productos");
            productos = sc.nextInt();

            while (productos <= 0) {
                System.out.println("Cantidad invalida. Ingrese nuevamente");
                productos = sc.nextInt();
            }

            for (int i = 1; i <= productos; i++){

                int suma_parcial = 0;
                float promedio_parcial;

                System.out.println("Producto " +i);

                for(int j = 1; j <= 12; j++){
                    System.out.println("Ingrese el stock del registro " +j);
                    stock = sc.nextInt();

                    while (stock < 0 || stock > 1000) {
                        registros_rechazados++;
                        System.out.println("Stock invalido. Igrese nuevamente");
                        stock = sc.nextInt();
                        
                    }

                    registros_validos++;
                    suma_parcial += stock;
                    suma_stock += stock;

                    if (stock > valor_max) {
                        valor_max = stock;
                        
                    }

                    if (stock < valor_min) {
                        valor_min = stock;
                    }

                    if (stock == 0) {
                        clasificacion = "Agotado";
                    }else if (stock < 250) {
                        clasificacion = "Stock minimo";    
                    }else if (stock < 500) {
                        clasificacion = "Punto de pedido";
                    }else if (stock < 750) {
                        clasificacion = "Stock optimo";    
                    }else {
                        clasificacion = "Stock Maximo";
                    }

                    System.out.println("Clasificacion: " + clasificacion);

                    if (stock < 250) {
                        if (stock == 0) {
                            System.out.println("Reposicion urgente");
                            
                        } else {
                            System.out.println("Se recomienda poner stock");
                        } 
                        
                    } else {
                        System.out.println("Stock adecuado");
                    }

                }

                    promedio_parcial = (float) suma_parcial / 12;

                    System.out.println("INFORME PARCIAL");
                    System.out.println("Producto: "+i);
                    System.out.println("Stock acumulado: " + suma_parcial);
                    System.out.printf("Promedio: %.2f%n", promedio_parcial);

                }

                promedio = (float) suma_stock / registros_validos;

                if (promedio == 0) {
                    clasificacion = "Agotado";
                } else if (promedio < 250) {
                    clasificacion = "Bajo";
                } else if (promedio < 500) {
                    clasificacion = "Media";
                } else if (promedio < 750) {
                    clasificacion = "Apto";
                } else {
                    clasificacion = "Excelente";
                }

                System.out.println("INFORME GENERAL");
                System.out.println("Productos procesados: " +productos);
                System.out.println("Stock total: " + suma_stock);
                System.out.println("Registros validos: " + registros_validos);
                System.out.println("Registros rechazados: " + registros_rechazados);
                System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
                System.out.printf("Promedio general: %.2f%n", promedio);
                System.out.println("Mayor valor: " + valor_max);
                System.out.println("Menor valor: " + valor_min);
                System.out.println("Clasificacion final: " + clasificacion);
                System.out.println("Desea repetir el programa?");
                System.out.println("1. Si");
                System.out.println("2. No");
                opcion = sc.nextInt(); 

                while (opcion != 1 && opcion != 2) {
                    System.out.println("Ingrese una opcion valida");
                    opcion = sc.nextInt();
                    
                }

        } while (opcion == 1);

        sc.close();
    }
}
