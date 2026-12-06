/*
un centro de datos nesecita monitorear la temperatura de sus servidores. el sistema de refrigeracion de emergencia solo
debe activarse si la temperatura actual supera los 35.5 grados Celcius o si el sensor se sobrecalienta internamente 
enciando una señal de alerta.  */

import java.util.Scanner;

public class TemperaturaServidores {
            public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double tem;
            boolean sen;
            System.out.print("Ingrese la temperatura actual del servidor: ");
            tem = sc.nextDouble();
            System.out.print("Ingrese el estado del sensor (true para sobrecalentado, false para normal): ");
            sen = sc.nextBoolean();
            if (tem > 35.5 || sen ){
                System.out.println("Activando sistema de refrigeracion de emergencia...");
            } else{
                System.out.println("Temperatura normal, sistema de refrigeracion no activado.");
            }
            sc.close();
        }
    }
