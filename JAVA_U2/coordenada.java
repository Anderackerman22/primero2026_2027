import java.util.Scanner;

public class coordenada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String coordenadas;
        double x, y;

        System.out.println("Ingrese las coordenadas (X;Y); ");
        coordenadas = sc.nextLine();

        coordenadas = coordenadas.replace("(" , "");
        coordenadas = coordenadas.replace(")" , "");

        String[] numeros = coordenadas.split(";");

        x = Double.parseDouble(numeros [0]);
        y = Double.parseDouble(numeros [1]);

        System.out.println("X = " + x);
        System.out.println("Y = " + y );

        sc.close();

    }

}
