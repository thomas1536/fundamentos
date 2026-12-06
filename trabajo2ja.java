import java.util.Arrays;
import java.util.Scanner;
public class trabajo2ja {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String[] nombres = {"ana", "luis", "sofia", "carlos", "valentina", "jorge", "maria", "andres", "camila", "pedro"};
    int[] edades = {17, 25, 34, 62, 19, 45, 70, 28, 15, 39};
    int[] planes = {1, 2, 3, 2, 1, 3, 1, 2, 1, 3};
    double[] saldos = {60000, 0, 130000, 45000, 0, 260000, 30000, 0, 60000, 90000};
    boolean[] activos = {true, true, false, true, true, true, false, true, true, true};
    int[] asistencias = new int[nombres.length];
    String[] historial = new String[5];

    double totalrecaudo = 0;
    int cantidadpagos = 0;

    int opcion = 0;

    do{
        System.out.println("----menu javafitpower------");
        System.out.println("1. listar socios");
        System.out.println("2. calcular mensualidad");
        System.out.println("3. registrar un pago");
        System.out.println("4. registrar asitencias");
        System.out.println("5. activar y desactivar socios");
        System.out.println("6. ver historial de movimientos");
        System.out.println("7. estadisticas del gymnacio");
        System.out.println("0. salir");
        System.out.print("ingrese una opcion: ");
        opcion = sc.nextInt();

        if (opcion < 0 || opcion >7){
            System.out.println("opcion invalida");
        }else{
            switch (opcion) {

                case 0:{
                    break;
                }

                case 1:
                    for (int i = 0; i < nombres.length; i++) {
                        String nombrePlan = "";
                        switch (planes[i]) {
                            case 1:
                                nombrePlan = "Básico";
                                break;
                            case 2:
                                nombrePlan = "Estándar";
                                break;
                            case 3:
                                nombrePlan = "Premium";
                                break;
                        }

                        String estado;
                        if (activos[i]) {
                            estado = "Activo";
                        } else {
                            estado = "Inactivo";
                        }
                        
                        System.out.println((i + 1) + ". " + nombres[i] + " | Edad: " + edades[i] + " | Plan: " + nombrePlan + " | Saldo: $" + saldos[i] + " | Estado: " + estado+ " | Asistencias: " + asistencias[i]);
                    }
                    break;

                    case 2: {

                    System.out.print("Ingrese el numero del socio (1-10): ");
                    int socio = sc.nextInt();

                    while (socio < 1 || socio > nombres.length) {
                        System.out.println("Numero de socio invalido");
                        System.out.print("Ingrese el numero del socio (1-10): ");
                        socio = sc.nextInt();
                    }
                    int index = socio - 1;

                    if (!activos[index]) {
                        System.out.println("Socio inactivo: debe reactivarse antes de pagar mensualidad");
                        break;
                    }

                    System.out.print("Ingrese los dias de mora: ");
                    int diasMora = sc.nextInt();

                    while (diasMora < 0) {
                        System.out.println("Dias de mora invalidos");
                        System.out.print("Ingrese de nuevo los dias de mora: ");
                        diasMora = sc.nextInt();
                    }

                    // Valor base segun el plan
                    double base = 0;
                    switch (planes[index]) {
                        case 1:
                            base = 60000;
                            break;
                        case 2:
                            base = 90000;
                            break;
                        case 3:
                            base = 130000;
                            break;
                    }

                    // Descuento (guarda el PORCENTAJE)
                    float descuento = 0f;
                    if (edades[index] < 18 || edades[index] >= 60) {
                        descuento += 0.15f;
                    }
                    if (activos[index] && asistencias[index] >= 12) {
                        descuento += 0.05f;
                    }

                    // Recargo por mora (en PESOS, por excedente)
                    double recargo = 0;
                    if (diasMora <= 5) {
                        recargo = 0;
                        System.out.println("No hay recargo por mora");
                    } else if (diasMora > 5 && diasMora <= 15) {
                        recargo = (diasMora - 5) * 1000;
                        System.out.println("Recargo por mora: $" + recargo);
                    }else if (diasMora > 15) {
                        recargo = 10000 + (diasMora - 15) * 2500;
                        System.out.println("Recargo por mora: $" + recargo);
                    }

                    // Total
                    double total = (base - (base * descuento)) + recargo;

                    // Detalle
                    System.out.println("Valor base: $" + base);
                    System.out.println("Descuento aplicado: $" + (base * descuento));
                    System.out.println("Recargo por mora: $" + recargo);
                    System.out.println("Total a pagar: $" + total);
                    break;
                }
                case 3: {
                    System.out.println("Ingrese el numero del socio (1-10): ");
                    int socio = sc.nextInt();

                    while (socio < 1 || socio > nombres.length) {
                        System.out.println("Numero de socio invalido");
                        System.out.print("Ingrese el numero del socio (1-10): ");
                        socio = sc.nextInt();
                    }

                    int index = socio - 1;

                    if (saldos[index] == 0) {
                        System.out.println("el socio no tiene saldo pendiente");
                        break;
                    }

                    System.out.println("ingresa el monto que desea pagar: ");
                    double monto = sc.nextDouble();

                    while (monto <= 0 || monto > saldos[index]) {
                        System.out.println("Monto invalido, debe ser mayor a 0 y menor o igual al saldo pendiente");
                        System.out.print("Ingrese el monto que desea pagar: ");
                        monto = sc.nextDouble();
                    }

                    saldos[index] -= monto;
                    totalrecaudo += monto;
                    cantidadpagos++;
                    registrarMovimiento(historial, "pago " + nombres[index] + " $ " + monto);
                    
                    break;
                }
                case 4: {

                    System.out.println("Ingrese el numero del socio (1-10): ");
                    int socio = sc.nextInt();

                    while (socio < 1 || socio > nombres.length) {
                        System.out.println("Numero de socio invalido");
                        System.out.print("Ingrese el numero del socio (1-10): ");
                        socio = sc.nextInt();
                    }
                    int index = socio - 1;

                    if (!activos[index]) {
                        System.out.println("El Socio está inactivo,  debe reactivarse antes de registrar asistencia");
                        break;
                    }
                    char respuesta;
                    do {
                    System.out.println("¿desea registrar asistencia? (S/N): " );
                    respuesta = sc.next().charAt(0);
                    }while (respuesta != 'S' && respuesta != 'N' && respuesta != 's' && respuesta != 'n');
                    if (respuesta == 's' || respuesta == 'S') {
                        asistencias[index] += 1;
                        registrarMovimiento (historial, "asistencia " + nombres[index]);
                        System.out.println("asistencia registrada " + nombres[index]);
                    }else {
                        System.out.println("asistencia cancelada");
                    }
                    break;
                }
                case 5: {
                    
                    System.out.println("Ingrese el numero del socio (1-10): ");
                    int socio = sc.nextInt();

                    while (socio < 1 || socio > nombres.length) {
                        System.out.println("Numero de socio invalido");
                        System.out.print("Ingrese el numero del socio (1-10): ");
                        socio = sc.nextInt();
                    }
                    int index = socio - 1;

                    activos[index] = !activos[index];
                    String estado;
                    if (activos[index]){
                        estado = "Activo";
                    } else {
                        estado = "Inactivo";
                    }
                    System.out.println("El socio " + nombres[index] + " ahora está " + estado);
                    registrarMovimiento(historial, "cambio estado " + nombres[index] + " a " + estado);
                    break;
                }
                case 6: {
                    
                    boolean hayMoviminetos = false;
                    System.out.println("=== Historial de Movimientos ===");
                    for (int i = 0; i < historial.length; i++) {
                        if (historial[i] != null){
                            System.out.println((i + 1) + ". " + historial[i]);
                            hayMoviminetos = true;
                        }
                    }
                    if (!hayMoviminetos) {
                        System.out.println("No hay movimientos registrados.");
                    }
                    break;
                }
                case 7: {
                    int activosCont = 0;
                    int inactivosCont = 0;
                    int sumaEdades = 0;
                    double totalSaldos = 0;
                    double mayorSaldo = saldos[0];
                    int indiceMayor = 0;

                    for (int i = 0; i < nombres.length; i++){
                        if (activos[i]){
                            activosCont++;
                        } else {
                            inactivosCont++;
                        }
                        sumaEdades += edades[i];
                        totalSaldos += saldos[i];

                        if (saldos[i] > mayorSaldo){
                            mayorSaldo = saldos[i];
                            indiceMayor = i;
                        }
                    }
                    double promedioEdades = (double) sumaEdades / nombres.length;
                    System.out.println("====ESTADISTICAS====");
                    System.out.println("Cantidad de socios activos: " + activosCont);
                    System.out.println("Cantidad de socios inactivos: " + inactivosCont);
                    System.out.println("Promedio de edades: " + promedioEdades);
                    System.out.println("Total de saldos pendientes: $" + totalSaldos);
                    System.out.println("Socio con mayor saldo pendiente: " + nombres[indiceMayor] + " con un saldo de $" + mayorSaldo);
                    System.out.println("Total recaudado: $" + totalrecaudo);
                    System.out.println("Cantidad de pagos realizados: " + cantidadpagos);

                    System.out.println("Cantidad de asistencias registradas por socio:");
                    for (int i = 0; i < nombres.length; i++) {
                        String nivel;
                        if (asistencias[i] >= 12){
                            nivel = "alto";
                        }else if (asistencias[i] >= 6){
                            nivel = "medio";
                        }else if (asistencias[i] >= 1){
                            nivel = "bajo";
                        }else{
                            nivel = "ninguno";
                        }
                        System.out.println(nombres[i] + ": " + nivel);
                    }
                }
            }
        }
    } while (opcion != 0);
        System.out.println("saliendo del programa");
        sc.close();
    }

    static void registrarMovimiento(String[] historial, String movimiento) {
        for (int k = historial.length - 1; k > 0; k--) {
            historial[k] = historial[k - 1];
        }
        historial[0] = movimiento;
    }
}

