import java.util.Scanner;

public class biblioteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do{
            int cant_lectores = 0;
            int libros = 0;
            int registros_validos = 0;
            int registros_rechazados = 0;
            int suma_libros = 0;
            int valor_max = 0;
            int valor_min = 30;
            int bajas = 0;
            int medias = 0;
            int altas = 0;
            int excelente = 0;
            float promedio;
            String clasificacion;

            System.out.println("Ingrese la cantidad de lectores: ");
            cant_lectores = sc.nextInt();

            while (cant_lectores <= 0) {
                System.out.println("Cantidad invalida. Ingrese nuevamente :)");
                cant_lectores = sc.nextInt();
                
            }

            for (int i = 1; i <= cant_lectores; i++){
                int suma_parcial = 0;

                System.out.println("Lector " + i);

                for (int j = 1; j <= 12; j++){
                    System.out.println("Ingrese los libros del registro " + j);
                    libros = sc.nextInt();

                    while (libros < 0 || libros > 30) {
                        registros_rechazados++;
                        System.out.println("Registro invalido ");
                        libros = sc.nextInt();
                        
                    }

                    registros_validos++;
                    suma_libros += libros;
                    suma_parcial += libros;

                    if (libros > valor_max) {
                        valor_max = libros;
                        
                    }

                    if (libros < valor_min) {
                        valor_min = libros;
                        
                    }

                    if (libros <= 5) {
                        clasificacion = "Baja";
                        bajas++;
                        
                    }else if (libros <= 15) {
                        clasificacion = "Media";
                        medias++;
                        
                    }else if (libros <= 25) {
                        clasificacion = "Alta";
                        altas++;
                        
                    } else {
                        clasificacion = "Excelente";
                        excelente++;
                    }

                    System.out.println("Clasificacion: " + clasificacion);
                }
                

                if (libros > 0) {
                    if (libros >= 16) {
                        System.out.println("Prestamo considerable de libros ");

                        
                    } else {
                        System.out.println("Prestamo de libros: regular ");

                    }
                    
                    
                } else {
                    System.out.println("No se prestaron libros");
                }

                float promedio_parcial = suma_parcial / 12.0f;

                System.out.println("Total de lector: " + suma_parcial);
                System.out.printf("Promedio parcial: %.2f%n", promedio_parcial);
            }
            promedio = suma_libros / registros_validos;

            if (promedio <= 5) {
                clasificacion = "Baja";
                
            }else if (promedio <= 15) {
                clasificacion = "Media";
                
            }else if (promedio <= 25) {
                clasificacion = "Alta";
                
            } else {
                clasificacion= "Excelente";
            }

            System.out.println(" INFORME GENERAL ");
            System.out.println("Cantidad de lectores: " + cant_lectores);
            System.out.println("Total de libros: " + suma_libros);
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
            System.out.println("Excelentes: " + excelente);

            System.out.println("1. Repetir programa");
            System.out.println("2. Salir");
            opcion = sc.nextInt();

        } while (opcion == 1); 
        
        sc.close();
    }

}
