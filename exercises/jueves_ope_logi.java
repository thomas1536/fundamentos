/*
Una tienda aplica un descuento del 20% cuando:
- La cuenta no está bloqueada, y
- El cliente es usuario VIP, o compra más de 100 $ y utiliza la tarjeta oficial de la tienda.
*/

public class jueves_ope_logi {
    public static void main(String[] args) {
        double compraTotal = 120;
        double porcentajeDescuento = 0.20;

        boolean cuentaBloqueada = false;
        boolean usuarioVIP = false;
        boolean tarjetaOficial = true;

        System.out.println("-- Evaluando descuento --");

        boolean puedeAplicarDescuento = !cuentaBloqueada && (usuarioVIP || (compraTotal > 100 && tarjetaOficial));

        if (cuentaBloqueada) {
            System.out.println("La cuenta está bloqueada.");
        } else {
            System.out.println("La cuenta no está bloqueada.");
        }

        if (usuarioVIP) {
            System.out.println("Es usuario VIP.");
        } else {
            System.out.println("No es usuario VIP.");
        }

        if (tarjetaOficial) {
            System.out.println("El usuario tiene la tarjeta oficial.");
        } else {
            System.out.println("El usuario no tiene la tarjeta oficial.");
        }

        if (puedeAplicarDescuento) {
            double descuentoAplicado = compraTotal * porcentajeDescuento;
            double totalFinal = compraTotal - descuentoAplicado;

            System.out.println("Se aplicó el descuento.");
            System.out.println("Descuento aplicado: $" + descuentoAplicado);
            System.out.println("Total a pagar: $" + totalFinal);
        } else {
            System.out.println("No se puede aplicar el descuento.");
            System.out.println("Total a pagar: $" + compraTotal);
        }
    }
}

