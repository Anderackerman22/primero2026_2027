import java.util.Scanner;

public class industrial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do{
            int cant_operarios = 0;
            int registros_validos = 0;
            int registros_rechazados = 0;
            float valor_max = 0;
            float valor_min = 2000;
            int produccion;
            float suma_produccion = 0;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de operarios");
            cant_operarios = sc.nextInt();

            while (cant_operarios <= 0) {
                System.out.println("Cantidad invalida, intente nuevamente");
                cant_operarios = sc.nextInt();
            }

            for(int i = 1; i <= cant_operarios; i++){
                float suma_parcial = 0;
                float promedio_parcial;

                System.out.println("Operario " + i);

                for(int j = 1; j <= 12; j++){
                    System.out.println("Ingrese las unidades fabricadas: ");
                    produccion = sc.nextInt();

                    while (produccion < 10 || produccion > 2000) {
                        registros_rechazados++;
                        System.out.println("Cantidad incorrecta. Intente nuevamente");
                        produccion = sc.nextInt();
                    }
                    
                    registros_validos++;
                    suma_parcial += produccion;
                    suma_produccion += produccion;
                    
                    if (produccion > valor_max) {
                        valor_max = produccion; 
                    }
                    if (produccion < valor_min) {
                        valor_min = produccion; 

                    } 
                    if (produccion < 500) {
                        clasificacion = "Baja";
                    } else if (produccion < 1000) {
                        clasificacion = "Media";   
                    } else if (produccion < 1500) {
                        clasificacion = "Alta";
                    } else {
                        clasificacion = "Excelente";
                    }

                    System.out.println("Clasificacion " + clasificacion);

                    if (produccion >= 1000) {
                        if (produccion >= 1500) {
                            System.out.println("Meta superada");
                            
                        } else {
                            System.out.println("Meta alcanzada");
                        } 
                          
                    } else {
                        System.out.println("Meta no alcanzada");
                    }
                }

                promedio_parcial = suma_parcial / 12 ;
                
                System.out.println(" INFORME PARCIAL ");
                System.out.println("Operario: " + i);
                System.out.println("Suma parcial: " + suma_parcial);
                System.out.println("Promedio parcial: " + promedio_parcial);
            }

            promedio = suma_produccion / registros_validos;
            if (promedio < 500) {
                clasificacion = "Baja";
                
            } else if (promedio < 1000) {
                clasificacion = "Media";
                
            } else if (promedio < 1500) {
                clasificacion = "Alta";
                
            } else {
                clasificacion = "Excelente";
            }

            System.out.println(" INFORME GENERAL ");
            System.out.println("Cantidad de operarios: " + cant_operarios);
            System.out.println("Total de unidades fabricadas: " + suma_produccion);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
            System.out.printf("Promedio general: %.2f%n", promedio);
            System.out.println("Mayor valor: " + valor_max);
            System.out.println("Menor valor: " + valor_min);
            System.out.println("Clasificacion final: " + clasificacion);

            System.out.println("Desea volver a repetir el programa? ");
            System.out.println("1. Si");
            System.out.println("2. No");
            opcion = sc.nextInt();


        } while (opcion == 1);

        sc.close();
    }

}