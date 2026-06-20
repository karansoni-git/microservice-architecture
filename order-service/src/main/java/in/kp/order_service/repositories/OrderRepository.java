package in.kp.order_service.repositories;

import in.kp.order_service.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
    Order findTopByOrderByIdDesc();
}
