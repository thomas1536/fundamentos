/*dados tres lados de un triangulo (ladoA, ladoB, ladoC),
determinar primero si forman un triangulo valido (la suma de 
lados siempre debe ser mayor que el tercer lado). Si es valido, 
clasificarlo, Equilatero, Isosceles o Escaleno, si no cumple la 
regla mostrar un mensaje de error.*/
import java.util.Scanner;
public class ejercicio2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double ladoA, ladoB, ladoC;
        System.out.println("Ingrese el valor del lado A: ");
        ladoA = sc.nextDouble();
        System.out.println("Ingrese el valor del lado B: ");
        ladoB = sc.nextDouble();
        System.out.println("Ingrese el valor del lado C: ");
        ladoC = sc.nextDouble();
        if (ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA) {
            if (ladoA == ladoB && ladoB == ladoC){
                System.out.println("el triangulo es Equilatero");
            }else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC){
                System.out.println("el triangulo es Isosceles");
            }else{
                System.out.println("el triangulo es Escaleno");
            }
        }else{
            System.out.println("los lados ingresados no forman un triangulo valido");
        }
        sc.close();
    }
}
