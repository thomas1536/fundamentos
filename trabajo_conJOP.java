import javax.swing.JOptionPane;


public class trabajo_conJOP {

    public static void main(String[] args) {

        // RF0: carga inicial de datos (arreglos paralelos)
        String[] nombres = {"Ana", "Luis", "Sofía", "Carlos", "Valentina", "Jorge", "María", "Andrés", "Camila", "Pedro"};
        int[] edades = {17, 25, 34, 62, 19, 45, 70, 28, 15, 39};
        int[] planes = {1, 2, 3, 2, 1, 3, 1, 2, 1, 3};
        double[] saldos = {60000, 0, 130000, 45000, 0, 260000, 30000, 0, 60000, 90000};
        boolean[] activos = {true, true, false, true, true, true, false, true, true, true};
        int[] asistencias = new int[nombres.length];
        String[] historial = new String[5];

        double totalRecaudado = 0;
        int cantidadPagos = 0;

        int opcion;

        do {
            // RF1: menú principal
            String menu = "===== FITJAVAPOWER =====\n"
                    + "1. Listar socios\n"
                    + "2. Calcular mensualidad\n"
                    + "3. Registrar pago\n"
                    + "4. Registrar asistencia\n"
                    + "5. Ver últimos movimientos\n"
                    + "6. Activar / desactivar socio\n"
                    + "7. Estadísticas del gimnasio\n"
                    + "0. Salir\n\n"
                    + "Digite una opción:";
            opcion = leerInt(menu);

            if (opcion < 0 || opcion > 7) {
                JOptionPane.showMessageDialog(null, "Opción inválida");
            } else {
                switch (opcion) {

                    case 0: {
                        break;
                    }

                    case 1: {
                        String reporte = "";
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

                            reporte += (i + 1) + ". " + nombres[i] + " | Edad: " + edades[i] + " | Plan: " + nombrePlan + " | Saldo: $" + saldos[i] + " | Estado: " + estado + " | Asistencias: " + asistencias[i] + "\n";
                        }
                        JOptionPane.showMessageDialog(null, reporte, "Listado de socios", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }

                    // RF3: calcular mensualidad
                    case 2: {
                        int index = pedirSocio(nombres.length);

                        if (!activos[index]) {
                            JOptionPane.showMessageDialog(null, "Socio inactivo: debe reactivarse antes de pagar mensualidad");
                            break;
                        }

                        int diasMora = leerInt("Ingrese los días de mora:");
                        while (diasMora < 0) {
                            JOptionPane.showMessageDialog(null, "Los días de mora no pueden ser negativos");
                            diasMora = leerInt("Ingrese los días de mora:");
                        }

                        // 1. Valor base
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

                        // 2 y 3. Descuentos (se guardan como porcentaje)
                        float descuento = 0f;
                        if (edades[index] < 18 || edades[index] >= 60) {
                            descuento += 0.15f;
                        }
                        if (activos[index] && asistencias[index] >= 12) {
                            descuento += 0.05f;
                        }

                        // 4. Recargo por mora (por tramos de excedente)
                        double recargo = 0;
                        if (diasMora <= 5) {
                            recargo = 0;
                        } else if (diasMora <= 15) {
                            recargo = (diasMora - 5) * 1000;
                        } else {
                            recargo = 10000 + (diasMora - 15) * 2500;
                        }

                        double total = (base - (base * descuento)) + recargo;

                        String detalle = "Socio: " + nombres[index] + "\n"
                                + String.format("Valor base: $%.2f%n", base)
                                + String.format("Descuento aplicado: $%.2f%n", base * descuento)
                                + String.format("Recargo por mora: $%.2f%n", recargo)
                                + String.format("Total a pagar: $%.2f", total);
                        JOptionPane.showMessageDialog(null, detalle, "Mensualidad", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }

                    // RF4: registrar pago
                    case 3: {
                        int index = pedirSocio(nombres.length);

                        if (saldos[index] == 0) {
                            JOptionPane.showMessageDialog(null, "El socio está a paz y salvo");
                            break;
                        }

                        double monto = leerDouble("Saldo pendiente: $" + saldos[index] + "\nIngrese el monto a pagar:");
                        while (monto <= 0 || monto > saldos[index]) {
                            JOptionPane.showMessageDialog(null, "Monto inválido: debe ser mayor que 0 y no superar $" + saldos[index]);
                            monto = leerDouble("Saldo pendiente: $" + saldos[index] + "\nIngrese el monto a pagar:");
                        }

                        saldos[index] -= monto;
                        totalRecaudado += monto;
                        cantidadPagos++;
                        registrarMovimiento(historial, "Pago " + nombres[index] + " $" + monto);
                        JOptionPane.showMessageDialog(null, "Pago registrado. Nuevo saldo de " + nombres[index] + ": $" + saldos[index]);
                        break;
                    }

                    // RF5: registrar asistencia
                    case 4: {
                        int index = pedirSocio(nombres.length);

                        if (!activos[index]) {
                            JOptionPane.showMessageDialog(null, "El socio está inactivo: debe reactivarse antes de registrar asistencia");
                            break;
                        }

                        char respuesta;
                        do {
                            respuesta = leerChar("¿Confirmar asistencia? (S/N)");
                        } while (respuesta != 'S' && respuesta != 's' && respuesta != 'N' && respuesta != 'n');

                        if (respuesta == 'S' || respuesta == 's') {
                            asistencias[index] += 1;
                            registrarMovimiento(historial, "Asistencia " + nombres[index]);
                            JOptionPane.showMessageDialog(null, "Asistencia registrada: " + nombres[index]);
                        } else {
                            JOptionPane.showMessageDialog(null, "Asistencia cancelada");
                        }
                        break;
                    }

                    // RF6: ver historial
                    case 5: {
                        String reporte = "";
                        boolean hayMovimientos = false;
                        for (int i = 0; i < historial.length; i++) {
                            if (historial[i] != null) {
                                reporte += (i + 1) + ". " + historial[i] + "\n";
                                hayMovimientos = true;
                            }
                        }
                        if (!hayMovimientos) {
                            reporte = "Sin movimientos registrados";
                        }
                        JOptionPane.showMessageDialog(null, reporte, "Últimos movimientos", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }

                    // RF7: activar / desactivar socio
                    case 6: {
                        int index = pedirSocio(nombres.length);

                        activos[index] = !activos[index];

                        String estado;
                        if (activos[index]) {
                            estado = "Activo";
                        } else {
                            estado = "Inactivo";
                        }

                        registrarMovimiento(historial, "Cambio de estado " + nombres[index] + ": " + estado);
                        JOptionPane.showMessageDialog(null, "El socio " + nombres[index] + " ahora está " + estado);
                        break;
                    }

                    // RF8: estadísticas
                    case 7: {
                        int activosCont = 0;
                        int inactivosCont = 0;
                        int sumaEdades = 0;
                        double totalSaldos = 0;
                        double mayorSaldo = saldos[0];
                        int indiceMayor = 0;

                        for (int i = 0; i < nombres.length; i++) {
                            if (activos[i]) {
                                activosCont++;
                            } else {
                                inactivosCont++;
                            }
                            sumaEdades += edades[i];
                            totalSaldos += saldos[i];

                            if (saldos[i] > mayorSaldo) {
                                mayorSaldo = saldos[i];
                                indiceMayor = i;
                            }
                        }

                        double promedioEdades = (double) sumaEdades / nombres.length;

                        String reporte = "Socios activos: " + activosCont + "\n"
                                + "Socios inactivos: " + inactivosCont + "\n"
                                + "Edad promedio: " + promedioEdades + "\n"
                                + "Total de saldos pendientes: $" + totalSaldos + "\n"
                                + "Socio con mayor saldo: " + nombres[indiceMayor] + " ($" + mayorSaldo + ")\n"
                                + "Total recaudado: $" + totalRecaudado + "\n"
                                + "Pagos realizados: " + cantidadPagos + "\n\n"
                                + "--- Nivel de asistencia ---\n";

                        for (int i = 0; i < nombres.length; i++) {
                            String nivel;
                            if (asistencias[i] >= 12) {
                                nivel = "Alto";
                            } else if (asistencias[i] >= 6) {
                                nivel = "Medio";
                            } else if (asistencias[i] >= 1) {
                                nivel = "Bajo";
                            } else {
                                nivel = "Sin asistencia";
                            }
                            reporte += nombres[i] + ": " + nivel + "\n";
                        }
                        JOptionPane.showMessageDialog(null, reporte, "Estadísticas del gimnasio", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
            }
        } while (opcion != 0);

        JOptionPane.showMessageDialog(null, "Gracias por usar FitJavaPower");
    }

    // Registra un movimiento en la posición 0 desplazando los demás a la derecha
    static void registrarMovimiento(String[] historial, String movimiento) {
        for (int k = historial.length - 1; k > 0; k--) {
            historial[k] = historial[k - 1];
        }
        historial[0] = movimiento;
    }

    // Pide el número de socio (1 a cantidad), lo valida con while y devuelve el índice base 0
    static int pedirSocio(int cantidad) {
        int socio = leerInt("Ingrese el número del socio (1-" + cantidad + "):");
        while (socio < 1 || socio > cantidad) {
            JOptionPane.showMessageDialog(null, "Número de socio inválido");
            socio = leerInt("Ingrese el número del socio (1-" + cantidad + "):");
        }
        return socio - 1;
    }

    // Lee un entero. Si presiona Cancelar, el programa termina. Si escribe letras, vuelve a pedir.
    static int leerInt(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) {
                System.exit(0);
            }
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe digitar un número entero");
            }
        }
    }

    // Lee un decimal. Si presiona Cancelar, el programa termina. Si escribe letras, vuelve a pedir.
    static double leerDouble(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) {
                System.exit(0);
            }
            try {
                return Double.parseDouble(texto.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe digitar un número válido");
            }
        }
    }

    // Lee un carácter (el primero del texto). Si no escribe nada, devuelve un espacio.
    static char leerChar(String mensaje) {
        String texto = JOptionPane.showInputDialog(mensaje);
        if (texto == null) {
            System.exit(0);
        }
        texto = texto.trim();
        if (texto.isEmpty()) {
            return ' ';
        }
        return texto.charAt(0);
    }
}