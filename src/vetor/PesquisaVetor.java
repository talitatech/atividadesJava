package vetor;

// =====================================================
// OBJETIVO: Pesquisar um número digitado pelo usuário
//           dentro de um vetor de 10 posições
// =====================================================

// LINHA 1: Importa a classe Scanner
// O Scanner é um "leitor" que permite o programa ler o que o usuário digita
// Está no pacote java.util, por isso precisamos importar
import java.util.Scanner;

// LINHA 2: Declaração da classe
// O nome da classe DEVE ser IGUAL ao nome do arquivo (PesquisaVetor)
// public significa que pode ser acessada de qualquer lugar
public class PesquisaVetor {
    
    // LINHA 3: Método main
    // É OBRIGATÓRIO ter esse método exatamente assim
    // É por onde o programa COMEÇA a executar
    // String[] args é para receber argumentos (não vamos usar agora)
    public static void main(String[] args) {
        
        // LINHA 4: Criar o Scanner
        // new Scanner(System.in) cria um novo scanner que lê do teclado
        // System.in = entrada padrão (teclado)
        Scanner scanner = new Scanner(System.in);
        
        // ==============================================
        // LINHA 5: Criar o vetor com 10 números
        // ==============================================
        // int[] significa "vetor de inteiros" (int)
        // {2, 5, 1, ...} são os valores já preenchidos
        // ÍNDICES:    0   1   2   3   4   5   6   7   8   9
        // VALORES:    2   5   1   3   4   9   7   8  10   6
        int[] vetor = {2, 5, 1, 3, 4, 9, 7, 8, 10, 6};
        
        // ==============================================
        // LINHA 6: Mostrar o vetor na tela (visual)
        // ==============================================
        // System.out.println = imprime e pula linha
        // System.out.print = imprime sem pular linha
        // \t = caractere de TAB (espaço grande para alinhar)
        
        // Mostra os índices (posições) alinhados
        System.out.println("Índices:  0   1   2   3   4   5   6   7   8   9");
        
        // Mostra os valores do vetor
        System.out.print("Vetor:    ");
        
        // LINHA 7: Laço for-each (para CADA elemento)
        // for (int num : vetor) significa:
        // "para cada número 'num' dentro do vetor, faça..."
        for (int num : vetor) {
            System.out.print(num + "   ");  // imprime o número e 3 espaços
        }
        
        // Pula uma linha para deixar a saída mais bonita
        System.out.println("\n");
        
        // ==============================================
        // LINHA 8: Perguntar qual número o usuário quer buscar
        // ==============================================
        System.out.print("Digite o número que você deseja encontrar: ");
        
        // LINHA 9: nextInt() lê um número inteiro digitado
        // Esse número é guardado na variável 'numeroBusca'
        int numeroBusca = scanner.nextInt();
        
        // ==============================================
        // LINHA 10: Variável para guardar a posição
        // ==============================================
        // Começamos com -1 porque índices de vetor são 0,1,2...
        // -1 é um valor INVÁLIDO que significa "não encontrado ainda"
        int posicao = -1;
        
        // ==============================================
        // LINHA 11: Laço for para procurar o número
        // ==============================================
        // i começa em 0
        // i < vetor.length significa: enquanto i for menor que 10
        // i++ significa: aumenta i em 1 a cada volta
        for (int i = 0; i < vetor.length; i++) {
            
            // LINHA 12: Verifica se o valor da posição i é igual ao número procurado
            // == é o operador de comparação (igual a)
            if (vetor[i] == numeroBusca) {
                posicao = i;     // Guarda a posição onde encontrou
                break;           // BREAK = sai do laço imediatamente
                // Não precisa continuar procurando, já achou
            }
        }
        
        // ==============================================
        // LINHA 13: Mostrar o resultado
        // ==============================================
        // != significa "diferente de"
        // Se posicao é diferente de -1, significa que ENCONTROU
        if (posicao != -1) {
            // Encontrou! Mostra a posição
            System.out.println("O número " + numeroBusca + " está localizado na posição: " + posicao);
        } else {
            // Não encontrou (posicao continua -1)
            System.out.println("O número " + numeroBusca + " não foi encontrado!");
        }
        
        // ==============================================
        // LINHA 14: Fechar o scanner
        // ==============================================
        // Boa prática: liberar os recursos que usamos
        scanner.close();
    }
}