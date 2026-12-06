/*
motor de reglas logisticas para envios logisticos
1 envio gratuito si la compra es igual o superior a 50.00 USD y la distancia de entrega es menor a 20 km.
2 si la condicion anterior no se cumple, el envio tambien es gratis si tiene una suscripcion Premium activa
y no registra penanlizaciones o bloqueos
3 si ninguna de las condiciones anteriores se cumple se aplica un recargo de 5.00 USD al costo final utilizando un operador
de asignacion compuesto. */
import java.util.Scanner;
public class MotorLogistica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double cosEnvio, compraTotal, distanciaEntrega;
        boolean suscripcionPremium, tienePenalizaciones, estaBloqueado;
        System.out.println("Ingrese el total de la compra: ");
        compraTotal = sc.nextDouble();
        System.out.println("Ingrese la distancia de entrega (en km): ");
        distanciaEntrega = sc.nextDouble();
        System.out.println("¿Tiene una suscripcion Premium activa? (true/false): ");
        suscripcionPremium = sc.nextBoolean();
        System.out.println("¿Tiene penalizaciones? (true/false): ");
        tienePenalizaciones = sc.nextBoolean();
        System.out.println("¿Está bloqueado? (true/false): ");
        estaBloqueado = sc.nextBoolean();
        if (compraTotal >= 50.00 && distanciaEntrega < 20) {
            cosEnvio = 0.00;
            System.out.println("El envio es gratuito.");
        } else if (suscripcionPremium && !tienePenalizaciones && !estaBloqueado) {
            cosEnvio = 0.00;
            System.out.println("El envio es gratuito.");
        } else {
            cosEnvio = 5.00;
            System.out.println("Se aplica un recargo de $5.00 al costo final del envio.");
            System.out.println("Costo final del envio: $" + cosEnvio);
        }
        sc.close();
    }
}
