package in.kp.inventory_service.advices;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@Builder
public class ResponseErrorFormat {
    private LocalDateTime stamp;
    private String errorMessage;
    private HttpStatus errorCode;
}
