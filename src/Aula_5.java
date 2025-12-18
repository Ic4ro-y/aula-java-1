import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Collections;

public class Aula_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int exercicio;

        do {
            System.out.println("\n==========================================");
            System.out.println("   MENU COLEÇÕES DE DADOS - AULA 05      ");
            System.out.println("==========================================");
            System.out.println("1. Array Simples (Números + Soma)");
            System.out.println("2. Array Strings (Nomes + Filtro 'A')");
            System.out.println("3. Modificando Array (Multiplicação)");
            System.out.println("4. Matriz 2D (3x3 + Diagonal)");
            System.out.println("5. ArrayList Básico (Frutas + Remoção)");
            System.out.println("6. ArrayList Números (Média)");
            System.out.println("7. HashMap Básico (Idades + Mais Velho)");
            System.out.println("8. HashMap Busca (Capitais)");
            System.out.println("9. Lista de Compras (Gestão de Itens)");
            System.out.println("10. Agenda de Contatos (Busca)");
            System.out.println("11. DESAFIO FINAL: Sistema de Notas PRO");
            System.out.println("0. Sair");
            System.out.print("Escolha o exercício: ");

            exercicio = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            System.out.println("------------------------------------------");

            switch (exercicio) {
                case 1: // EXERCÍCIO 1: ARRAY SIMPLES
                    int[] numeros1 = {10, 20, 30, 40, 50};
                    int soma1 = 0;
                    for (int i = 0; i < numeros1.length; i++) {
                        System.out.println("Índice [" + i + "]: " + numeros1[i]);
                        soma1 += numeros1[i];
                    }
                    System.out.println("Soma Total: " + soma1);
                    break;

                case 2: // EXERCÍCIO 2: ARRAY STRINGS
                    String[] nomes2 = {"João", "Maria", "Pedro", "Ana", "Alberto"};
                    int contA = 0;
                    for (String n : nomes2) {
                        System.out.println(n);
                        if (n.toUpperCase().startsWith("A")) contA++;
                    }
                    System.out.println("Nomes que começam com 'A': " + contA);
                    break;

                case 3: // EXERCÍCIO 3: MODIFICANDO ARRAY
                    int[] numeros3 = {10, 20, 30, 40, 50};
                    System.out.print("Array Multiplicado por 2: ");
                    for (int i = 0; i < numeros3.length; i++) {
                        numeros3[i] *= 2;
                        System.out.print(numeros3[i] + " ");
                    }
                    System.out.println();
                    break;

                case 4: // EXERCÍCIO 4: MATRIZ 2D
                    int[][] matriz = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
                    int somaDiag = 0;
                    for (int i = 0; i < matriz.length; i++) {
                        for (int j = 0; j < matriz[i].length; j++) {
                            System.out.print(matriz[i][j] + " ");
                            if (i == j) somaDiag += matriz[i][j];
                        }
                        System.out.println();
                    }
                    System.out.println("Soma Diagonal Principal: " + somaDiag);
                    break;

                case 5: // EXERCÍCIO 5: ARRAYLIST FRUTAS
                    ArrayList<String> frutas = new ArrayList<>();
                    frutas.add("Maçã"); frutas.add("Banana"); frutas.add("Laranja");
                    System.out.println("Antes: " + frutas);
                    if (frutas.size() >= 2) frutas.remove(1); // Remove a segunda (índice 1)
                    System.out.println("Após remover a 2ª: " + frutas);
                    break;

                case 6: // EXERCÍCIO 6: ARRAYLIST MÉDIA
                    ArrayList<Integer> numeros6 = new ArrayList<>();
                    numeros6.add(10); numeros6.add(20); numeros6.add(30);
                    double soma6 = 0;
                    for (int n : numeros6) soma6 += n;
                    System.out.println("Média: " + (soma6 / numeros6.size()));
                    break;

                case 7: // EXERCÍCIO 7: HASHMAP IDADES
                    HashMap<String, Integer> idades = new HashMap<>();
                    idades.put("João", 25); idades.put("Maria", 30); idades.put("Ana", 26);
                    String maisVelho = "";
                    int maiorIdade = 0;
                    for (String nome : idades.keySet()) {
                        System.out.println(nome + ": " + idades.get(nome));
                        if (idades.get(nome) > maiorIdade) {
                            maiorIdade = idades.get(nome);
                            maisVelho = nome;
                        }
                    }
                    System.out.println("Pessoa mais velha: " + maisVelho);
                    break;

                case 8: // EXERCÍCIO 8: BUSCA HASHMAP
                    HashMap<String, String> capitais = new HashMap<>();
                    capitais.put("Brasil", "Brasília"); capitais.put("França", "Paris");
                    System.out.print("Digite um país: ");
                    String pBusca = scanner.nextLine();
                    System.out.println(capitais.getOrDefault(pBusca, "País não encontrado!"));
                    break;

                case 9: // EXERCÍCIO 9: LISTA COMPRAS
                    ArrayList<String> lista = new ArrayList<>();
                    lista.add("Pão"); lista.add("Leite");
                    System.out.println("Sua lista: " + lista);
                    break;

                case 10: // EXERCÍCIO 10: AGENDA
                    HashMap<String, String> contatos = new HashMap<>();
                    contatos.put("Ana", "9999-4444");
                    System.out.print("Nome para buscar: ");
                    String nBusca = scanner.nextLine();
                    System.out.println("Telefone: " + contatos.getOrDefault(nBusca, "Não encontrado"));
                    break;

                case 11: // DESAFIO FINAL: SISTEMA DE NOTAS PRO
                    HashMap<String, ArrayList<Double>> alunos = new HashMap<>();
                    // Cadastro exemplo
                    ArrayList<Double> nJoao = new ArrayList<>(); nJoao.add(7.5); nJoao.add(9.0);
                    alunos.put("João", nJoao);

                    String melhorAluno = "";
                    double melhorMedia = -1;

                    System.out.println("=== RELATÓRIO DE NOTAS ===");
                    for (String aluno : alunos.keySet()) {
                        double soma = 0;
                        ArrayList<Double> notas = alunos.get(aluno);
                        for (double n : notas) soma += n;
                        double media = soma / notas.size();

                        System.out.printf("%s - Média: %.2f\n", aluno, media);

                        if (media > melhorMedia) {
                            melhorMedia = media;
                            melhorAluno = aluno;
                        }
                    }
                    System.out.println("Melhor aluno: " + melhorAluno + " com média " + melhorMedia);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (exercicio != 0);
        scanner.close();
    }
}