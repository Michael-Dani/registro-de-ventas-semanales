package ec.edu.espoch.ventas;

import java.util.Scanner;

public class Ventas {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] ventas = new int[7];
        int valT = 0;
        double promVent;
        int valorMaximo = 0;
        int posM = 0;
        int ventSP = 0;

        // PARA INGRESAR LOS DATOS
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("Ingrese venta del dia " + (i+1) + ":");
            ventas[i] = entrada.nextInt();
            valT += ventas[i];
        }

        // PARA MOSTRAR LOS DATOS
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("Venta " + (i+1) + ": " + ventas[i]);
        }

        // CALCULAR MAYOR
        for (int i = 0; i < ventas.length; i++) {
            if (ventas[i] > valorMaximo) {
                valorMaximo = ventas[i];
                posM = i;
            }
        }

        // PROMEDIO
        promVent = (double) valT / ventas.length;

        // DIAS MAYORES AL PROMEDIO
        for (int i = 0; i < ventas.length; i++) {
            if (ventas[i] > promVent) {
                ventSP++;
            }
        }

        // BUSCAR VALOR
        System.out.println("Ingrese valor a buscar:");
        int buscar = entrada.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < ventas.length; i++) {
            if (ventas[i] == buscar) {
                encontrado = true;
            }
        }

        // RESULTADOS DE LAS VENTAS
        System.out.println("Total vendido: " + valT);
        System.out.println("Promedio: " + promVent);
        System.out.println("Mayor venta: " + valorMaximo + " en posicion " + posM);
        System.out.println("Dias mayores al promedio: " + ventSP);

        if (encontrado) {
            System.out.println("El valor SI existe");
        } else {
            System.out.println("El valor NO existe");
        }
    }
}
