package com.example.product.repository;

import java.util.List;
import java.util.Optional;
import com.example.product.Product;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    private static Product product(int id,String name,String description,double price, boolean available, String category){
        return Product.newBuilder()
                .setProductId(id)
                .setName(name)
                .setDescription(description)
                .setPrice(price)
                .setAvailable(available)
                .setCategory(category)
                .build();
    }
    private List<Product> products = List.of(
            product(101,"Noise-Cancelling Headphones","Wireless over-ear headphones in color blue.",1299.99, true, "Electronics"),
            product(201,"Seraph of The End 30","A Japanese comic book series' 30th book.",149.99,false,"Books"),
            product(202,"Sırça Köşk","A collection of short stories of Sabahattin Ali.",45.00,true,"Books"),
            product(301,"Ceramic Vase", "A mid-sized decorative vase in color light magenta.",250.00, false, "Decorative"),
            product(302, "Bed-side Lamp","A small lamp with a stand.",449.99, true,"Decorative"),
            product(102,"Bluetooth Keyboard","Wireless keyboard with touchpad.",1299.99,false,"Electronics"),
            product(103,"Bluetooth Mouse","Wireless mouse.",599.99,true,"Electronics")
    );

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return products.stream().filter(product -> product.getProductId()==productId).findFirst();
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return products;
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        return products.stream().filter(Product::getAvailable).toList();
    }
}
