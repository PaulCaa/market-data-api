package ar.com.pablocaamano.market_data_api.client;

import ar.com.pablocaamano.market_data_api.client.model.AssetData;

import java.util.List;

public interface BymaDataClient {
    boolean isMarketOpen();
    List<AssetData> obtainCedearPrices();
    List<AssetData> obtainEtfPrices();
}
