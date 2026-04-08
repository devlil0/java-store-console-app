package application;

import entities.Product;
import service.ProductService;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        ProductService service = new ProductService();

        System.out.println("++++ STORE SYSTEM ++++");
        System.out.print("QUANTOS PRODUTOS DESEJA ADICIONAR? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            sc.nextLine();

            System.out.println("\nPRODUTO #" + (i + 1));

            System.out.print("Nome: ");
            String name = sc.nextLine();

            System.out.print("ID: ");
            int id = sc.nextInt();

            if (service.findById(id) != null) {
                System.out.println("ID já existe! Tente novamente.");
                i--;
                continue;
            }

            System.out.print("Preço: ");
            double price = sc.nextDouble();

            service.addProduct(new Product(id, name, price));
        }

        System.out.println("\nLISTA DE PRODUTOS:");
        service.listProducts();

        sc.nextLine();
        System.out.print("\nDeseja buscar produto por ID? (s/n): ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            System.out.print("ID: ");
            int id = sc.nextInt();

            Product p = service.findById(id);
            if (p != null) {
                System.out.println(p);
            } else {
                System.out.println("Produto não encontrado.");
            }
        }

        sc.nextLine();
        System.out.print("\nDeseja remover produto por ID? (s/n): ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            System.out.print("ID: ");
            int id = sc.nextInt();

            if (service.removeProduct(id)) {
                System.out.println("Produto removido.");
            } else {
                System.out.println("Produto não encontrado.");
            }
        }

        System.out.println("\nLISTA ATUALIZADA:");
        service.listProducts();

        System.out.print("\nFiltrar produtos acima de qual preço? ");
        double minPrice = sc.nextDouble();

        service.filterByPrice(minPrice);

        sc.close();
    }
}
