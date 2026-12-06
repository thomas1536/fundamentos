/*sistema de automatizacion y aprobacion de creditos.
un banco requiere un algoritmo para preevaluar solicitudes de credito
para que el sistema emita un preaprobado, el solicitante debe cumplir 
estrictamente con los siguientes tres criterios lógicos simultáneamente: 
- tener una edad en el rango de 18 a 65 años (ambos límites inclusivos).
- demostrar un ingreso mensual superior a $1,500.00 USD O contar con el 
respaldo de un fiador solvente.
- NO tener reportes negativos activos en la central de riesgo financiero.
*/
import java.util.Scanner;
public class trabajo2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la edad: ");
        int edad = sc.nextInt();
        System.out.print("Ingrese el ingreso mensual: ");
        double ingresoMensual = sc.nextDouble();
        System.out.print("¿Tiene un fiador solvente? (true/false): ");
        boolean fiadorSolvente = sc.nextBoolean();
        System.out.print("¿Tiene reportes negativos? (true/false): ");
        boolean reportesNegativos = sc.nextBoolean();

        boolean preaprobado = (edad >= 18 && edad <= 65) && (ingresoMensual > 1500.00 || fiadorSolvente) && !reportesNegativos;

        if (preaprobado) {
            System.out.println("Solicitud de crédito preaprobada.");
        } else {
            System.out.println("Solicitud de crédito no preaprobada.");
        }
        sc.close();
    }

}
