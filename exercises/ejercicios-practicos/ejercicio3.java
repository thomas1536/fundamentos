/*determinar el impuesto a pagar segun el salario mensual
de un empleado
1.000 exento de impuesto
1.001 - 2.500 10% de impuesto
2.501 - 4.000 18% de impuesto
mas 4.000 25% de impuesto */
import java.util.Scanner;
public class ejercicio3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double salario, impuesto = 0.00;
        System.out.println("Ingrese el salario mensual: ");
        salario = sc.nextDouble();
        if (salario <= 1000){
            impuesto = 0.00;
            System.out.println("No hay impuesto a pagar.");
        }else if (salario >= 1001 && salario <= 2500){
            impuesto = salario * 0.10;
            System.out.println("El impuesto a pagar es del 10%.");
            }else if (salario >= 2501 && salario <= 4000){
                impuesto = salario * 0.18;
                System.out.println("El impuesto a pagar es del 18%.");  
            }else if (salario > 4000){
                        impuesto = salario * 0.25;
                        System.out.println("El impuesto a pagar es del 25%.");
                    }
        System.out.println("El impuesto a pagar es de: $" + impuesto);
        sc.close();
    }
}
