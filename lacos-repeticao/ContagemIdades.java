// ============================================================
// EXERCÍCIO: Contagem de idades (menor que 21 / maior que 50)
// ============================================================
// OBJETIVO:
// - Ler várias idades digitadas pelo usuário
// - Parar quando uma idade NEGATIVA for digitada
// - Contar quantas pessoas têm menos de 21 anos
// - Contar quantas pessoas têm mais de 50 anos
// - Mostrar os totais no final
// ============================================================

import java.util.Scanner;

public class ContagemIdades {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // ===== VARIÁVEIS CONTADORAS =====
        // menor21: conta quantas pessoas têm idade MENOR que 21 anos
        // Começa em 0 porque ainda não lemos nenhuma idade
        int menor21 = 0;
        
        // maior50: conta quantas pessoas têm idade MAIOR que 50 anos
        // Começa em 0 também
        int maior50 = 0;
        
        // ===== LEITURA DA PRIMEIRA IDADE =====
        // Precisamos ler a PRIMEIRA idade ANTES do while
        // Porque o while vai verificar se ela é negativa para continuar ou parar
        System.out.print("Digite uma idade: ");
        int idade = sc.nextInt();
        
        // ===== LAÇO DE REPETIÇÃO WHILE =====
        // while = ENQUANTO (executa enquanto a condição for verdadeira)
        // Enquanto idade for maior ou igual a zero (idade >= 0), continua
        // Quando digitar um número NEGATIVO, a condição fica falsa e o loop PARA
        while (idade >= 0) {
            
            // ===== VERIFICAÇÃO IDADE < 21 =====
            // Se a idade for MENOR que 21 anos
            if (idade < 21) {
                // menor21++ é a mesma coisa que menor21 = menor21 + 1
                // Aumenta o contador de "menores de 21" em 1
                menor21++;
            }
            
            // ===== VERIFICAÇÃO IDADE > 50 =====
            // Se a idade for MAIOR que 50 anos
            if (idade > 50) {
                // maior50++ aumenta o contador de "maiores de 50" em 1
                maior50++;
            }
            
            // ===== LEITURA DA PRÓXIMA IDADE =====
            // IMPORTANTE: lemos a próxima idade DENTRO do loop
            // Se não fizer isso, o loop seria infinito (nunca pararia)
            System.out.print("Digite uma idade: ");  // ← ASPAS CORRIGIDAS!
            idade = sc.nextInt();
            // Quando o usuário digitar um número negativo (ex: -1)
            // Na próxima volta do while, a condição idade >= 0 será falsa
            // E o programa sai do loop
        }
        
        // ===== EXIBIÇÃO DOS RESULTADOS =====
        // Depois que saiu do while (idade negativa digitada), mostra os totais
        // \n no início pula uma linha antes de mostrar
        System.out.println("\nTotal de pessoas menores de 21 anos: " + menor21);
        System.out.println("Total de pessoas maiores de 50 anos: " + maior50);
        
        sc.close();
    }
}