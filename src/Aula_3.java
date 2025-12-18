import java.util.Scanner;

public class Aula_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int exercicio;

        do {
            System.out.println("\n==========================================");
            System.out.println("   MENU ESTRUTURAS DE CONTROLE - AULA 03  ");
            System.out.println("==========================================");
            System.out.println("1. IF Simples (Maioridade/Voto)");
            System.out.println("2. IF/ELSE (Par/Ímpar e Sinais)");
            System.out.println("3. IF/ELSE IF (Conceitos de Notas)");
            System.out.println("4. Operadores Lógicos (Dirigir/Sair)");
            System.out.println("5. Operador Ternário (Categoria/Desconto)");
            System.out.println("6. SWITCH Simples (Dias da Semana)");
            System.out.println("7. SWITCH Fall-Through (Estações)");
            System.out.println("8. SWITCH Strings (Cores)");
            System.out.println("9. Menu Interativo (Processar Opção)");
            System.out.println("10. Classificação de Idade Completa");
            System.out.println("11. DESAFIO FINAL: Calculadora Completa");
            System.out.println("0. Sair");
            System.out.print("Escolha o exercício para testar: ");

            exercicio = scanner.nextInt();
            System.out.println("------------------------------------------");

            switch (exercicio) {
                case 1: // EXERCÍCIO 1: IF SIMPLES
                    System.out.print("Digite a idade: ");
                    int idade1 = scanner.nextInt();
                    if (idade1 >= 18) System.out.println("- Maior de idade\n- Pode tirar carteira\n- Pode beber");
                    if (idade1 >= 16) System.out.println("- Pode votar");
                    if (idade1 >= 60) System.out.println("- É idoso");
                    if (idade1 >= 65) System.out.println("- Pode se aposentar");
                    break;

                case 2: // EXERCÍCIO 2: IF/ELSE
                    System.out.print("Digite um número: ");
                    int num2 = scanner.nextInt();
                    System.out.println(num2 % 2 == 0 ? "Número é par" : "Número é ímpar");
                    if (num2 > 0) System.out.println("Positivo");
                    else if (num2 < 0) System.out.println("Negativo");
                    else System.out.println("Zero");
                    if (num2 > 100) System.out.println("Maior que 100");
                    if (num2 % 5 == 0) System.out.println("Múltiplo de 5");
                    break;

                case 3: // EXERCÍCIO 3: IF/ELSE IF
                    System.out.print("Digite a nota (0-100): ");
                    int nota3 = scanner.nextInt();
                    if (nota3 >= 90) System.out.println("A - Excelente");
                    else if (nota3 >= 80) System.out.println("B - Bom");
                    else if (nota3 >= 70) System.out.println("C - Satisfatório");
                    else if (nota3 >= 60) System.out.println("D - Insuficiente");
                    else System.out.println("F - Reprovado");

                    System.out.println(nota3 >= 60 ? "APROVADO" : "RECUPERAÇÃO");
                    if (nota3 >= 60 && nota3 <= 70) System.out.println("Atenção: Você está em risco!");
                    break;

                case 4: // EXERCÍCIO 4: OPERADORES LÓGICOS
                    System.out.print("Idade: ");
                    int id4 = scanner.nextInt();
                    System.out.print("Tem carteira? (true/false): ");
                    boolean cnh4 = scanner.nextBoolean();

                    if (id4 >= 18 && cnh4) System.out.println("Pode dirigir");
                    else System.out.println("Não pode dirigir");

                    if (id4 >= 21 && cnh4) System.out.println("Pode alugar carro");
                    break;

                case 5: // EXERCÍCIO 5: TERNÁRIO
                    System.out.print("Idade: ");
                    int id5 = scanner.nextInt();
                    String cat = (id5 < 30) ? "Jovem" : "Adulto";
                    System.out.println("Categoria: " + cat);

                    System.out.print("Preço: ");
                    double preco5 = scanner.nextDouble();
                    double desc5 = (preco5 > 50) ? preco5 * 0.1 : 0;
                    System.out.println("Desconto: R$ " + desc5);
                    break;

                case 6: // EXERCÍCIO 6: SWITCH SIMPLES
                    System.out.print("Dia (1-7): ");
                    int dia6 = scanner.nextInt();
                    switch (dia6) {
                        case 1, 7 -> System.out.println("Fim de semana");
                        case 2, 3, 4, 5, 6 -> System.out.println("Dia útil");
                        default -> System.out.println("Inválido");
                    }
                    break;

                case 7: // EXERCÍCIO 7: FALL-THROUGH
                    System.out.print("Mês (1-12): ");
                    int mes7 = scanner.nextInt();
                    switch (mes7) {
                        case 12, 1, 2 -> System.out.println("Verão / Férias!");
                        case 3, 4, 5 -> System.out.println("Outono");
                        case 6, 7, 8 -> System.out.println("Inverno / Férias de Julho!");
                        case 9, 10, 11 -> System.out.println("Primavera");
                        default -> System.out.println("Mês inválido");
                    }
                    break;

                case 8: // EXERCÍCIO 8: SWITCH STRINGS
                    scanner.nextLine(); // limpar buffer
                    System.out.print("Cor (vermelho/azul/verde): ");
                    String cor8 = scanner.nextLine().toLowerCase();
                    switch (cor8) {
                        case "vermelho" -> System.out.println("Quente - Energia");
                        case "azul" -> System.out.println("Fria - Calma");
                        case "verde" -> System.out.println("Neutra - Natureza");
                        default -> System.out.println("Cor não cadastrada");
                    }
                    break;

                case 9: // EXERCÍCIO 9: MENU
                    System.out.println("1. Adicionar | 2. Remover | 3. Listar");
                    int op9 = scanner.nextInt();
                    if (op9 == 1) System.out.println("Adicionando...");
                    else if (op9 == 2) System.out.println("Removendo...");
                    else if (op9 == 3) System.out.println("Listando...");
                    else System.out.println("Opção Inválida");
                    break;

                case 10: // EXERCÍCIO 10: FAIXA ETÁRIA
                    System.out.print("Idade: ");
                    int id10 = scanner.nextInt();
                    if (id10 < 0) System.out.println("Inválida");
                    else if (id10 < 13) System.out.println("Criança");
                    else if (id10 < 18) System.out.println("Adolescente");
                    else if (id10 < 60) System.out.println("Adulto");
                    else {
                        System.out.println("Idoso");
                        System.out.println("Anos para 100: " + (100 - id10));
                    }
                    break;

                case 11: // DESAFIO FINAL: CALCULADORA
                    System.out.print("Num 1: ");
                    double n1 = scanner.nextDouble();
                    System.out.print("Num 2: ");
                    double n2 = scanner.nextDouble();
                    System.out.println("1.Soma 2.Sub 3.Mult 4.Div 5.Potência");
                    int oper = scanner.nextInt();

                    switch (oper) {
                        case 1 -> System.out.println("Resultado: " + (n1 + n2));
                        case 2 -> System.out.println("Resultado: " + (n1 - n2));
                        case 3 -> System.out.println("Resultado: " + (n1 * n2));
                        case 4 -> System.out.println(n2 != 0 ? "Resultado: " + (n1 / n2) : "Erro: Div zero");
                        case 5 -> System.out.println("Resultado: " + Math.pow(n1, n2));
                        default -> System.out.println("Operação Inválida");
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Exercício não encontrado.");
            }
        } while (exercicio != 0);

        scanner.close();
    }
}