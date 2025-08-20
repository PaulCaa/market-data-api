package ar.com.pablocaamano.market_data_api.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Getter
@Setter
@Builder
public class HttpResponse {
    private LocalDateTime timestamp;
    private String request;
    private String message;
    private List<Error> errors;
}
