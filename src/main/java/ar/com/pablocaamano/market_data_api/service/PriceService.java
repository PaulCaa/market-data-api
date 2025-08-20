package ar.com.pablocaamano.market_data_api.service;

import ar.com.pablocaamano.market_data_api.model.MarketData;

public interface PriceService {
    MarketData getPricesFromMarket();
}
