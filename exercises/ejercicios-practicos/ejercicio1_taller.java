/*un centro de servicio tecnico nesecita automatizar la evaluacion 
de garantias para telefonos celulares.
el sistema debe determinar si la reparacion esta cubierta de forma 
gratuita, si requiere pago de deducibles, o si es rechazada definitivamente 
actualizando al cliente. las reglas son
1. la garantia es de 12 meses o menos desde la fecha de compra
y el equipo no presenta daños por liquidos.
2. si el equipo presenta el plan de proteccion extendida, el periodo de
cobertura se amplia a 24 meses y a demas se perdonan los daños por liquidos 
sin embargo hacer uso de esta cobertura sempre genera un cargo fijo 
de 50.00 usd 
3. si el dispositivo supera el limite de tiempo de la garantia o si
tiene daños por liquidos y no cuenta con la garantia extendida,
la garantia queda totalmente anulada.  */
import java.util.Scanner;
public class ejercicio1_taller {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int mg = 0;
        double cobrototal;
        boolean garantiaExtendida = false, danosLiquidos = false;

        System.out.print("¿Usted cuenta con garantia extendida? (true/false): ");
        garantiaExtendida = sc.nextBoolean();

        System.out.print("¿Hace cuanto tiempo compró el equipo? (meses): ");
        mg = sc.nextInt();

        System.out.print("¿El equipo presenta daños por líquidos? (true/false): ");
        danosLiquidos = sc.nextBoolean();

        if(garantiaExtendida && mg <= 24){
            cobrototal = 50.00;
            System.out.println("La garantia extendida aplica. Se cobra un cargo fijo de 50.00 USD.");
        }else if(mg <= 12 && danosLiquidos == false){
            System.out.println("El equipo está dentro de la garantia.");
        }else{
            System.out.println("El equipo no está dentro de la garantia o la garantia queda anulada.");
        }
        sc.close();
    }
}
