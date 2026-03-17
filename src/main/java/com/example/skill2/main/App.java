package com.example.skill2.main;

import com.example.skill2.dao.ProductDAO;
import com.example.skill2.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        dao.saveProduct(new Product("Laptop", "Gaming Laptop", 80000, 10));
        dao.saveProduct(new Product("Phone", "Android Smartphone", 30000, 20));
        dao.saveProduct(new Product("Keyboard", "Mechanical Keyboard", 2500, 50));

        // READ
        Product p = dao.getProduct(1L);
        System.out.println("Fetched: " + p);

        // UPDATE
        dao.updateProduct(2L, 28000, 25);
        System.out.println("Updated product id 2");

        // DELETE
        dao.deleteProduct(3L);
        System.out.println("Deleted product id 3");
    }
}
