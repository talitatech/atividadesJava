package collections;

// =====================================================
// OBJETIVO: Criar um ArrayList de cores, adicionar 5 cores
//           e exibir na ordem original e ordenada
// =====================================================

// LINHA 1: Imports necessários
// ArrayList - para criar a lista dinâmica
// Collections - para ordenar a lista (sort)
// Scanner - para ler o teclado
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

// LINHA 2: Declaração da classe
public class ExercicioArrayList {
    
    public static void main(String[] args) {
        
        // LINHA 3: Criar o Scanner para ler do teclado
        Scanner scanner = new Scanner(System.in);
        
        // ==============================================
        // LINHA 4: Criar o ArrayList de Strings
        // ==============================================
        // ArrayList<String> = lista que guarda apenas textos (String)
        // new ArrayList<>() = cria uma lista VAZIA
        // As cores serão adicionadas depois com .add()
        ArrayList<String> cores = new ArrayList<>();
        
        // ==============================================
        // LINHA 5: Ler 5 cores do usuário
        // ==============================================
        System.out.println("Digite 5 cores:");
        
        // Laço for: i = 0,1,2,3,4 (5 vezes)
        // i < 5 significa: enquanto i for menor que 5
        for (int i = 0; i < 5; i++) {
            System.out.print("Cor " + (i + 1) + ": ");
            
            // LINHA 6: nextLine() lê uma linha inteira (texto)
            String cor = scanner.nextLine();
            
            // LINHA 7: .add() adiciona um elemento ao ArrayList
            cores.add(cor);
        }
        
        // ==============================================
        // LINHA 8: Exibir as cores NA ORIGINAL
        // ==============================================
        System.out.println("\nListar todas as cores:");
        
        // Laço for-each: para cada 'cor' dentro de 'cores'
        for (String cor : cores) {
            System.out.println(cor);
        }
        
        // ==============================================
        // LINHA 9: Ordenar as cores (A-Z)
        // ==============================================
        // Collections.sort() é um método que ordena a lista
        // Em ordem CRESCENTE (alfabética para Strings)
        Collections.sort(cores);
        
        // ==============================================
        // LINHA 10: Exibir as cores ORDENADAS
        // ==============================================
        System.out.println("\nOrdenar as cores:");
        
        for (String cor : cores) {
            System.out.println(cor);
        }
        
        // LINHA 11: Fechar o scanner
        scanner.close();
    }
}