/*un usuario intenta ingresar a una plataforma. evalua
su acceso con base en 3 variables
edad
suscripcion
admin
 */
import java.util.Scanner;
public class ejercicio4 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int edad;
        boolean suscripction, admin;

        System.out.println("ingrese su edad: ");
        edad = sc.nextInt();

        System.out.println("ingrese si tiene suscripcion (true/false): ");
        suscripction = sc.nextBoolean();

        System.out.println("ingrese si es admin (true/false): ");
        admin = sc.nextBoolean();

        if (edad >= 18 && suscripction == true || admin == true){
            System.out.println("acceso permitido");

        }else{

            System.out.println("acceso denegado");
        }
        sc.close(); 
    }
}
