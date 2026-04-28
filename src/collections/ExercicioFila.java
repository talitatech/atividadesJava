package collections;

// Importa a classe Scanner para ler a entrada do usuário
import java.util.Scanner;

// Importa a interface Queue (Fila) e a classe LinkedList (que implementa Queue)
import java.util.Queue;
import java.util.LinkedList;

public class ExercicioFila {
    public static void main(String[] args) {
        // Cria a fila (Queue) usando LinkedList como implementação
        // Queue é uma estrutura FIFO: primeiro que entra, primeiro que sai
        Queue<String> filaClientes = new LinkedList<>();
        
        // Scanner para ler as opções do menu e os nomes
        Scanner scanner = new Scanner(System.in);
        
        int opcao;
        
        // Loop infinito que só termina quando o usuário digitar 0
        do {
            // Exibe o menu
            System.out.println("\n**************************************");
            System.out.println("1 - Adicionar Cliente na Fila");
            System.out.println("2 - Listar todos os Clientes");
            System.out.println("3 - Retirar Cliente da Fila");
            System.out.println("0 - Sair");
            System.out.println("**************************************");
            System.out.print("Entre com a opção desejada: ");
            
            // Lê a opção digitada
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado (remove a quebra de linha)
            
            switch (opcao) {
                case 1:
                    // Adicionar cliente na fila
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    filaClientes.add(nome); // add() insere no final da fila
                    System.out.println("\nFila: ");
                    // Percorre e exibe todos os elementos da fila
                    for (String cliente : filaClientes) {
                        System.out.println(cliente);
                    }
                    System.out.println("Cliente Adicionado!");
                    break;
                    
                case 2:
                    // Listar todos os clientes na fila
                    System.out.println("\nLista de Clientes na Fila: ");
                    if (filaClientes.isEmpty()) {
                        System.out.println("A fila está vazia!");
                    } else {
                        for (String cliente : filaClientes) {
                            System.out.println(cliente);
                        }
                    }
                    break;
                    
                case 3:
                    // Retirar (chamar) um cliente da fila
                    if (filaClientes.isEmpty()) {
                        System.out.println("\nA Fila está vazia!");
                    } else {
                        String clienteChamado = filaClientes.poll(); // poll() remove e retorna o primeiro elemento
                        System.out.println("\nFila: ");
                        for (String cliente : filaClientes) {
                            System.out.println(cliente);
                        }
                        System.out.println("O Cliente " + clienteChamado + " foi Chamado!");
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