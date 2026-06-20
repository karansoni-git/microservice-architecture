package in.kp.order_service.services;

import in.kp.order_service.clients.InventoryClient;
import in.kp.order_service.dtos.OrderDTO;
import in.kp.order_service.dtos.OrderItemDTO;
import in.kp.order_service.dtos.ProductDTO;
import in.kp.order_service.entities.Order;
import in.kp.order_service.entities.OrderItem;
import in.kp.order_service.entities.OrderStatus;
import in.kp.order_service.exceptions.ResourceNotFoundException;
import in.kp.order_service.repositories.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServices {

    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;
    private final InventoryClient inventoryClient;

    public List<OrderDTO> getAllOrders() {
        log.info("FETCHING ALL ORDERS");
        List<Order> orderList = orderRepository.findAll();
        if (!orderList.isEmpty()) {
            return orderList.stream().map((order) -> modelMapper.map(order, OrderDTO.class)).toList();
        }
        return Collections.emptyList();
    }

    public OrderDTO getOrderById(Long orderId) {
        log.info("FETCHING ORDER DETAILS OF ID : {}", orderId);
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("ORDER IS NOT FOUND WITH THIS ID "));
        return modelMapper.map(order, OrderDTO.class);
    }

    //    @Retry(name = "inventoryRetry", fallbackMethod = "createOrderFallback")
    @RateLimiter(name = "inventoryRateLimiter", fallbackMethod = "createOrderFallback")
    @CircuitBreaker(name = "inventoryCircuitBreaker", fallbackMethod = "createOrderFallback")
    public OrderDTO createOrder(Long productId, Integer quantity, Long orderId) {
        log.info("WORKING ON CREATE ORDER METHOD");
        ProductDTO productDTO = inventoryClient.getProductById(productId);


        OrderItemDTO orderItemDTO = OrderItemDTO.builder().productId(productDTO.getId()).price(productDTO.getPrice()).quantity(quantity).build();

        Order savedOrder = null;
        if (orderId == null) {
            OrderDTO orderDTO = OrderDTO.builder().totalPrice(productDTO.getPrice() * quantity).orderItems(List.of(orderItemDTO)).status(OrderStatus.CONFIRMED).build();
            Order order = modelMapper.map(orderDTO, Order.class);
            for (OrderItem item : order.getOrderItems()) {
                item.setOrder(order);
            }
            savedOrder = orderRepository.save(order);
        } else {
            Order existsOrder = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("ORDER IS NOT AVAILABLE WITH THIS ID!"));
            OrderItem newItem = modelMapper.map(orderItemDTO, OrderItem.class);
            newItem.setOrder(existsOrder);
            existsOrder.getOrderItems().add(newItem);
            Double totalPrice = existsOrder.getOrderItems().stream().mapToDouble(item -> (item.getPrice() * item.getQuantity())).sum();
            existsOrder.setTotalPrice(totalPrice);
            savedOrder = orderRepository.save(existsOrder);
        }
        inventoryClient.reduceStock(productId, quantity);

        return modelMapper.map(savedOrder, OrderDTO.class);
    }

    public OrderDTO createOrderFallback(Long productId, Integer quantity, Long orderId, Throwable throwable) {
        log.error("ERROR OCCURRED DUE TO : {}", throwable.getMessage());
        return new OrderDTO();
    }
}
/*
=> What is a Rate Limiter?
    -> A Rate Limiter controls how many requests are allowed to execute within a specific time period.
    -> Think of it as a security guard at a gate:
        -> Only a certain number of people can enter during a given time window.
        -> If more people arrive, they either:
        -> wait for permission, or
        -> get rejected immediately.
    -> In a microservices architecture, Rate Limiter helps protect a service from:
        -> Too many incoming requests
        -> Server overload
        -> Downstream service failures
        -> API abuse
*/