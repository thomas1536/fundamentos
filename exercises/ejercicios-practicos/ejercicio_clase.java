/*
Enunciado del ejercicio: Sistema de liquidación de alquiler de vehículos

Una agencia de renta de autos llamado JavaCar necesita un programa para 
calcular el monto final que un cliente debe pagar al devolver un vehículo. 
El sistema debe basarse en un costo diario base de $40.00 USD y procesar 
la información del cliente siguiendo estas reglas de negocio:

1. Al monto base (días de alquiler multiplicados por la tarifa) 
se le debe sumar una penalidad de $20.00 USD si el vehículo fue 
entregado después de la fecha límite.
2. Si el vehículo se devuelve con un nivel de tanque de combustible 
inferior al 50%, se debe cobrar un cargo adicional de $15.00 USD por
servicio de repostaje.
3. Existe un programa de fidelidad: si el cliente entrega el vehículo 
a tiempo, con el tanque al 50% o más, y sin ningún tipo de daño físico, 
se le debe descontar $10.00 USD del total a pagar.
4. El programa debe evaluar las condiciones, actualizar el saldo de 
forma dinámica y mostrar el monto final a facturar.
Pueden usar, Librería JOptionPane o Scanner, la que usted elija */
import java.util.Scanner;
public class ejercicio_clase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int diasAlquiler;
        double montoBase;
        double montoTotal = 0;
        double penalidad = 20.00;
        double cargoRepostaje = 15.00;
        double descuentoFidelidad = 10.00;
        boolean entregadoTarde;
        boolean tanqueBajo;
        boolean sinDanios;
        System.out.print("Ingrese la cantidad de días de alquiler: ");
        diasAlquiler = sc.nextInt();
        montoBase = diasAlquiler * 40.00;
        System.out.print("¿El vehículo fue entregado después de la fecha límite? (true/false): ");
        entregadoTarde = sc.nextBoolean();
        System.out.print("¿El nivel del tanque es inferior al 50%? (true/false): ");
        tanqueBajo = sc.nextBoolean();
        System.out.print("¿El vehículo fue devuelto sin daños físicos? (true/false): ");
        sinDanios = sc.nextBoolean();
        montoTotal = montoBase;
        if(entregadoTarde) {
            montoTotal += penalidad;
        }
        if(tanqueBajo) {
            montoTotal += cargoRepostaje;
        }
        if(!entregadoTarde && !tanqueBajo && sinDanios) {
            montoTotal -= descuentoFidelidad;
        }
        System.out.println("El monto total a pagar es: $" + montoTotal);
        sc.close();
    }
}
