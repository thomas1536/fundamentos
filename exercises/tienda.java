import java.util.Scanner;

public class tienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        double ventasTotales = 0;

        /* arreglos */
        String[] nombres = {"teclado", "mouse", "monitor", "parlante", "auriculares"};
        int[] stock = {10, 15, 5, 8, 12};
        double[] precios = {25.99, 15.99, 199.99, 49.99, 29.99};
        boolean[] enOferta = {false, false, false, false, false};

        //menu
        while (opcion != 4) {
            System.out.println("\n--- MENÚ TIENDA ---");
            System.out.println("1. Consultar inventario");
            System.out.println("2. Proceso de compra");
            System.out.println("3. Activar oferta");
            System.out.println("4. Cerrar caja y salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            //opciones de el menu interactivo
            switch (opcion) {

                //esta opcion da el inventario en una lista
                case 1:
                    System.out.println("\n--- Inventario ---");
                    for (int i = 0; i < nombres.length; i++) {
                        System.out.printf("nombre: %s\n", nombres[i]);
                        System.out.printf("stock: %d\n", stock[i]);
                        System.out.printf("precio: $%.2f\n", precios[i]);
                    }
                    break;

                // la opcion 2 es para realizar una compra dentro de el sistema, la realiza dependiendo si se activa el descuento o no
                case 2:

                    //pide el producto a comprar
                    System.out.println("\n--- Proceso de compra ---");
                    System.out.print("Ingrese el código del producto:");
                    int codigo = sc.nextInt();

                    //vuelve y pregunta si es que el usuario ingreso un valor no definido
                    if (codigo < 0 || codigo >= nombres.length) {
                        System.out.println("Error: Código de producto inválido.");
                        break;
                    }
                    //da el producto y cual es el valor unitario de este y evalua si es que se puede aplicar una oferta
                    System.out.printf("Producto seleccionado: %s%n", nombres[codigo]);
                    System.out.printf("Precio unitario: $%.2f%n", precios[codigo]);
                    precios[codigo] = enOferta[codigo] ? precios[codigo] * 0.85 : precios[codigo]; // Aplicar descuento si está en oferta

                    // pregunta cual es la cantidad de productos que desea comprar y pregunta al sistema si es que hay esa cantidad en stock y da el mensage de la compra
                    System.out.print("Cantidad a comprar: ");
                    int cantidad = sc.nextInt();
                    if (cantidad > 0 && cantidad <= stock[codigo]) {
                        stock[codigo] -= cantidad;
                        double totalCompra = cantidad * precios[codigo];
                        ventasTotales += totalCompra;
                        System.out.printf("Venta realizada con éxito. Total a pagar: $%.2f%n", totalCompra);
                    } else {
                        System.out.println("Error: Stock insuficiente o cantidad inválida.");
                    }
                    System.out.println("Gracias por su compra.");
                    break;

                case 3:
                    //esta opcion se setea todas en negativo y pregunta cual es el producto que quiere que se le aplique el descuento 
                    System.out.println("\n--- Activar oferta ---");
                    System.out.print("Ingrese el código del producto: ");
                    int codigoOferta = sc.nextInt();

                    if (codigoOferta < 0 || codigoOferta >= nombres.length) {
                        System.out.println("Error: Código de producto inválido.");
                        break;
                    }
                    //aqui el codigo aplica la oferta 
                    if (!enOferta[codigoOferta]) {
                        enOferta[codigoOferta] = true;
                        precios[codigoOferta] *= 0.85; // Descuento real del 15%
                        System.out.println("Oferta del 15% activada para: " + nombres[codigoOferta]);
                    //aqui el codigo restaura el valor inicial de el producto
                    } else {
                        enOferta[codigoOferta] = false;
                        precios[codigoOferta] = precios[codigoOferta] / 0.85; // Restaurar precio original
                        System.out.println("Oferta desactivada para: " + nombres[codigoOferta]);
                    }
                    break;
                
                case 4:
                    //el sistema cierra el menu y muestra las ventas de el dia
                    System.out.println("\nCerrando caja y saliendo...");
                    System.out.printf("Las ventas totales del día son: $%.2f%n", ventasTotales);
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
                    break;
            }
        }

        System.out.println("Gracias por su visita.");
        sc.close();
    }
}