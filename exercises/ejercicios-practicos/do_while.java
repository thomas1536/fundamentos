/* Adivinar el numero que calcula el sistema */
import java.util.Random;
import java.util.Scanner;

public class do_while {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        String respuesta;

        do {
            int numeroSecreto = random.nextInt(100) + 1;
            int intento;
            int contador = 0;

            System.out.println("Adivina el numero que estoy pensando, entre 1 y 100.");

            do {
                System.out.print("Ingresa tu intento: ");
                intento = sc.nextInt();
                contador++;

                if (intento < numeroSecreto) {
                    System.out.println("El numero es mayor.");
                } else if (intento > numeroSecreto) {
                    System.out.println("El numero es menor.");
                }
            } while (intento != numeroSecreto);

            System.out.println("Correcto. Adivinaste en " + contador + " intento(s).");

            do {
                System.out.print("¿Quieres volver a jugar? (s/n): ");
                respuesta = sc.next().toLowerCase();
            } while (!respuesta.equals("s") && !respuesta.equals("n"));
        } while (respuesta.equals("s"));

        sc.close();
    }
}
