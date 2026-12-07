import java.util.Scanner;

public class APE9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String coordenadas, norte_sur, este_oeste;
        double x, y, distancia, angulo;
        int coma;

        do {
            System.out.print("Ingrese las coordenadas (x,y): ");
            coordenadas = sc.nextLine();

                coma = coordenadas.indexOf(",");

                x = Double.parseDouble(coordenadas.substring(1, coma));
                y = Double.parseDouble(coordenadas.substring(coma + 1,
                        coordenadas.length() - 1));

                distancia = Math.sqrt(x * x + y * y);

                if (distancia == 0) {
                    System.out.println("Origen: sin rumbo definido");

                } else {

                    if (y == 0) {
                        angulo = 90;
                    } else {
                        angulo = Math.toDegrees(
                            Math.atan(Math.abs(x) / Math.abs(y)));
                    }

                    if (y >= 0) {
                        norte_sur = "N";
                    } else {
                        norte_sur = "S";
                    }

                    if (x >= 0) {
                        este_oeste = "E";
                    } else {
                        este_oeste = "O";
                    }

                    System.out.printf("Coordenadas geograficas: " + "(%.2f, %s%.2f°%s)%n", distancia, norte_sur, angulo, este_oeste);
                }

        } while (!coordenadas.equalsIgnoreCase("salir"));

        System.out.println("Programa finalizado");
        sc.close();
    }
}