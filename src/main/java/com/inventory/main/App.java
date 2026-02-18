package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Creating products (constructor order: name, price, quantity, description)
        Product p1 = new Product("Laptop", 75000.0, 10, "Gaming Laptop");
        Product p2 = new Product("Mouse", 1200.0, 50, "Wireless Mouse");

        // Save products
        dao.saveProduct(p1);
        dao.saveProduct(p2);

        // Fetch and display all products
        dao.getAllProducts();

        // Example HQL operations (if already added in DAO)
        dao.updateProductPrice(1L, 72000.0);
        dao.deleteProductById(2L);
    }
}
