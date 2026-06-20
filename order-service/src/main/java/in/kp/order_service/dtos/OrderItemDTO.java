package in.kp.order_service.dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemDTO {
    private Long id;
    private Long productId;
    private Double price;
    private Integer quantity;
    @JsonIgnore
    private OrderDTO orderDTO;
}
