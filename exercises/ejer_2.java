/* 
thomas gutierrez 
pedir la nota final de un estudiante y decir si aprobo o no, la nota minima para aprobar es de 3.0, si la nota es menor
a 2.9, el estudiante reprobo, si la nota  es mayor a 4.0, el estudiante obtuvo una excelente nota
16/09/2026
*/
import java.util.Scanner;
public class ejer_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota;
        System.out.println("Ingrese la nota final: ");
        nota = sc.nextDouble();
        if (nota >= 0.0  && nota <= 3.0) {
            System.out.println("El estudiante aprobó.");
        } else {
            System.out.println("El estudiante reprobo.");
        }
        if (nota > 4.0) {
            System.out.println("El estudiante obtuvo una excelente nota.");
        }
        sc.close();
    }
}
