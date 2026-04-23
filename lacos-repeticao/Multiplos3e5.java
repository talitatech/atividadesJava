// ============================================================
// EXERCÍCIO: Múltiplos de 3 e 5 em um intervalo
// ============================================================
// OBJETIVO: 
// - Ler dois números inteiros (início e fim do intervalo)
// - Verificar se o primeiro é menor que o segundo
// - Mostrar todos os números que são múltiplos de 3 E de 5
// ============================================================

// Importando o Scanner - é a ferramenta que permite ler o que o usuário digita
// Scanner vem do pacote java.util, então precisamos importar
import java.util.Scanner;

// Declaração da classe
// O nome da classe deve ser IGUAL ao nome do arquivo (Multiplos3e5)
// public significa que esta classe pode ser acessada de qualquer lugar
public class Multiplos3e5 {
    
    // Método main - é POR ONDE TODO PROGRAMA JAVA COMEÇA
    // O Java procura por "public static void main(String[] args)" para iniciar
    // String[] args são argumentos que podem ser passados pelo terminal
    public static void main(String[] args) {
        
        // ===== CRIAÇÃO DO SCANNER =====
        // Scanner é um objeto que "escaneia" a entrada do teclado
        // System.in representa a entrada padrão (teclado)
        // sc é o nome da variável (pode ser qualquer nome, ex: scanner, leitor)
        Scanner sc = new Scanner(System.in);
        
        // ===== LEITURA DO PRIMEIRO NÚMERO =====
        // System.out.print() exibe uma mensagem na tela SEM pular linha
        // print vs println: println pula linha, print não
        System.out.print("Digite o primeiro número do intervalo: ");
        
        // nextInt() é um método do Scanner que lê um número inteiro digitado
        // O programa PARA aqui e espera o usuário digitar algo e apertar Enter
        // O valor digitado é armazenado na variável num1
        int num1 = sc.nextInt();
        
        // ===== LEITURA DO SEGUNDO NÚMERO =====
        System.out.print("Digite o último número do intervalo: ");
        int num2 = sc.nextInt();
        
        // ===== VALIDAÇÃO DO INTERVALO =====
        // if = SE (estrutura condicional)
        // >= significa "maior ou igual a"
        // Se num1 for maior ou igual a num2, o intervalo é inválido
        if (num1 >= num2) {
            // Se entrou aqui, o intervalo é inválido
            // println() exibe a mensagem e PULA uma linha no final
            System.out.println("Intervalo inválido!");
        } else {
            // else = SENÃO (se a condição do if for falsa)
            // Se entrou aqui, num1 é MENOR que num2, então intervalo é válido
            
            // \n é um caractere especial que representa uma nova linha (enter)
            // Serve para pular uma linha antes da mensagem
            System.out.println("\nNo intervalo entre " + num1 + " e " + num2 + ":");
            
            // ===== LAÇO DE REPETIÇÃO FOR =====
            // for (inicialização; condição; incremento)
            // int i = num1: cria uma variável i que começa com o valor de num1
            // i <= num2: enquanto i for menor ou igual a num2, continua
            // i++: depois de cada execução, aumenta i em 1 (i++ é mesma coisa que i = i + 1)
            for (int i = num1; i <= num2; i++) {
                
                // ===== VERIFICAÇÃO DE MÚLTIPLO =====
                // % é o operador de RESTO da divisão (módulo)
                // i % 3 == 0 significa: o resto da divisão de i por 3 é igual a 0?
                // Se o resto for 0, significa que i é divisível por 3 (múltiplo de 3)
                // && significa "E" (AND) - as duas condições precisam ser verdadeiras
                // !!! importante: está verificando Múltiplos de 3 E de 5 AO MESMO TEMPO !!!
                if (i % 3 == 0 && i % 5 == 0) {
                    // Se entrou aqui, i é múltiplo de 3 E também é múltiplo de 5
                    // Exibe o número na tela
                    System.out.println(i + " é múltiplo de 3 e 5");
                }
                // Se não for múltiplo, o programa simplesmente não faz nada
                // e vai para a próxima iteração do for (próximo número)
            }
        }
        
        // ===== FECHANDO O SCANNER =====
        // Boa prática: fechar o Scanner para liberar os recursos do sistema
        // Se não fechar, pode causar vazamento de memória
        sc.close();
        
        // Fim do método main
    }
    // Fim da classe Multiplos3e5
}