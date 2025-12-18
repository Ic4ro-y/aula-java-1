import java.util.Scanner;
import java.util.Random;

public class Aula_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==========================================");
            System.out.println("   MENU ESTRUTURAS DE REPETIÇÃO - AULA 04 ");
            System.out.println("==========================================");
            System.out.println("1. FOR Simples (Contar 1 a 10 + Desafio 2 em 2)");
            System.out.println("2. FOR Decremento (10 a 1 + Desafio 100 a 0)");
            System.out.println("3. Tabuada Completa (Desafio 1 a 10)");
            System.out.println("4. Soma de Números (1 a 100 + Desafio Pares)");
            System.out.println("5. WHILE (Contar até 5 + Desafio Acumulador)");
            System.out.println("6. DO-WHILE (Menu + Desafio Sair)");
            System.out.println("7. BREAK (Parar no 5 + Desafio Busca Array)");
            System.out.println("8. CONTINUE (Pular Pares + Desafio Múltiplos 3)");
            System.out.println("9. FOR-EACH (Arrays + Desafio Soma)");
            System.out.println("10. Loops Aninhados (Padrão + Desafio Triângulo)");
            System.out.println("11. DESAFIO FINAL: Jogo de Adivinhação PRO");
            System.out.println("0. Sair");
            System.out.print("Escolha o exercício: ");

            opcao = scanner.nextInt();
            System.out.println("------------------------------------------");

            switch (opcao) {
                case 1: // EXERCÍCIO 1: FOR
                    System.out.println("Contagem simples:");
                    for (int i = 1; i <= 10; i++) System.out.print(i + " ");
                    System.out.println("\nDesafio (2 em 2 até 20):");
                    for (int i = 2; i <= 20; i += 2) System.out.print(i + " ");
                    System.out.println();
                    break;

                case 2: // EXERCÍCIO 2: DECREMENTO
                    System.out.println("Contagem regressiva:");
                    for (int i = 10; i >= 1; i--) System.out.print(i + " ");
                    System.out.println("\nDesafio (100 a 0 de 10 em 10):");
                    for (int i = 100; i >= 0; i -= 10) System.out.print(i + " ");
                    System.out.println();
                    break;

                case 3: // EXERCÍCIO 3: TABUADA
                    System.out.print("Digite um número para a tabuada (ou 0 para todas): ");
                    int numTab = scanner.nextInt();
                    if (numTab > 0) {
                        for (int i = 1; i <= 10; i++) System.out.println(numTab + " x " + i + " = " + (numTab * i));
                    } else {
                        for (int i = 1; i <= 10; i++) {
                            System.out.print("Tabuada do " + i + ": ");
                            for (int j = 1; j <= 10; j++) System.out.print((i * j) + " ");
                            System.out.println();
                        }
                    }
                    break;

                case 4: // EXERCÍCIO 4: SOMA
                    int somaTotal = 0, somaPares = 0;
                    for (int i = 1; i <= 100; i++) {
                        somaTotal += i;
                        if (i % 2 == 0) somaPares += i;
                    }
                    System.out.println("Soma total (1-100): " + somaTotal);
                    System.out.println("Soma apenas pares (1-100): " + somaPares);
                    break;

                case 5: // EXERCÍCIO 5: WHILE
                    int w = 1;
                    while (w <= 5) {
                        System.out.println("i = " + w);
                        w++;
                    }
                    // Desafio extra
                    int somaW = 0, contW = 0;
                    while (somaW <= 100) {
                        contW++;
                        somaW += contW;
                    }
                    System.out.println("Soma passou de 100 no número: " + contW + " (Total: " + somaW + ")");
                    break;

                case 6: // EXERCÍCIO 6: DO-WHILE
                    scanner.nextLine(); // Limpar buffer
                    String entrada;
                    do {
                        System.out.print("Digite algo (ou 'sair' para encerrar este exercício): ");
                        entrada = scanner.nextLine();
                    } while (!entrada.equalsIgnoreCase("sair"));
                    break;

                case 7: // EXERCÍCIO 7: BREAK
                    int[] busca = {12, 45, 78, 5, 90, 100};
                    System.out.print("Buscando número 5 no array... ");
                    for (int n : busca) {
                        if (n == 5) {
                            System.out.println("Encontrado! Parando loop.");
                            break;
                        }
                        System.out.print(n + " ");
                    }
                    break;

                case 8: // EXERCÍCIO 8: CONTINUE
                    System.out.println("Pulando múltiplos de 3:");
                    for (int i = 1; i <= 15; i++) {
                        if (i % 3 == 0) continue;
                        System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 9: // EXERCÍCIO 9: FOR-EACH
                    double[] precos = {10.5, 20.0, 35.5, 4.0};
                    double total = 0;
                    System.out.print("Preços: ");
                    for (double p : precos) {
                        System.out.print("R$" + p + " ");
                        total += p;
                    }
                    System.out.println("\nTotal da soma: R$" + total);
                    break;

                case 10: // EXERCÍCIO 10: ANINHADOS
                    System.out.println("Padrão Triângulo (Desafio):");
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;

                case 11: // DESAFIO FINAL: JOGO ADIVINHAÇÃO
                    Random rand = new Random();
                    int secreto = rand.nextInt(100) + 1;
                    int chutes = 0, palpite, limite = 7;
                    System.out.println("Tente adivinhar o número (1-100). Você tem " + limite + " tentativas!");

                    do {
                        System.out.print("Seu palpite: ");
                        palpite = scanner.nextInt();
                        chutes++;
                        if (palpite < secreto) System.out.println("Maior!");
                        else if (palpite > secreto) System.out.println("Menor!");

                        if (chutes == limite && palpite != secreto) {
                            System.out.println("GAME OVER! O número era " + secreto);
                            break;
                        }
                    } while (palpite != secreto);

                    if (palpite == secreto) System.out.println("PARABÉNS! Em " + chutes + " tentativas.");
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
        scanner.close();
    }
}