/* Ejemplo de bucles for y while 
de 10 a 1 y de 1 a 10 */
import java.util.Scanner;
public class ejercicios_forywhile {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        int j = 1;
        while (j <= 10) {
            System.out.println(j);
            j++;
        }
        for(int i = 10; i >= 1; i--){
            System.out.println(i);
        }
        int k = 1;
        while(k>= 10){
            System.out.println(k);
            k--;
        }
        /*hacer las tablas de multiplicar */
        int dato;
        Scanner cs=new Scanner(System.in);
        System.out.println("ingresa la tabla que quiere ver: ");
        dato = cs.nextInt();
        for(int i = 1; i <= 10; i++){
            System.out.println(dato + " x " + i + " = " + (dato * i));
        }
        cs.close();   
        int tabla;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la tabla de multiplicar que desea ver: ");
        tabla = sc.nextInt();
        while(tabla < 1 || tabla > 10){
            System.out.println("La tabla ingresada no es válida. Por favor, ingrese un número entre 1 y 10.");
            System.out.print("Ingrese la tabla de multiplicar que desea ver: ");
            tabla = sc.nextInt();
        }
        sc.close();
    }
}



