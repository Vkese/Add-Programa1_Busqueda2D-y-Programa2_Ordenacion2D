/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vkese
 */
import java.util.Arrays;

public class Programa2_Ordenacion2D {
    // Objetivo: ordenar en ASC una fila específica de la matriz 3x3
    public static void main(String[] args) {
        int[][] matriz = {
                { 9,  2,  7},
                {12,  5,  1},
                { 8, 15,  3}
        };

        int filaAOrdenar = 1; // 0=primera, 1=segunda, 2=tercera

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int[][] copia = copiarMatriz(matriz); // para mostrar antes/después

        ordenarFilaAsc(copia, filaAOrdenar);

        System.out.printf("%nOrdenando la fila %d en ascendente...%n", filaAOrdenar);
        System.out.println("Matriz con la fila ordenada:");
        imprimirMatriz(copia);
    }

    public static void ordenarFilaAsc(int[][] matriz, int fila) {
        if (fila < 0 || fila >= matriz.length) {
            throw new IllegalArgumentException("La fila " + fila + " no existe.");
        }
        Arrays.sort(matriz[fila]); // ordena en el lugar (in-place)
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int val : fila) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    public static int[][] copiarMatriz(int[][] original) {
        int[][] copia = new int[original.length][];
        for (int i = 0; i < original.length; i++) {
            copia[i] = Arrays.copyOf(original[i], original[i].length);
        }
        return copia;
    }
}

