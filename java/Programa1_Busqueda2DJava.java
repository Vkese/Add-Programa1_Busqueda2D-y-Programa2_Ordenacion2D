/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author Vkese
 */
public class Programa1_Busqueda2DJava {
public static void main(String[] args) {
        int[][] matriz = {
                { 3,  8, 15},
                {22, 25,  7},
                {10,  5, 30}
        };

        int objetivo = 25; // cámbialo para probar

        int[] posicion = buscarValor(matriz, objetivo);

        System.out.println("Matriz:");
        imprimirMatriz(matriz);

        if (posicion[0] != -1) {
            System.out.printf("%nValor %d encontrado en [fila=%d, columna=%d].%n",
                    objetivo, posicion[0], posicion[1]);
        } else {
            System.out.printf("%nValor %d no se encontró. Posición: [-1, -1]%n", objetivo);
        }
    }

    // Recorre toda la matriz (búsqueda lineal) y compara cada casilla con 'objetivo'
    public static int[] buscarValor(int[][] matriz, int objetivo) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == objetivo) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int val : fila) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }
}
