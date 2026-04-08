package service;

import entities.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductService {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public Product findById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean removeProduct(int id) {
        Product p = findById(id);
        if (p != null) {
            products.remove(p);
            return true;
        }
        return false;
    }

    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("Nenhum produto.");
        } else {
            products.forEach(System.out::println);
        }
    }

    public void filterByPrice(double minPrice) {
        List<Product> filtered = products.stream()
                .filter(p -> p.getPrice() >= minPrice)
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
        } else {
            filtered.forEach(System.out::println);
        }
    }
}
