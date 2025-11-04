package org.olamide.stockservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    @GetMapping("/{productNumber}")
    public int getStock(@PathVariable("productNumber") String productNumber) {
        return switch (productNumber) {
            case "P1" -> 100;
            case "P2" -> 200;
            default -> 0;
        };
    }
}
