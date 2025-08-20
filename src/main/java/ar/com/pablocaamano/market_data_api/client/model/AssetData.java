package ar.com.pablocaamano.market_data_api.client.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AssetData {
    @JsonProperty("denominationCcy")
    private String currency;
    private String symbol;
    private int settlementType;
    private BigDecimal openingPrice;
    private BigDecimal offerPrice;
    private BigDecimal bidPrice;
    private BigDecimal closingPrice;
    private BigDecimal previousClosingPrice;
    private BigDecimal tradingLowPrice;
    private BigDecimal tradingHighPrice;
    private BigDecimal volumeAmount;
    private Double volume;
    private Double numberOfOrders;
    private String market;
}
