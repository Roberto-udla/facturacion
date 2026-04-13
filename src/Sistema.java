import java.util.Scanner;

public class Sistema {
    Scanner sc = new Scanner(System.in);

    public void iniciar() {
        System.out.println("=== SISTEMA DE FACTURA ===");

        System.out.print("Ingrese numero de pieza: ");
        String num = sc.nextLine();

        System.out.print("Ingrese descripcion: ");
        String desc = sc.nextLine();

        System.out.print("Ingrese cantidad: ");
        int cant = sc.nextInt();

        System.out.print("Ingrese precio: ");
        double precio = sc.nextDouble();

        Factura f = new Factura(num, desc, cant, precio);

        System.out.println("\n--- DATOS ---");
        System.out.println("Numero: " + f.getNumeroPieza());
        System.out.println("Descripcion: " + f.getDescripcionPieza());
        System.out.println("Cantidad: " + f.getCantidad());
        System.out.println("Precio: " + f.getPrecioPorArticulo());
        System.out.println("Total: " + f.obtenerMontoFactura());
    }
}