package in.kp.inventory_service.controllers;

import in.kp.inventory_service.clients.OrderClient;
import in.kp.inventory_service.dtos.ProductDTO;
import in.kp.inventory_service.services.ProductServices;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServices productServices;
    //    these below both are used to call the other service api manually by first finding the client name and then call that method of client
//    private final DiscoveryClient discoveryClient;
//    private final RestClient restClient;
    private final OrderClient orderClient;

    @GetMapping("/jwt-testing")
    public ResponseEntity<String> jwtTesting(@RequestHeader("X-User-Id") Long userId) {
        return new ResponseEntity<>("AUTHENTICATED SUCCESSFULLY WITH USERID : " + userId, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllInventory() {
        List<ProductDTO> allInventory = productServices.getAllInventory();
        if (allInventory != null) {
            return new ResponseEntity<>(allInventory, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long productId) {
        ProductDTO productDTO = productServices.getProductById(productId);
        return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }

    @PostMapping("/reduce-stock")
    public void reduceStock(@RequestParam Long productId, @RequestParam Integer quantity) {
        productServices.reduceStock(productId, quantity);
    }

}
