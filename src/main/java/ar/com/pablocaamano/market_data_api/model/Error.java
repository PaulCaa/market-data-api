package ar.com.pablocaamano.market_data_api.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Error {
    private String code;
    private String description;
}
