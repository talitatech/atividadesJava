package atividadeJava;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {

        // Cria o Scanner para entrada de dados
        Scanner sc = new Scanner(System.in);

        // Declaração das variáveis
        float salarioBruto, adicionalNoturno, horasExtras, descontos, salarioLiquido;

        // Entrada de dados
        System.out.print("Salário Bruto: ");
        salarioBruto = sc.nextFloat();

        System.out.print("Adicional Noturno: ");
        adicionalNoturno = sc.nextFloat();

        System.out.print("Horas Extras: ");
        horasExtras = sc.nextFloat();

        System.out.print("Descontos: ");
        descontos = sc.nextFloat();

        // Cálculo do salário líquido
        // Fórmula: salário + adicional + (horas extras * 5) - descontos
        salarioLiquido = salarioBruto + adicionalNoturno + (horasExtras * 5) - descontos;

        // Exibe o resultado
        System.out.println("Salário Líquido: " + salarioLiquido);

        // Fecha o Scanner
        sc.close();
    }
}