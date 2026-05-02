import java.util.InputMismatchException;
import java.util.Scanner;

public class ExerciciosVetores {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Exercício 1");
            System.out.println("2 - Exercício 2");
            System.out.println("3 - Exercício 3");
            System.out.println("0 - Sair");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    exercicio1();
                    break;
                case 2:
                    exercicio2();
                    break;
                case 3:
                    exercicio3();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    // ============================
    // VALIDAÇÃO ANTI-ERRO
    // ============================
    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um número inteiro válido!");
                scanner.nextLine(); // limpa entrada inválida
            }
        }
    }

    // ============================
    // EXERCÍCIO 1
    // ============================
    public static void exercicio1() {

        int n = lerInteiro("Digite o tamanho do vetor: ");

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            vetor[i] = lerInteiro("Digite o número da posição " + i + ": ");
        }

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }

        System.out.println("Vetor ordenado:");
        for (int num : vetor) {
            System.out.print(num + " ");
        }

        scanner.nextLine(); // limpar buffer

        System.out.print("\nDigite um nome: ");
        String nome = scanner.nextLine();

        int vogais = 0;

        for (char c : nome.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                vogais++;
            }
        }

        System.out.println("Quantidade de vogais: " + vogais);
    }

    // ============================
    // EXERCÍCIO 2
    // ============================
    public static void exercicio2() {

        int n = lerInteiro("Digite o tamanho do vetor: ");

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            vetor[i] = lerInteiro("Digite o número da posição " + i + ": ");
        }

        for (int i = 0; i < n; i++) {
            if (vetor[i] % 2 == 0) {
                vetor[i] *= 2;
            } else {
                vetor[i] = (int) Math.pow(vetor[i], 2);
            }
        }

        System.out.println("Novo vetor:");
        for (int num : vetor) {
            System.out.print(num + " ");
        }
    }

    // ============================
    // EXERCÍCIO 3
    // ============================
    public static void exercicio3() {

        scanner.nextLine(); // limpar buffer

        System.out.print("Digite um nome: ");
        String nome = scanner.nextLine();

        char[] vetor = nome.toCharArray();

        for (int i = 0; i < vetor.length / 2; i++) {
            char temp = vetor[i];
            vetor[i] = vetor[vetor.length - 1 - i];
            vetor[vetor.length - 1 - i] = temp;
        }

        System.out.print("Nome invertido: ");
        for (char c : vetor) {
            System.out.print(c);
        }
    }
}