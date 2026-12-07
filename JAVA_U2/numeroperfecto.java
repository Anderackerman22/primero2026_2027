import java.util.Scanner;

public class numeroperfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int  numero;
        int suma = 0;
        String desglose = "";

        System.out.println("Ingrese el numero");
        numero = sc.nextInt();

        while (numero <= 0) {
            System.out.println("El numero debe ser positivo o mayor a cero ");
            numero = sc.nextInt();
            
        }

        for (int i = 1; i <= numero / 2; i++){
            if (numero % i == 0) { 
                if (suma != 0) {
                    desglose += " + ";
                    
                }

                suma += i;
                desglose += i;
                
            }
        }
        if (numero == 1) {
            desglose = "0";
            
        }

        System.out.println(desglose + " = " + suma);

        if (suma == numero) {
            System.out.println("El numero es perfecto");
            
        } else {
            System.out.println("El numero no es perfecto");
        }

        sc.close();
    }

}
