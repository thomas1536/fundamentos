/*una empresa de energia nesecita un algoritmo para calcular la factura 
mensual de sus clientes. el costo no es lineal, sino que depende 
de cuanto se consume y del tipo de contrato.
el sistema debe calcualar el total a pagar basandose en las siguientes 
reglas
1 el costo del consumo se calcula por tramos: los primeros 150KWh
(kilovatios hora) tiene una tarifa economica de $0.10 por KWh,
cualquier consumo que supere el limite de 150KWh, se cobra a una tarifa
superior de $0.15 por KWh adicional.
si el contrato de el cliente es comercial, se aplica un cargo fijo 
de mantenimiento de 25.00 al total de la factura
si el contrato no es comercial y el cliente logro mantener un consumo 
optimo de 100kwh o menos, se le premia con un subsidio ecologico de 
10.00 al total de su factura. */
import java.util.Scanner;
public class ejercicio2_taller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int consumo;
        boolean contratoComercial;
        double totalFactura = 0.0;
        System.out.print("Ingrese el consumo en KWh: ");
        consumo = sc.nextInt();
        System.out.print("Ingrese el tipo de contrato (true para comercial, false para no comercial): ");
        contratoComercial = sc.nextBoolean();
        if(consumo <= 150){
            totalFactura = consumo * 0.10;
        } else {
            totalFactura = (150 * 0.10) + ((consumo - 150) * 0.15);
        }
        if(contratoComercial){
            totalFactura += 25.00;
        }
        System.out.println("El total de la factura es: $" + totalFactura);
        sc.close();
    }
}
