package program;
import apps.Produto;
import java.util.Locale;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Produto produto = new Produto();
        System.out.println("Cadastre o produto:");
        System.out.println("Nome:");
        produto.Nome = sc.nextLine();
        System.out.print("Valor do produto cadastrado: ");
        produto.Valor = sc.nextDouble();
        System.out.print("Quantidade em estoque: ");
        produto.Quantidade = sc.nextInt();

        System.out.println();
        System.out.println("Informações do produto: " + produto);
        System.out.println();

        System.out.print("Entre o número de produtos a ser adicionados no estoque: ");
        int quantidade = sc.nextInt();
        produto.adicionarProduto(quantidade);

        System.out.println();
        System.out.println("Informações atualizadas: " + produto);

        System.out.print("Entre quantos produtos retirar do estoque: ");
        quantidade = sc.nextInt();
        produto.removerDoEstoque(quantidade);

        System.out.println();
        System.out.println("Informações atualizadas: " + produto);






        sc.close();
    }
}