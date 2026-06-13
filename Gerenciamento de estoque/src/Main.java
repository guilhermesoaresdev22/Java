//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("== MENU PRINCIPAL ==\n");
        System.out.println("1- CADASTROS");
        System.out.println("2- ALTERAR");
        System.out.println("3- RELATÓRIOS");
        System.out.println("4- EXCLUIR");
        System.out.println("0- SAIR\n");

        System.out.print("ESCOLHA E DIGITE UMA DAS OPÇÕES ACIMA:\n");

        int numero = sc.nextInt();
        if (numero ==1) {
            System.out.println("1. CADASTRAR PRODUTO");
            System.out.println("2. CADASTRAR CATEGORIA\n");
            System.out.println("O QUE GOSTARIA DE CADASTRAR?");

            int cadastro = sc.nextInt();
            sc.nextLine();
            if (cadastro ==1)   {
                System.out.print("NOME:");
                String nome = sc.nextLine();

                System.out.print("PREÇO:");
                double preco = sc.nextDouble();

                System.out.print("")

            }


        } else if (numero ==2)  {
            System.out.println("- ALTERAR PRODUTO");
            System.out.println("- ALTERAR CATEGORIA\n");
            System.out.println("O QUE GOSTARIA DE ALTERAR?");
        } else if (numero ==3)  {
            System.out.println("- RELATÓRIO DE PRODUTOS");
            System.out.println("- RELATÓRIO DE CATEGORIAS\n");
            System.out.println("O QUE GOSTARIA DE EXIBIR O RELATÓRIO?");
        } else if (numero ==4)  {
            System.out.println("- EXCLUIR PRODUTO");
            System.out.println("- EXCLUIR CATEGORIA\n");
            System.out.println("O QUE GOSTARIA DE EXCLUIR?");
        } else if (numero == 0) {
            System.out.println("RETORNANDO PARA A ÁREA DE TRABALHO...");
            }
        }



    }