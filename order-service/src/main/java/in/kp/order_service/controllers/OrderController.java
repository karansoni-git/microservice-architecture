package in.kp.order_service.controllers;

import in.kp.order_service.dtos.OrderDTO;
import in.kp.order_service.dtos.ProductDTO;
import in.kp.order_service.services.OrderServices;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/core")
@RefreshScope
public class OrderController {

    private final OrderServices orderServices;

    @Value("${app.developer}")
    private String developer;

    @GetMapping("/developer")
    public String getDeveloper() {
        return "DEVELOPER OF THE APPLICATION : " + developer;
    }

    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        List<OrderDTO> allOrdersDTO = orderServices.getAllOrders();
        if (!allOrdersDTO.isEmpty()) {
            log.info("SUCCESSFULLY GET ALL ORDERS DETAILS");
            return new ResponseEntity<>(allOrdersDTO, HttpStatus.OK);
        }
        log.info("THERE IS NO ORDER");
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long orderId) {
        OrderDTO orderDTO = orderServices.getOrderById(orderId);
        log.info("SUCCESSFULLY GET THE ORDER DETAILS");
        return new ResponseEntity<>(orderDTO, HttpStatus.OK);
    }

    @PostMapping("/create-order")
    public ResponseEntity<OrderDTO> createOrder(@RequestParam Long productId, @RequestParam Integer quantity, @RequestParam(required = false) Long orderId) {
        OrderDTO orderDTO = orderServices.createOrder(productId, quantity, orderId);
        return new ResponseEntity<>(orderDTO, HttpStatus.CREATED);
    }
}
