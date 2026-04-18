package atividadeJava;

import java.util.Scanner; // Importa a classe Scanner para ler dados do usuário

public class Exercicio2 {
    public static void main(String[] args) {

        // Cria um objeto Scanner para capturar dados digitados no teclado
        Scanner sc = new Scanner(System.in);

        // Declaração das variáveis
        float n1, n2, n3, n4, media;

        // Solicita e lê cada nota
        System.out.print("Nota 1: ");
        n1 = sc.nextFloat(); // lê número decimal

        System.out.print("Nota 2: ");
        n2 = sc.nextFloat();

        System.out.print("Nota 3: ");
        n3 = sc.nextFloat();

        System.out.print("Nota 4: ");
        n4 = sc.nextFloat();

        // Cálculo da média
        media = (n1 + n2 + n3 + n4) / 4;

        // Exibe o resultado
        System.out.println("Média final: " + media);

        // Fecha o Scanner (boa prática)
        sc.close();
    }
}