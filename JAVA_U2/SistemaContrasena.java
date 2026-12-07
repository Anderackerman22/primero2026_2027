
import java.util.Scanner;

public class SistemaContrasena{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String contrasenaCorrecta = "12345";
        String contrasena;
        int intentos = 0;
        boolean acceso = false;

        do {
            System.out.print("Ingrese su contraseña: ");
            contrasena = sc.nextLine();

            if (contrasena.equals(contrasenaCorrecta)) {
                acceso = true;
                System.out.println("Acceso concedido");
            } else {
                intentos++;
                System.out.println("Contraseña incorrecta.");
                System.out.println("Intentos restantes: " + (3 - intentos));
            }

        } while (intentos < 3 && !acceso);

        if (!acceso) {
            System.out.println("Sistema bloqueado. Superó los 3 intentos.");
        }

        sc.close();
    }
}

