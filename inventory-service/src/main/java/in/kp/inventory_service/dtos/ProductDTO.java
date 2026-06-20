package in.kp.inventory_service.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private Long id;

    @NotBlank(message = "TITLE COULD NOT BLANK")
    private String title;

    @NotNull(message = "PRICE COULD NOT BE NULL")
    @PositiveOrZero(message = "PRICE CAN NOT BE NEGATIVE")
    private Double price;

    @NotNull(message = "STOCK COULD NOT BE NULL")
    private Integer stock;
}
