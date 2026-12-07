import java.util.Scanner;

public class ventas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do{
        int vendedores = 0;
        double registro_ventas; 
        int registros_validos = 0;
        int registros_rechazados = 0;
        double suma_ventas = 0;
        double promedio;
        double valor_max = 0; 
        double valor_min = 5000;
        String clasificacion;
        String clasificacion_final;
        int ventas_bajas = 0, ventas_medias = 0, ventas_altas = 0, ventas_excelentes = 0;

        while (vendedores <= 0) {
            System.out.println("Ingrese la cantidad de vendedores: ");
            vendedores = sc.nextInt();
            
        }

        for (int i = 1; i <= vendedores; i++){
            System.out.println("Vendedor: " + i);
            double suma_parcial = 0;


            for (int j = 1; j <= 12; j++){
                System.out.println("Registro: " + j);
                System.out.println("Ingrese el total vendido: ");
                registro_ventas = sc.nextDouble();

                while (registro_ventas < 100 || registro_ventas > 5000) {
                    registros_rechazados++;
                    System.out.println("Valor incorrecto, ingrese nuevamente: ");
                    registro_ventas = sc.nextDouble();
                    
                }
                registros_validos++;
                suma_ventas += registro_ventas;
                suma_parcial += registro_ventas;

                if (registro_ventas > valor_max) {
                    valor_max = registro_ventas;
                    
                }

                if (registro_ventas < valor_min) {
                    valor_min = registro_ventas;
                    
                }

                if (registro_ventas < 1000) {
                clasificacion = "Baja"; 
                ventas_bajas++;   
            } else if (registro_ventas < 2500) {
                clasificacion = "Media";
                ventas_medias++;           
            } else if (registro_ventas < 4000) {
                clasificacion = "Alta";
                ventas_altas++;
            } else { 
                clasificacion = "Excelente ";
                ventas_excelentes++;
            }

            System.out.println("Clasificacion: " + clasificacion);

            if (registro_ventas >= 2500) {
                System.out.println("Meta alcanzada"); 
                
                if (registro_ventas >= 4000) {
                    System.out.println("Rendimiento sobresaliente");

                    
                }
            } else {
                System.out.println("Meta no alcanzada");
            }

            }

            double promedio_parcial = suma_parcial / 12;
            System.out.println("Total vendido por el vendedor: " + suma_parcial);
            System.out.println("Promedio del vendedor: " + promedio_parcial);
       
        }
         promedio = suma_ventas / registros_validos;
        if (promedio < 1000) {
                clasificacion_final = "Baja";    
            } else if (promedio < 2500) {
                clasificacion_final = "Media";    
            } else if (promedio < 4000) {
                clasificacion_final = "Alta";
                
            }else{
                clasificacion_final = "Excelente";
            }

            System.out.println("Informe general");
            System.out.println("Cantidad de vendedores: " + vendedores);
            System.out.printf("Total vendido: $%.2f%n", suma_ventas);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Total procesado: " + (registros_validos + registros_rechazados));
            System.out.printf("Promedio general: $%.2f%n", promedio);
            System.out.printf("Mayor venta: $%.2f%n", valor_max);
            System.out.printf("Menor venta: $%.2f%n", valor_min);
            System.out.println("Clasificacion final: " + clasificacion_final);
            System.out.println("Cantidad de ventas bajas: " + ventas_bajas);
            System.out.println("Cantidad de ventas medias: " + ventas_medias);
            System.out.println("Cantidad de ventas altas: " + ventas_altas);
            System.out.println("Cantidad de ventas excelentes: " + ventas_excelentes);

            System.out.println("Desea repetir el programa?");
            System.out.println("1. Si");
            System.out.println("2. No");
            opcion = sc.nextInt();

        }while (opcion == 1);

    }

}
