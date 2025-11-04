package org.olamide.productservice.web;

import org.olamide.productservice.client.StockClient;
import org.olamide.productservice.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private StockClient stockClient;


    @GetMapping("/{productNumber}")
    public Product getProduct(@PathVariable String productNumber) {
        int stock = stockClient.getStock(productNumber);
        String name = switch (productNumber) {
            case "P1" -> "HP :Laptop";
            case "P2" -> "Apple Laptop";
            default -> "Brandless Laptop";
        };
        return new Product(productNumber, name, stock);
    }

}
