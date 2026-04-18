package atividadeJava;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {

        // Scanner para entrada de dados
        Scanner sc = new Scanner(System.in);

        // Declaração das variáveis
        float n1, n2, n3, n4, resultado;

        // Entrada de valores
        System.out.print("Numero 1: ");
        n1 = sc.nextFloat();

        System.out.print("Numero 2: ");
        n2 = sc.nextFloat();

        System.out.print("Numero 3: ");
        n3 = sc.nextFloat();

        System.out.print("Numero 4: ");
        n4 = sc.nextFloat();

        // Cálculo:
        // (n1 * n2) - (n3 * n4)
        resultado = (n1 * n2) - (n3 * n4);

        // Exibe o resultado
        System.out.println("Diferença: " + resultado);

        // Fecha o Scanner
        sc.close();
    }
}