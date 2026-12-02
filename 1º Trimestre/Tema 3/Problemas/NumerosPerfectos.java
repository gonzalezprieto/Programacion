package Problemas;
/**
 * Solicito un número que sera el limite superior de una lista de números perfectos qyue se 
 * imprimira a partir del 2. Seguidaa de la cantidad
 * de la cantidad de números perfectos imprimidos.
 * fecha 20261128
 * @author Alejandro González Prieto
 */
import java.util.Scanner;
public class NumerosPerfectos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroSolicitado, contadorNumeroPerfecto = 0;

        System.out.print("Introduce un número entero positivo: ");
        numeroSolicitado = sc.nextInt();

        for(int i = 2; i <= numeroSolicitado; i++) {
            int divisorPropio = 0;
            for(int j = 1; j < i; j++) {
                if(i%j == 0)
                    divisorPropio += j;
                
            }
            if(i == divisorPropio) {
                contadorNumeroPerfecto++;
                    System.out.println(i);
                    }
        }
    System.out.println("Se han encontrado " + contadorNumeroPerfecto + " número perfectos");
    }
}