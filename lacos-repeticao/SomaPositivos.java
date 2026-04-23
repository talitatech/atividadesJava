// ============================================================
// EXERCÍCIO: Soma de números positivos
// ============================================================
// OBJETIVO:
// - Ler números inteiros até que o número ZERO seja digitado
// - Somar APENAS os números POSITIVOS (ignorar negativos)
// - Mostrar a soma total no final
// ============================================================

import java.util.Scanner;

public class SomaPositivos {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // ===== VARIÁVEIS =====
        int numero;           // Armazena o número digitado
        int somaPositivos = 0;  // Acumula a soma dos números positivos
        
        // ===== LAÇO DO...WHILE =====
        // Executa pelo menos uma vez antes de verificar a condição
        do {
            System.out.print("Digite um número: ");
            numero = sc.nextInt();
            
            // Só soma se o número for positivo (maior que zero)
            if (numero > 0) {
                somaPositivos += numero;  // somaPositivos = somaPositivos + numero
            }
            
            // Continua enquanto número for DIFERENTE de zero
        } while (numero != 0);
        
        // ===== EXIBIÇÃO DO RESULTADO =====
        System.out.println("\nA soma dos números positivos é: " + somaPositivos);
        
        sc.close();
    }
}