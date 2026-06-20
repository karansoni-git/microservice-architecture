package in.kp.order_service.dtos;

import in.kp.order_service.entities.OrderStatus;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private Long id;
    private Double totalPrice;
    private OrderStatus status;
    private List<OrderItemDTO> orderItems;
}
