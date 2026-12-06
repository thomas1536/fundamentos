/*
que ppida una hora al usuario y defina si es de la mañana, tarde o noche
 */
import java.util.Scanner;
public class ejer_1 {
    Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hora;
        System.out.println("Ingrese la hora: ");
        hora = sc.nextInt();
        if (hora >= 6 && hora < 12) {
            System.out.println("Es de la mañana.");
        } else if (hora >= 12 && hora < 18) {
            System.out.println("Es de la tarde.");
        } else if (hora >= 18 && hora < 24) {
            System.out.println("Es de la noche.");
        } else if (hora >= 0 && hora < 6) {
            System.out.println("Es de la madrugada.");
        } else {
            System.out.println("Hora no valida.");
        }
        sc.close();
    }
}
