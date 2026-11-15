package anderson_github.JAVA_U2;

import java.util.Scanner;

public class Hola {

    public static void main(String[] args) {
        float a, b, c = 0.0f;
        Scanner sc = new Scanner(System.in);
        // Leer
        // scanf
        System.out.println("Bienvenido a la calculadora \n Menu");
        System.out.println("Opcion 1: Suma");
        System.out.println("Opcion 2: Resta");
        System.out.println("Opcion 3: Multiplicacion");
        System.out.println("Opcion 4: Division");
        option = sc.nextInt();
        // Datos
        System.out.println("Ingrese a:");
        a = sc.nextFloat();
        System.out.println("Ingrese b: ");
        b = sc.nextFloat();

        switch (option) {
            case 1:
                c = a + b;
                System.out.println("La suma de " + a + " y " + b + " es: " + c);

                break;
            case 2:
                System.out.println("Ingrese a:");
                a = sc.nextFloat();
                System.out.println("Ingrese b: ");
                b = sc.nextFloat();
                c = a - b;
                System.out.println("La resta de " + a + " y " + b + " es: " + c);

                break;

        }

        sc.close();

    }

}
