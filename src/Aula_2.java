import java.util.Scanner;

public class Aula_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==========================================");
            System.out.println("   MENU DE EXERCÍCIOS - AULA 02 (JAVA)   ");
            System.out.println("==========================================");
            System.out.println("1. Variáveis (Tipos Primitivos)");
            System.out.println("2. Operadores Aritméticos (Área Retângulo)");
            System.out.println("3. Operadores de Comparação (Maioridade)");
            System.out.println("4. Operadores Lógicos (Entrada Clube)");
            System.out.println("5. Operador Ternário (Aprovação)");
            System.out.println("6. Conversão de Tipos (C -> F)");
            System.out.println("7. Calculadora de IMC Completa");
            System.out.println("8. Operadores de Atribuição (Carrinho)");
            System.out.println("9. Incremento/Decremento (Loop 1-10)");
            System.out.println("10. Precedência de Operadores");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            System.out.println("------------------------------------------");

            switch (opcao) {
                case 1: // EXERCÍCIO 1: VARIÁVEIS
                    int idade = 25;
                    double altura = 1.75;
                    String nome = "João Silva";
                    boolean ativo = true;
                    char inicial = 'J';

                    System.out.println("Idade: " + idade);
                    System.out.println("Altura: " + altura);
                    System.out.println("Nome: " + nome);
                    System.out.println("Ativo: " + ativo);
                    System.out.println("Inicial: " + inicial);
                    break;

                case 2: // EXERCÍCIO 2: ARITMÉTICA
                    System.out.print("Digite a largura: ");
                    double larg = scanner.nextDouble();
                    System.out.print("Digite a altura: ");
                    double alt = scanner.nextDouble();
                    System.out.println("Área do Retângulo: " + (larg * alt));
                    break;

                case 3: // EXERCÍCIO 3: COMPARAÇÃO
                    System.out.print("Digite uma idade para teste: ");
                    int idTeste = scanner.nextInt();
                    System.out.println("É maior de idade? " + (idTeste >= 18));
                    break;

                case 4: // EXERCÍCIO 4: LÓGICOS
                    System.out.print("Idade: ");
                    int idClube = scanner.nextInt();
                    System.out.print("Tem autorização dos pais? (true/false): ");
                    boolean autorizacao = scanner.nextBoolean();
                    boolean podeEntrar = (idClube >= 18) || autorizacao;
                    System.out.println("Pode entrar no clube: " + podeEntrar);
                    break;

                case 5: // EXERCÍCIO 5: TERNÁRIO
                    System.out.print("Digite a nota: ");
                    double nota = scanner.nextDouble();
                    String resultado = (nota >= 7) ? "Aprovado" : "Reprovado";
                    System.out.println("Status: " + resultado);
                    break;

                case 6: // EXERCÍCIO 6: CONVERSÃO
                    System.out.print("Temperatura em Celsius: ");
                    double c = scanner.nextDouble();
                    double f = (c * 9/5) + 32;
                    System.out.printf("Fahrenheit: %.2f°F\n", f);
                    break;

                case 7: // EXERCÍCIO 7: IMC
                    System.out.print("Peso (kg): ");
                    double p = scanner.nextDouble();
                    System.out.print("Altura (m): ");
                    double a = scanner.nextDouble();
                    double imc = p / (a * a);
                    String classe = (imc < 18.5) ? "Abaixo do peso" : (imc < 25) ? "Normal" : (imc < 30) ? "Sobrepeso" : "Obeso";
                    System.out.printf("IMC: %.2f - Classificação: %s\n", imc, classe);
                    break;

                case 8: // EXERCÍCIO 8: ATRIBUIÇÃO
                    double carrinho = 0;
                    carrinho += 50.0; // Produto 1
                    carrinho += 30.0; // Produto 2
                    carrinho *= 0.9;  // 10% de desconto
                    System.out.println("Total do carrinho com desconto: R$ " + carrinho);
                    break;

                case 9: // EXERCÍCIO 9: INCREMENTO
                    System.out.print("Contagem: ");
                    for(int i = 1; i <= 10; i++) {
                        System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 10: // EXERCÍCIO 10: PRECEDÊNCIA
                    int res = (10 + 5) * (2 - 3);
                    System.out.println("Resultado de (10 + 5) * (2 - 3) = " + res);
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