package collections;

// Importa a classe Scanner para ler a entrada do usuário
import java.util.Scanner;

// Importa a classe Stack (Pilha) - estrutura LIFO: último que entra, primeiro que sai
import java.util.Stack;

public class ExercicioPilha {
    public static void main(String[] args) {
        // Cria a pilha (Stack) de livros
        Stack<String> pilhaLivros = new Stack<>();
        
        // Scanner para ler as opções do menu e os nomes
        Scanner scanner = new Scanner(System.in);
        
        int opcao;
        
        // Loop infinito que só termina quando o usuário digitar 0
        do {
            // Exibe o menu
            System.out.println("\n**************************************");
            System.out.println("1 - Adicionar Livro na pilha");
            System.out.println("2 - Listar todos os Livros");
            System.out.println("3 - Retirar Livro da pilha");
            System.out.println("0 - Sair");
            System.out.println("**************************************");
            System.out.print("Entre com a opção desejada: ");
            
            // Lê a opção digitada
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado
            
            switch (opcao) {
                case 1:
                    // Adicionar livro na pilha
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    pilhaLivros.push(nome); // push() empilha o livro no topo
                    System.out.println("\nPilha: ");
                    // Percorre e exibe todos os elementos da pilha
                    for (String livro : pilhaLivros) {
                        System.out.println(livro);
                    }
                    System.out.println("Livro adicionado!");
                    break;
                    
                case 2:
                    // Listar todos os livros da pilha
                    System.out.println("\nLista de Livros na Pilha: ");
                    if (pilhaLivros.isEmpty()) {
                        System.out.println("A pilha está vazia!");
                    } else {
                        for (String livro : pilhaLivros) {
                            System.out.println(livro);
                        }
                    }
                    break;
                    
                case 3:
                    // Retirar livro da pilha (desempilhar)
                    if (pilhaLivros.isEmpty()) {
                        System.out.println("\nA Pilha está vazia!");
                    } else {
                        String livroRetirado = pilhaLivros.pop(); // pop() remove e retorna o elemento do topo
                        System.out.println("\nPilha: ");
                        for (String livro : pilhaLivros) {
                            System.out.println(livro);
                        }
                        System.out.println("Um Livro foi retirado da pilha: " + livroRetirado);
                    }
                    break;
                    
                case 0:
                    System.out.println("\nPrograma Finalizado!");
                    break;
                    
                default:
                    System.out.println("\nOpção inválida! Digite 0, 1, 2 ou 3.");
            }
        } while (opcao != 0);
        
        // Fecha o scanner para liberar recursos
        scanner.close();
    }
}