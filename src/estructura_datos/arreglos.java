package estructura_datos;

import java.lang.reflect.Array;
import java.util.Arrays;

public class arreglos {
    public static void main(String[] args) {
        //creando mi arreglo de numeros int[]nombreDelArreglo = new int[cantidad de elementos];
        /*
        int []numeros = new int [5];
        numeros[0] = 10;
        numeros[1] = 8;
        numeros[2] = 15;
        numeros[3] = 0;
        numeros[4] = 20;

        System.out.println(numeros);
        // Arreglo con inicializacion

         */
        int[] notas = {10,18,13,15,20,16,18,14};

        System.out.printf(Arrays.toString(notas));
        String[] ciudades = {"carhuaz,tinco,marcara"};
        System.out.printf(Arrays.toString(ciudades));



    }
}