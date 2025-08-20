package ar.com.pablocaamano.market_data_api.exception;

import lombok.Getter;

@Getter
public class InternalServerException extends RuntimeException {
    private final String code;
    private final String description;

    public InternalServerException(String message, Exception cause) {
        super(message, cause);
        this.code = "500";
        this.description = cause.getMessage();
    }
}
