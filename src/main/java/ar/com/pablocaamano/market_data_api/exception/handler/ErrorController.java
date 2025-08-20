package ar.com.pablocaamano.market_data_api.exception.handler;

import ar.com.pablocaamano.market_data_api.exception.InternalServerException;
import ar.com.pablocaamano.market_data_api.model.Error;
import ar.com.pablocaamano.market_data_api.model.HttpResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.List;

@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ErrorController {

    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<HttpResponse> handleInternalError(InternalServerException exception, HttpServletRequest request) {
        HttpResponse response = HttpResponse.builder()
                .timestamp(LocalDateTime.now())
                .request(request.getMethod().concat(" ").concat(request.getRequestURI()))
                .message(exception.getMessage())
                .errors(List.of(Error.builder()
                        .code(exception.getCode())
                        .description(exception.getDescription())
                        .build()))
                .build();
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
