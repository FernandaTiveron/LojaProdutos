import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ItemCompra[] carrinho = new ItemCompra[100];
        int totalItens = 0;

        int opcao;

        System.out.println("================================");
        System.out.println("Bem-vindo à Loja EBAC!");
        System.out.println("================================");

        do {

            System.out.println("\nProdutos disponíveis:");
            System.out.println("1 - Televisão");
            System.out.println("2 - Rádio");
            System.out.println("3 - Videogame");
            System.out.println("4 - Tablet");
            System.out.println("5 - Celular");
            System.out.println("0 - Finalizar Compra");

            System.out.print("Escolha um produto: ");
            opcao = scanner.nextInt();

            if (opcao == 0) {
                break;
            }

            Produto produto = null;

            switch (opcao) {
                case 1:
                    produto = new Televisao();
                    break;
                case 2:
                    produto = new Radio();
                    break;
                case 3:
                    produto = new Videogame();
                    break;
                case 4:
                    produto = new Tablet();
                    break;
                case 5:
                    produto = new Celular();
                    break;
                default:
                    System.out.println("Produto inválido!");
                    continue;
            }

            int quantidade;

            do {
                System.out.print("Quantidade: ");
                quantidade = scanner.nextInt();

                if (quantidade <= 0) {
                    System.out.println("Quantidade inválida.");
                }

            } while (quantidade <= 0);

            carrinho[totalItens] =
                    new ItemCompra(produto, quantidade);

            totalItens++;

            System.out.println("Produto adicionado!");

        } while (true);

        System.out.println("\n========== RESUMO ==========");

        double totalCompra = 0;

        for (int i = 0; i < totalItens; i++) {

            ItemCompra item = carrinho[i];

            System.out.println(
                    item.getProduto().getNome()
                            + " - Quantidade: "
                            + item.getQuantidade()
                            + " - Total: R$ "
                            + item.getTotal()
            );

            totalCompra += item.getTotal();
        }

        System.out.println("----------------------------");
        System.out.println("Valor final: R$ " + totalCompra);

        scanner.close();
    }
}