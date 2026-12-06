/*El profe Julian necesita un sistema que le ayude a
calcular la nota final de sus estudiantes, el sistema
Debe pedir 3 notas guardarlas en un arreglo de tipo float
y promediar la nota final!
*/
public class trabajo_arreglos {
    public static void main(String[] args) {
        float[] notas = new float[3];
        float suma = 0, promedio;

        java.util.Scanner sc = new java.util.Scanner(System.in);

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextFloat();
            suma += notas[i];
        }

        promedio = suma / notas.length;
        System.out.println("El promedio final es: " + promedio);

        sc.close();
    }
}
