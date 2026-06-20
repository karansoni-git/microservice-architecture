package in.kp.inventory_service.clients;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "order-service" , path = "/orders")
public interface OrderClient {
}
