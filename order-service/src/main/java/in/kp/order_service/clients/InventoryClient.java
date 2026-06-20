package in.kp.order_service.clients;

import in.kp.order_service.dtos.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service", path = "/inventory")
public interface InventoryClient {

    @GetMapping("/products/{productId}")
    ProductDTO getProductById(@PathVariable("productId") Long productId);

    @PostMapping("/products/reduce-stock")
    void reduceStock(@RequestParam("productId") Long productId, @RequestParam("quantity") Integer quantity);
}
