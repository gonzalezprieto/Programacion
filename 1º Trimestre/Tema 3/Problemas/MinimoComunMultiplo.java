package Problemas;
/**
 * Programa que calcula el Minimo Comun Multiplo a partir de dos valores solicitados al usuario. El Minico Comun Multiplo se calcula a partir del
 * MCD que a su vez se calcula con el algoritmo de Euclides.
 * fecha 20261127
 * @author Alejandro González Prieto
 */
import java.util.Scanner;
public class MinimoComunMultiplo {
    public static void main (String[] argas) {
        Scanner sc = new Scanner(System.in);
        int valor1, valor2, resultado = 0, aux1 = 0, aux2 = 0, resto = 0;

        System.out.print("Introduce un valor entero positivo:  ");
        valor1 = sc.nextInt();
        System.out.print("Introduce un segundo valor entero positivo:  ");
        valor2 = sc.nextInt();

        aux1 = valor1;
        aux2 = valor2;

        while (aux2 != 0) {
            resto = aux1 % aux2;
            aux1 = aux2;
            aux2 = resto;
        }

        resultado = (valor1 * valor2) / aux1;

        System.out.println("El minimo comun multiplo de " + valor1 + " y " + valor2 + " es " + resultado);
    }
}