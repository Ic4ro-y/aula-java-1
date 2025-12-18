import java.util.Scanner;

public class Aula_1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU DE EXERCÍCIOS - AULA 01 ---");
            System.out.println("Atividade - 1");
            System.out.println("Atividade - 2");
            System.out.println("Atividade - 3");
            System.out.println("Atividade - 4");
            System.out.println("Atividade - 5");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado

            switch (opcao) {
                case 1:
                    // EXERCÍCIO 1: HELLO WORLD
                    System.out.println("\nBem-vindo ao Java!");
                    break;

                case 2:
                    // EXERCÍCIO 2: APRESENTAÇÃO PESSOAL
                    String nomeApres = "Igor";
                    int idade = 16;
                    String cidade = "Pomerode";
                    System.out.println("\n=== APRESENTAÇÃO ===");
                    System.out.println("Nome: " + nomeApres);
                    System.out.println("Idade: " + idade + " anos");
                    System.out.println("Cidade: " + cidade);
                    break;

                case 3:
                    // EXERCÍCIO 3: ENTRADA DE DADOS
                    System.out.print("\nDigite seu nome: ");
                    String nomeCumprimento = scanner.nextLine();
                    System.out.println("Olá, " + nomeCumprimento + "! Bem-vindo ao Java!");
                    break;

                case 4:
                    // EXERCÍCIO 4: OPERAÇÕES MATEMÁTICAS
                    System.out.print("\nDigite o primeiro número: ");
                    int n1 = scanner.nextInt();
                    System.out.print("Digite o segundo número: ");
                    int n2 = scanner.nextInt();
                    System.out.println("\n=== RESULTADOS ===");
                    System.out.println("Soma: " + (n1 + n2));
                    System.out.println("Subtração: " + (n1 - n2));
                    System.out.println("Multiplicação: " + (n1 * n2));
                    System.out.println("Divisão: " + (n1 / n2));
                    System.out.println("Resto: " + (n1 % n2));
                    break;

                case 5:
                    // EXERCÍCIO 5: CONVERSOR DE TEMPERATURA
                    System.out.print("\nDigite a temperatura em Celsius: ");
                    double celsius = scanner.nextDouble();
                    double fahrenheit = (celsius * 9 / 5) + 32;
                    System.out.printf("%.1f°C = %.1f°F\n", celsius, fahrenheit);
                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}