
import dao.ProductDAO;
import model.Product;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product produto = new Product();

        ProductDAO pDAO = new ProductDAO();

        //INSERIR PRODUTO
        System.out.print("Digite o nome do produto que deseja adicionar: ");
        String nome = sc.nextLine();
        System.out.print("Digite o preço do produto: ");
        double preco = sc.nextDouble();
        System.out.print("Digite a quantidade do produto: ");
        int qtd = sc.nextInt();

        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setQuantidade(qtd);

        pDAO.inserirProduto(produto);


        //REMOVER PRODUTO
        System.out.print("Digite o ID do produto que deseja remover: ");
        int id = sc.nextInt();
        pDAO.removerProduto(id);

        //LISTAR PRODUTOS
        System.out.println("Esses sãos os produtos que você tem no banco:");
        for(Product p : pDAO.listarProdutos()){
            System.out.println(p.toString() + "\n");
        }

        //ATUALIZAR PRODUTO
        System.out.print("Digite o ID do produto a ser atualizado: ");
        int idAtualizar = sc.nextInt();
        sc.nextLine();
        System.out.print("Digite o novo nome: ");
        String novoNome = sc.nextLine();
        System.out.print("Digite o novo preço: ");
        double novoPreco = sc.nextDouble();
        System.out.print("Digite o nova quantidade: ");
        int novaQuantidade = sc.nextInt();

        Product produtoAtualizado = new Product(idAtualizar, novoNome, novoPreco, novaQuantidade);

        pDAO.atualizarProduto(produtoAtualizado);

    }
}
