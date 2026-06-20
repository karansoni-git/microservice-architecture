package in.kp.inventory_service.advices;

import in.kp.inventory_service.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseErrorFormat> handleResourceNotFoundException(ResourceNotFoundException exception) {
        ResponseErrorFormat responseErrorFormat = ResponseErrorFormat.builder()
                .errorMessage(exception.getMessage())
                .stamp(LocalDateTime.now())
                .errorCode(HttpStatus.NOT_FOUND)
                .build();

        return new ResponseEntity<>(responseErrorFormat, responseErrorFormat.getErrorCode());
    }
}
