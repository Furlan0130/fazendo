package app;

import java.util.Scanner;
import model.Aluno;

public class Menu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Aluno aluno = new Aluno("Teste", 20, 7.5f);

        int opcao;

        do {
            imprimirMenu();
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(aluno);
                    break;
                case 2:
                    alterarNome(aluno, scanner);
                    break;
                case 3:
                    alterarIdade(aluno, scanner);
                    break;
                case 4:
                    alterarNota(aluno, scanner);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados do aluno(a)");
        System.out.println("2. Alterar nome");
        System.out.println("3. Alterar idade");
        System.out.println("4. Alterar Nota Final");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner) {
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarNome(Aluno aluno, Scanner scanner) {
        System.out.print("Digite o novo nome: ");
        String novoNome = scanner.nextLine();
        try {
            aluno.setNome(novoNome);
            System.out.println("Nome alterado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void alterarIdade(Aluno aluno, Scanner scanner) {
        System.out.print("Digite a nova idade: ");
        try {
            int novaIdade = Integer.parseInt(scanner.nextLine());
            aluno.setIdade(novaIdade);
            System.out.println("Idade alterada com sucesso!");
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void alterarNota(Aluno aluno, Scanner scanner) {
        System.out.print("Digite a nova nota: ");
        try {
            float novaNota = Float.parseFloat(scanner.nextLine());
            aluno.setNotaFinal(novaNota);
            System.out.println("Nota alterada com sucesso!");
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número válido para a nota!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}