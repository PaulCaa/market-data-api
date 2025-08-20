package ar.com.pablocaamano.market_data_api.service.impl;

import ar.com.pablocaamano.market_data_api.client.BymaDataClient;
import ar.com.pablocaamano.market_data_api.client.model.AssetData;
import ar.com.pablocaamano.market_data_api.model.MarketData;
import ar.com.pablocaamano.market_data_api.service.PriceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class PriceServiceImpl implements PriceService {
    private final BymaDataClient bymaDataClient;

    public PriceServiceImpl(BymaDataClient bymaDataClient) {
        this.bymaDataClient = bymaDataClient;
    }

    @Override
    public MarketData getPricesFromMarket() {
        log.info("List all prices from market");
        MarketData md = MarketData.builder()
                .isMarketOpen(this.bymaDataClient.isMarketOpen())
                .build();
        List<AssetData> cdr = this.bymaDataClient.obtainCedearPrices();
        List<AssetData> etf = this.bymaDataClient.obtainEtfPrices();
        //TODO map prices lists
        return md;
    }
}
