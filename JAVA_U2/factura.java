import java.util.Scanner;

public class factura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        String nombre_cliente;
        double valorUnitario = 0;
        int cantidad = 0;
        double total_ventas = 0;
        String codigo;
        String nombreProducto;
        double totalVentasdia = 0;
        int ventasProcesadas = 0;
        double precioTotal = 0;
        String reporte = "";

        System.out.println("Ingrese el codigo de la venta o escriba Fin para salir");
        codigo = sc.nextLine();

        while (!codigo.equalsIgnoreCase("Fin")) {

            total_ventas = 0;

            System.out.println("Ingrese el nombre del cliente");
            nombre_cliente = sc.nextLine();

            reporte += "\nCodigo de venta: " + codigo;
            reporte += "\nCliente: " + nombre_cliente;

            do {
                System.out.println("Ingrese el nombre del producto");
                nombreProducto = sc.nextLine();

                System.out.println("Ingrese la cantidad");
                cantidad = sc.nextInt();

                System.out.println("Ingrese el valor unitario");
                valorUnitario = Double.parseDouble(sc.next());
                precioTotal = cantidad * valorUnitario;
                total_ventas += precioTotal;

                System.out.printf("Precio total: $%.2f%n", precioTotal);
                reporte += "\nProducto: " + nombreProducto;
                reporte += "\nCantidad: " + cantidad;
                reporte += "\nPrecio unitario: $" + valorUnitario;
                reporte += "\nPrecio total: $" + precioTotal;

                System.out.println("Desea ingresar mas productos?");
                System.out.println("1. Si");
                System.out.println("2. No");
                opcion = sc.nextInt();
                sc.nextLine();

            } while (opcion == 1);

            totalVentasdia += total_ventas;
            ventasProcesadas++;

            System.out.printf("Total de la venta: $%.2f%n", total_ventas);

            reporte += "Total de la venta: $" + total_ventas;

            System.out.println("Ingrese el codigo de la venta o escriba Fin para salir");
            codigo = sc.nextLine();
        }

        System.out.println("\nREPORTE GENERAL" + reporte);
        System.out.println("\nVentas procesadas: " + ventasProcesadas);
        System.out.printf("Total vendido en el dia: $%.2f%n", totalVentasdia);

        sc.close();
    }
}