import java.util.Scanner;

public class Restaurante {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Variables
        String nombreCliente;
        String platoPrincipal;
        String bebida;

        double precioPlato;
        double precioBebida;
        double subtotal;
        double iva;
        double total;

        // Título
        System.out.println("==============================");
        System.out.println("    CUENTA DEL RESTAURANTE");
        System.out.println("==============================");

        // ENTRADA DE DATOS

        System.out.print("Ingrese el nombre del cliente: ");
        nombreCliente = teclado.nextLine();

        System.out.print("Ingrese el plato principal: ");
        platoPrincipal = teclado.nextLine();

        System.out.print("Ingrese la bebida: ");
        bebida = teclado.nextLine();

        System.out.print("Ingrese el precio del plato: ");
        precioPlato = teclado.nextDouble();

        System.out.print("Ingrese el precio de la bebida: ");
        precioBebida = teclado.nextDouble();

        // PROCESO

        subtotal = precioPlato + precioBebida;

        iva = subtotal * 0.19;

        total = subtotal + iva;

        // SALIDA

        System.out.println("\n==============================");
        System.out.println("          FACTURA");
        System.out.println("==============================");

        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Plato principal: " + platoPrincipal);
        System.out.println("Bebida: " + bebida);

        System.out.println("------------------------------");

        System.out.println("Precio del plato: $" + precioPlato);
        System.out.println("Precio de la bebida: $" + precioBebida);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("IVA (19%): $" + iva);
        System.out.println("TOTAL A PAGAR: $" + total);

        System.out.println("==============================");

        teclado.close();
    }
}