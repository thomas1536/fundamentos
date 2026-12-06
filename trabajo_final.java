/*
 * ============================================================
 *  PROYECTO: Sistema de Gestión de Gimnasio "FitJavaPower"
 *  Aplicación de consola que administra socios, pagos y
 *  asistencias de un gimnasio usando ArrayList.
 * ============================================================
 */

// Importaciones necesarias:
// ArrayList -> listas dinámicas que reemplazan a los arreglos estáticos
// Arrays    -> para cargar los datos iniciales con Arrays.asList(...)
// Scanner   -> para leer los datos que digita el usuario por consola
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class trabajo_final {

    // ============================================================
    //  DECLARACIÓN DE VARIABLES GLOBALES (static)
    //  Son static para poder usarlas desde todos los métodos
    //  sin tener que pasarlas como parámetros.
    // ============================================================

    // Objeto Scanner único para leer del teclado en todo el programa
    static Scanner sc = new Scanner(System.in);

    // RF0: LISTAS PARALELAS
    // La posición i de cada lista corresponde al MISMO socio.
    // Ejemplo: nombres.get(0) = "Ana", edades.get(0) = 17, planes.get(0) = 1 ...
    // Se cargan con datos de ejemplo al iniciar el programa.
    static ArrayList<String> nombres = new ArrayList<>(Arrays.asList(
            "Ana", "Luis", "Sofía", "Carlos", "Valentina", "Jorge", "María", "Andrés", "Camila", "Pedro"));
    static ArrayList<Integer> edades = new ArrayList<>(Arrays.asList(17, 25, 34, 62, 19, 45, 70, 28, 15, 39));
    // Código del plan: 1 = Básico, 2 = Estándar, 3 = Premium
    static ArrayList<Integer> planes = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 1, 3, 1, 2, 1, 3));
    // Saldo pendiente de cada socio (en pesos COP)
    static ArrayList<Double> saldos = new ArrayList<>(Arrays.asList(
            60000.0, 0.0, 130000.0, 45000.0, 0.0, 260000.0, 30000.0, 0.0, 60000.0, 90000.0));
    // Estado de cada socio: true = activo, false = inactivo
    static ArrayList<Boolean> activos = new ArrayList<>(Arrays.asList(
            true, true, false, true, true, true, false, true, true, true));
    // Asistencias del mes de cada socio (se llena con ceros al iniciar main)
    static ArrayList<Integer> asistencias = new ArrayList<>();

    // RF6: HISTORIAL DE MOVIMIENTOS
    // Guarda como máximo los 5 últimos movimientos.
    // El más reciente siempre queda en la posición 0.
    static ArrayList<String> historial = new ArrayList<>();
    static final int MAX_HISTORIAL = 5; // constante: tamaño máximo del historial

    // RF4: ACUMULADOR Y CONTADOR DE PAGOS DE LA SESIÓN
    static double totalRecaudado = 0; // acumulador: suma de todos los pagos
    static int cantidadPagos = 0;     // contador: cuántos pagos se han hecho

    // ============================================================
    //  MÉTODO PRINCIPAL
    //  Muestra el menú y lo repite hasta que el usuario elija 0.
    // ============================================================
    public static void main(String[] args) {

        // Inicializa la lista de asistencias en 0 para cada socio
        // (equivale a "new int[nombres.length]" con arreglos)
        for (int i = 0; i < nombres.size(); i++) {
            asistencias.add(0);
        }

        int opcion;

        // RF1: do-while -> el menú se muestra al menos una vez y se repite
        do {
            // Impresión del menú principal
            System.out.println("\n===== FITJAVAPOWER =====");
            System.out.println("1. Listar socios");
            System.out.println("2. Calcular mensualidad");
            System.out.println("3. Registrar pago");
            System.out.println("4. Registrar asistencia");
            System.out.println("5. Ver últimos movimientos");
            System.out.println("6. Activar / desactivar socio");
            System.out.println("7. Estadísticas del gimnasio");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = leerEntero();

            // Validación del rango: si la opción es inválida, avisa y vuelve a pedirla
            // ("continue" salta al final del do-while y evalúa la condición)
            if (opcion < 0 || opcion > 7) {
                System.out.println("Opción inválida");
                continue;
            }

            // switch-case: ejecuta el método correspondiente a cada opción
            switch (opcion) {
                case 1: listarSocios(); break;
                case 2: calcularMensualidad(); break;
                case 3: registrarPago(); break;
                case 4: registrarAsistencia(); break;
                case 5: verHistorial(); break;
                case 6: cambiarEstado(); break;
                case 7: estadisticas(); break;
                case 0: System.out.println("¡Hasta pronto!"); break;
            }
        } while (opcion != 0); // el ciclo termina solo cuando el usuario digita 0
    }

    // ============================================================
    //  MÉTODOS AUXILIARES (UTILIDADES)
    // ============================================================

    /**
     * Lee un número entero del teclado.
     * Si el usuario escribe algo que no es un entero (letras, decimales),
     * descarta la entrada y lo vuelve a pedir, evitando que el programa falle.
     */
    static int leerEntero() {
        while (!sc.hasNextInt()) {   // mientras lo digitado NO sea un entero...
            sc.next();               // ...se descarta esa entrada
            System.out.print("Digite un número entero: ");
        }
        int n = sc.nextInt();
        sc.nextLine(); // limpia el salto de línea que queda en el buffer
        return n;
    }

    /**
     * Igual que leerEntero(), pero para números decimales (double).
     * Se usa para leer el monto de un pago.
     */
    static double leerDouble() {
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Digite un número válido: ");
        }
        double d = sc.nextDouble();
        sc.nextLine();
        return d;
    }

    /**
     * Pide al usuario el número de un socio.
     * Al usuario se le muestra del 1 al 10, pero internamente se usa
     * el índice base 0 (indice = numero - 1).
     * Un while repite la pregunta hasta que el número esté en rango.
     */
    static int pedirSocio() {
        System.out.print("Número de socio (1-" + nombres.size() + "): ");
        int numero = leerEntero();
        while (numero < 1 || numero > nombres.size()) {
            System.out.print("Número fuera de rango. Digite de 1 a " + nombres.size() + ": ");
            numero = leerEntero();
        }
        return numero - 1; // conversión a índice base 0
    }

    /**
     * Convierte el código del plan (1, 2 o 3) en su nombre usando switch.
     */
    static String nombrePlan(int plan) {
        String nombre;
        switch (plan) {
            case 1: nombre = "Básico"; break;
            case 2: nombre = "Estándar"; break;
            case 3: nombre = "Premium"; break;
            default: nombre = "Desconocido"; // por si llega un código inesperado
        }
        return nombre;
    }

    /**
     * Devuelve el valor mensual (COP) de un plan usando switch.
     * Básico = 60.000, Estándar = 90.000, Premium = 130.000.
     */
    static double valorPlan(int plan) {
        double valor;
        switch (plan) {
            case 1: valor = 60000; break;
            case 2: valor = 90000; break;
            case 3: valor = 130000; break;
            default: valor = 0;
        }
        return valor;
    }

    /**
     * RF6: Guarda un movimiento en el historial.
     * add(0, ...) inserta al inicio y desplaza automáticamente los demás
     * elementos hacia la derecha. Si la lista supera 5 elementos,
     * se elimina el último (el más antiguo).
     */
    static void registrarMovimiento(String movimiento) {
        historial.add(0, movimiento);
        if (historial.size() > MAX_HISTORIAL) {
            historial.remove(historial.size() - 1);
        }
    }

    // ============================================================
    //  RF2: LISTAR SOCIOS
    //  Recorre las listas con un for y muestra los datos de cada socio.
    // ============================================================
    static void listarSocios() {
        // Encabezado de la tabla
        System.out.println("\n#  Nombre       Edad  Plan      Saldo        Estado    Asist.");

        // for: recorre desde 0 hasta size()-1 (equivalente a .length en arreglos)
        for (int i = 0; i < nombres.size(); i++) {
            // Operador ternario: si activos.get(i) es true -> "Activo", si no -> "Inactivo"
            String estado = activos.get(i) ? "Activo" : "Inactivo";

            // printf alinea las columnas; se muestra i+1 porque al usuario se le
            // presentan los socios del 1 al 10
            System.out.printf("%-2d %-12s %-5d %-9s $%-11.1f %-9s %d%n",
                    i + 1, nombres.get(i), edades.get(i), nombrePlan(planes.get(i)),
                    saldos.get(i), estado, asistencias.get(i));
        }
    }

    // ============================================================
    //  RF3: CALCULAR MENSUALIDAD
    //  Valor base - descuentos + recargo por mora.
    // ============================================================
    static void calcularMensualidad() {
        int i = pedirSocio(); // índice del socio elegido

        // Si el socio está inactivo no se calcula nada: se advierte y se sale del método
        if (!activos.get(i)) {
            System.out.println("Socio inactivo: debe reactivarse antes de pagar mensualidad");
            return;
        }

        // Se piden los días de mora y se valida (entero >= 0) con un while
        System.out.print("Días de mora (>= 0): ");
        int dias = leerEntero();
        while (dias < 0) {
            System.out.print("Debe ser mayor o igual a 0: ");
            dias = leerEntero();
        }

        // PASO 1: valor base según el plan del socio
        double base = valorPlan(planes.get(i));

        // PASO 2 y 3: descuentos (se acumulan en una variable float)
        float descuentoTotal = 0f;

        // Descuento por edad: 15% si es menor de 18 O tiene 60 años o más (operador ||)
        if (edades.get(i) < 18 || edades.get(i) >= 60) {
            descuentoTotal += 0.15f;
        }
        // Descuento por constancia: 5% adicional si está activo Y tiene 12+ asistencias (operador &&)
        if (activos.get(i) && asistencias.get(i) >= 12) {
            descuentoTotal += 0.05f;
        }

        // PASO 4: recargo por mora, calculado por tramos (excedentes)
        double recargo;
        if (dias <= 5) {
            // 0 a 5 días: sin recargo
            recargo = 0;
        } else if (dias <= 15) {
            // 6 a 15 días: $1.000 por cada día que exceda de 5
            recargo = (dias - 5) * 1000;
        } else {
            // más de 15 días: $10.000 fijos (tramo anterior) + $2.500 por cada día sobre 15
            // Ejemplo: 20 días -> 10.000 + (20-15)*2.500 = 22.500
            recargo = 10000 + (dias - 15) * 2500;
        }

        // Cálculo final: los paréntesis respetan la jerarquía de operadores
        double total = (base - (base * descuentoTotal)) + recargo;

        // Se muestra el detalle completo
        System.out.println("\n--- Detalle de mensualidad: " + nombres.get(i) + " ---");
        System.out.println("Valor base: $" + base);
        System.out.println("Descuento aplicado: " + (descuentoTotal * 100) + "% (-$" + (base * descuentoTotal) + ")");
        System.out.println("Recargo por mora: $" + recargo);
        System.out.println("TOTAL A PAGAR: $" + total);
    }

    // ============================================================
    //  RF4: REGISTRAR PAGO
    //  Abona un monto al saldo pendiente de un socio.
    // ============================================================
    static void registrarPago() {
        int i = pedirSocio();

        // Si no debe nada, se informa y se regresa al menú
        if (saldos.get(i) <= 0) {
            System.out.println("El socio está a paz y salvo");
            return;
        }

        System.out.println("Saldo pendiente: $" + saldos.get(i));
        System.out.print("Monto a pagar: ");
        double monto = leerDouble();

        // Validación con condición múltiple: el monto debe ser > 0 y <= saldo.
        // Mientras sea inválido, se vuelve a pedir.
        while (monto <= 0 || monto > saldos.get(i)) {
            System.out.print("El monto debe ser mayor que 0 y no superar $" + saldos.get(i) + ": ");
            monto = leerDouble();
        }

        // Se descuenta el pago del saldo (equivale a saldos[i] -= monto)
        saldos.set(i, saldos.get(i) - monto);
        totalRecaudado += monto; // acumulador: suma el monto al total recaudado
        cantidadPagos++;         // contador: un pago más

        // Se deja constancia en el historial. Ej.: "Pago Ana $30000.0"
        registrarMovimiento("Pago " + nombres.get(i) + " $" + monto);
        System.out.println("Pago registrado. Nuevo saldo: $" + saldos.get(i));
    }

    // ============================================================
    //  RF5: REGISTRAR ASISTENCIA
    //  Solo los socios activos pueden asistir; se pide confirmación.
    // ============================================================
    static void registrarAsistencia() {
        int i = pedirSocio();

        // Socio inactivo: se informa y se regresa al menú
        if (!activos.get(i)) {
            System.out.println("El socio está inactivo y no puede registrar asistencia.");
            return;
        }

        // Se lee la confirmación como char y se repite hasta que sea S, s, N o n
        char respuesta;
        do {
            System.out.print("¿Confirmar asistencia? (S/N): ");
            String linea = sc.nextLine().trim(); // se lee la línea completa
            // Si el usuario solo pulsó Enter, se usa ' ' (inválido) para repetir la pregunta;
            // si no, se toma el primer carácter escrito
            respuesta = linea.isEmpty() ? ' ' : linea.charAt(0);
        } while (respuesta != 'S' && respuesta != 's' && respuesta != 'N' && respuesta != 'n');

        // Si confirmó, se suma una asistencia y se registra el movimiento
        if (respuesta == 'S' || respuesta == 's') {
            asistencias.set(i, asistencias.get(i) + 1); // equivale a asistencias[i] += 1
            registrarMovimiento("Asistencia " + nombres.get(i));
            System.out.println("Asistencia registrada. Total: " + asistencias.get(i));
        } else {
            System.out.println("Asistencia no registrada.");
        }
    }

    // ============================================================
    //  RF6: VER ÚLTIMOS MOVIMIENTOS
    //  Muestra el historial del más reciente al más antiguo.
    // ============================================================
    static void verHistorial() {
        System.out.println("\n--- Últimos movimientos ---");

        // Lista vacía: aún no hay movimientos
        if (historial.isEmpty()) {
            System.out.println("Sin movimientos registrados");
        } else {
            // La posición 0 es el más reciente, así que basta recorrer en orden
            for (int k = 0; k < historial.size(); k++) {
                System.out.println((k + 1) + ". " + historial.get(k));
            }
        }
    }

    // ============================================================
    //  RF7: ACTIVAR / DESACTIVAR SOCIO
    //  Invierte el estado actual con el operador de negación (!).
    // ============================================================
    static void cambiarEstado() {
        int i = pedirSocio();

        // true pasa a false y false pasa a true
        activos.set(i, !activos.get(i));

        String estado = activos.get(i) ? "Activo" : "Inactivo";
        System.out.println(nombres.get(i) + " ahora está: " + estado);
        registrarMovimiento("Estado " + nombres.get(i) + " -> " + estado);
    }

    // ============================================================
    //  RF8: ESTADÍSTICAS DEL GIMNASIO
    //  Recorre las listas para calcular contadores, acumuladores,
    //  el mayor saldo y el nivel de asistencia.
    // ============================================================
    static void estadisticas() {

        // Variables de apoyo
        int cantActivos = 0, cantInactivos = 0; // contadores
        int sumaEdades = 0;                     // acumulador de edades (int)
        double totalSaldos = 0;                 // acumulador de saldos
        int indiceMayor = 0;                    // posición del socio con mayor saldo

        // Un solo recorrido calcula todo
        for (int i = 0; i < nombres.size(); i++) {
            // Contadores de activos e inactivos
            if (activos.get(i)) {
                cantActivos++;
            } else {
                cantInactivos++;
            }
            sumaEdades += edades.get(i);   // acumula la edad
            totalSaldos += saldos.get(i);  // acumula el saldo pendiente

            // Búsqueda del mayor: si este saldo supera al mayor guardado, se actualiza el índice
            if (saldos.get(i) > saldos.get(indiceMayor)) {
                indiceMayor = i;
            }
        }

        // Promedio: se convierte a double con (double) para no perder los decimales
        double promedioEdad = (double) sumaEdades / nombres.size();

        // Resultados generales
        System.out.println("\n--- Estadísticas del gimnasio ---");
        System.out.println("Socios activos: " + cantActivos);
        System.out.println("Socios inactivos: " + cantInactivos);
        System.out.printf("Edad promedio: %.2f años%n", promedioEdad);
        System.out.println("Total saldos pendientes: $" + totalSaldos);
        System.out.println("Mayor saldo pendiente: " + nombres.get(indiceMayor) + " ($" + saldos.get(indiceMayor) + ")");
        System.out.println("Total recaudado en la sesión: $" + totalRecaudado);
        System.out.println("Cantidad de pagos realizados: " + cantidadPagos);

        // Nivel de asistencia de cada socio, clasificado con cascada if - else if - else
        System.out.println("\nNivel de asistencia:");
        for (int i = 0; i < nombres.size(); i++) {
            String nivel;
            int asist = asistencias.get(i);
            if (asist >= 12) {
                nivel = "Alto";            // 12 o más
            } else if (asist >= 6) {
                nivel = "Medio";           // de 6 a 11
            } else if (asist >= 1) {
                nivel = "Bajo";            // de 1 a 5
            } else {
                nivel = "Sin asistencia";  // 0
            }
            System.out.println(nombres.get(i) + ": " + nivel + " (" + asist + ")");
        }
    }
}