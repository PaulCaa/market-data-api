package ar.com.pablocaamano.market_data_api.client.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PriceRequest {
    private boolean excludeZeroPxAndQty;
    @JsonProperty("T0")
    private boolean t0;
    @JsonProperty("T1")
    private boolean t1;
}
