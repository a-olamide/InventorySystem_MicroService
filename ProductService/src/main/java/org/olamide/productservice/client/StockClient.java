package org.olamide.productservice.client;

import lombok.Setter;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(name = "stockClient", url = "${stock.service.url}")
@FeignClient(name = "StockService")
public interface StockClient {

    @GetMapping("/api/stock/{productNumber}")
    int getStock(@PathVariable("productNumber") String productNumber);
}
