//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.ArrayList;
public class Main {

    public static void main(String[] args) {

        //MENU PRINCIPAL
        Scanner sc = new Scanner(System.in);
        ArrayList<String> produtos = new ArrayList<>();

        while (true) {
            System.out.println("== MENU PRINCIPAL ==\n");
            System.out.println("1- CADASTROS");
            System.out.println("2- ALTERAR");
            System.out.println("3- RELATÓRIOS");
            System.out.println("4- EXCLUIR");
            System.out.println("0- SAIR\n");

            System.out.print("ESCOLHA E DIGITE UMA DAS OPÇÕES ACIMA:\n");

            //MENU DE CADASTRO
            int numero = sc.nextInt();
            if (numero == 1) {
                System.out.println("1. CADASTRAR PRODUTO");
                System.out.println("2. CADASTRAR CATEGORIA\n");
                System.out.println("O QUE GOSTARIA DE CADASTRAR?");

                int cadastro = sc.nextInt();
                sc.nextLine();
                if (cadastro == 1) {
                    System.out.print("NOME:");
                    String nome = sc.nextLine();

                    System.out.print("PREÇO:");
                    double preco = sc.nextDouble();

                    System.out.print("QUANTIDADE:");
                    double quantidade = sc.nextDouble();

                    System.out.print("CATEGORIA:");
                    sc.nextLine();
                    String categoria = sc.nextLine();

                    produtos.add(nome + " | R$" + preco + " | Qtde: " + quantidade + " | " + categoria);


                    System.out.println("PRODUTO CADASTRADO COM SUCESSO!");
                } else if (cadastro == 2) {
                    System.out.print("NOME:");
                    String nome = sc.nextLine();

                    System.out.println("CATEGORIA CADASTRADA COM SUCESSO!");
                }

                //MENU DE ALTERAÇÃO
            } else if (numero == 2) {
                System.out.println("1. ALTERAR PRODUTO");
                System.out.println("2. ALTERAR CATEGORIA\n");
                System.out.println("O QUE GOSTARIA DE ALTERAR?");

                int alterar = sc.nextInt();

                if (alterar == 1) {
                    System.out.print("NÚMERO DO PRODUTO:");
                    int numeroProduto = sc.nextInt();
                    System.out.print("NOVO PREÇO:");
                    double novoPreco = sc.nextDouble();
                    System.out.println("PRODUTO ATUALIZADO COM SUCESSO!");
                } else if (alterar == 2) {
                    System.out.print("NÚMERO DA CATEGORIA:");
                    int numeroCategoria = sc.nextInt();
                    System.out.print("NOVO NOME:");
                    sc.nextLine();
                    String novoNome = sc.nextLine();
                    System.out.println("CATEGORIA ATUALIZADA COM SUCESSO!");
                }
                //MENU DE RELATÓRIOS
            } else if (numero == 3) {
                System.out.println("1. RELATÓRIO DE PRODUTOS");
                System.out.println("2. RELATÓRIO DE CATEGORIAS\n");
                System.out.println("O QUE GOSTARIA DE EXIBIR O RELATÓRIO?");

                int relatorio = sc.nextInt();

                if (relatorio == 1) {
                    System.out.println("=== LISTA DE PRODUTOS ===");
                    for (int i = 0; i < produtos.size(); i++) {
                        System.out.println((i + 1) + ". " + produtos.get(i));
                    }
                }

                //MENU DE EXCLUSÃO
            } else if (numero == 4) {
                System.out.println("1. EXCLUIR PRODUTO");
                System.out.println("2. EXCLUIR CATEGORIA\n");
                System.out.println("O QUE GOSTARIA DE EXCLUIR?");

                //SUBMENU DE SAÍDA
            } else if (numero == 0) {
                System.out.println("RETORNANDO PARA A ÁREA DE TRABALHO...");
                break;
            }


        }
    }
}