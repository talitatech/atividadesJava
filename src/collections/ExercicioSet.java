package collections;

// =====================================================
// OBJETIVO: Criar um Set com 10 números inteiros não repetidos
//           e exibir usando Iterator
// =====================================================

// LINHA 1: Imports necessários
// HashSet - tipo de Set que NÃO permite repetição
// Iterator - permite percorrer a coleção passo a passo
// Scanner - para ler o teclado
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

// LINHA 2: Declaração da classe
public class ExercicioSet {
    
    public static void main(String[] args) {
        
        // LINHA 3: Criar o Scanner
        Scanner scanner = new Scanner(System.in);
        
        // ==============================================
        // LINHA 4: Criar o HashSet de Integer
        // ==============================================
        // HashSet<Integer> = conjunto que guarda números inteiros
        // Característica principal: NÃO permite elementos repetidos
        HashSet<Integer> numeros = new HashSet<>();
        
        // ==============================================
        // LINHA 5: Ler 10 números não repetidos
        // ==============================================
        System.out.println("Digite 10 números inteiros NÃO REPETIDOS:");
        
        // Laço for: vai tentar ler 10 números
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int num = scanner.nextInt();
            
            // LINHA 6: .add() retorna true se adicionou, false se já existia
            // O operador ! significa "NÃO" (negação)
            // Então: se NÃO conseguiu adicionar (porque já existe)
            if (!numeros.add(num)) {
                System.out.println("⚠️ Número repetido! Digite outro número.");
                i--;  // Volta uma posição para pedir novamente
                // Exemplo: se i=3 e digitou repetido, i volta para 2
                // Depois o laço incrementa para 3 de novo
            }
        }
        
        // ==============================================
        // LINHA 7: Criar o Iterator
        // ==============================================
        // Iterator é como um "ponteiro" que anda por cada elemento
        // .iterator() cria o Iterator a partir do Set
        Iterator<Integer> iterator = numeros.iterator();
        
        // ==============================================
        // LINHA 8: Exibir usando Iterator
        // ==============================================
        System.out.println("\nListar dados do Set:");
        
        // hasNext() = verifica se tem PRÓXIMO elemento na coleção
        // Retorna true enquanto ainda tiver elementos
        while (iterator.hasNext()) {
            
            // next() = pega o PRÓXIMO elemento e avança o ponteiro
            System.out.println(iterator.next());
        }
        
        // LINHA 9: Fechar o scanner
        scanner.close();
    }
}