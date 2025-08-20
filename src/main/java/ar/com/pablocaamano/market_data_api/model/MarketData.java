package ar.com.pablocaamano.market_data_api.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class MarketData {
    private List<Object> cedears;
    private List<Object> etfs;
    private boolean isMarketOpen;
}
