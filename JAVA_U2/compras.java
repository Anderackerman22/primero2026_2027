//una persona realiza compras y debe ingresar el precio de cada producto, 
//calcular: cuantos productos compro y el total
//Si compra mas de 100$ aplicar 5% de descuento 

import java.util.Scanner;

public class compras {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double valorProducto;
        double totalCompra = 0;
        double descuento;

        String producto;
        String continuar;

        int totalProductos = 0;

        do {
            System.out.println("Ingrese el nombre del producto:");
            producto = sc.nextLine();

            System.out.println("Ingrese el precio del producto:");
            valorProducto = sc.nextDouble();
            sc.nextLine();

            
            System.out.println("Desea agregar otro producto? (S/N)");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("S"));

    }
}
