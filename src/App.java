import java.util.Scanner;
import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        /*
         * TESTE 1
         * 
         * String nome;
         * int quantidade;
         * 
         * System.out.println("Digite o nome do seu produto: ");
         * nome = scanner.next();
         * System.out.println("Digite a quantidade de estoque que possui: ");
         * quantidade = scanner.nextInt();
         * 
         * if (quantidade <= 2)
         * {
         * System.out.println("Repor");
         * }
         * else
         * {
         * System.out.println("Estoque Ok");
         * }
         * 
         * scanner.close();
         */

        
        Produto[] produtos = new Produto[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            String nomeP = scanner.next();

            System.out.print("Quantidade do item " + nomeP + ": ");
            int quantP = scanner.nextInt();

            while (quantP < 0) {
                System.out.println("Quantidade inválida! Não pode ser negativa.");
                System.out.print("Quantidade de " + nomeP + ": ");
                quantP = scanner.nextInt();
            }

            produtos[i] = new Produto(nomeP, quantP);
        }

        int totalUnidades = 0;
        int totalReposicao = 0;

        System.out.println();
        System.out.println("===== RELATÓRIO DE ESTOQUE =====");

        for (int i = 0; i < 3; i++) {
            String situacao;

            if (produtos[i].precisaReposicao()) {
                situacao = "Repor";
                totalReposicao++;
            } else {
                situacao = "Estoque OK";
            }

            totalUnidades = totalUnidades + produtos[i].getQuantidade();

            System.out.println(produtos[i].getNome() + " | "
                    + produtos[i].getQuantidade() + " | " + situacao);
        }

        System.out.println();
        System.out.println("Total de unidades em estoque: " + totalUnidades);
        System.out.println("Produtos que precisam de reposição: " + totalReposicao);

        scanner.close();

    }
}
