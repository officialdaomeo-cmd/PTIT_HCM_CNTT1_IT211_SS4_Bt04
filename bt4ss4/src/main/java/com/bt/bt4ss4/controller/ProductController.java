package com.bt.bt4ss4.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {
        private String productId;
        private String name;
        private double price;
        private int quantity;

        public Product() {
        }

        public Product(String productId, String name, double price, int quantity) {
            this.productId = productId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    private List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop", 1500, 10));
        products.add(new Product("P002", "Mouse", 20, 50));
    }

    @PutMapping("/{productId}")
    public Object updateProduct(
            @PathVariable String productId,
            @RequestBody Product request
    ) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                product.setName(request.getName());
                product.setPrice(request.getPrice());
                product.setQuantity(request.getQuantity());

                return product;
            }
        }

        return "Product not found with id: " + productId;
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable String productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                products.remove(product);
                return "Deleted product successfully with id: " + productId;
            }
        }

        return "Product not found with id: " + productId;
    }
}