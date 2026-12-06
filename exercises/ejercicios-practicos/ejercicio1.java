/* crea un programa que calcule el precio final
   de una compra y de un descuento según el monto total */

import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double buy, discount = 0.00;

        System.out.println("Ingrese el monto total de la compra: ");
        buy = sc.nextDouble();

        if (buy < 50.00){
            discount = 0.00;
            System.out.println("No hay descuento aplicado.");
        } else if (buy >= 50.00 && buy < 100.00){
            discount = buy * 0.10;
            System.out.println("Se aplicó un descuento del 10%.");
        }else if (buy >= 100.00 && buy < 199.00){
            discount = buy * 0.15;
            System.out.println("Se aplicó un descuento del 15%.");
        }else if (buy >= 200.00){
            discount = buy * 0.20;
            System.out.println("Se aplicó un descuento del 20%.");
        }
        
        System.out.println("El descuento aplicado es de: $" + discount);
        sc.close();
        System.out.println("El precio final de la compra es: $" + (buy - discount));
    }
}