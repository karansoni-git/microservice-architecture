package in.kp.order_service.advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@Builder
public class ResponseErrorFormat {
    private LocalDateTime stamp;
    private String errorMessage;
    private HttpStatus errorCode;
}
