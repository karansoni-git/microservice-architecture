package in.kp.inventory_service.dtos;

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
    private List<OrderItemDTO> orderItems;
}
