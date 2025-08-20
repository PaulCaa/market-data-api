package ar.com.pablocaamano.market_data_api.client.impl;

import ar.com.pablocaamano.market_data_api.client.BymaDataClient;
import ar.com.pablocaamano.market_data_api.client.configuration.BymaDataConfiguration;
import ar.com.pablocaamano.market_data_api.client.model.AssetData;
import ar.com.pablocaamano.market_data_api.client.model.AssetType;
import ar.com.pablocaamano.market_data_api.client.model.PriceRequest;
import ar.com.pablocaamano.market_data_api.exception.InternalServerException;
import ar.com.pablocaamano.market_data_api.util.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.EnumMap;
import java.util.List;

import static ar.com.pablocaamano.market_data_api.client.configuration.BymaDataConfiguration.BYMA_DATA_REST_TEMPLATE;
import static ar.com.pablocaamano.market_data_api.client.impl.BymaDataClientImpl.BEAN_NAME;

@Slf4j
@Component(BEAN_NAME)
public class BymaDataClientImpl implements BymaDataClient {
    public static final String BEAN_NAME= "bymaDataClient";

    private final BymaDataConfiguration configuration;
    private final RestTemplate restTemplate;

    private final EnumMap<AssetType,String> urls;

    public BymaDataClientImpl(BymaDataConfiguration configuration,
                              @Qualifier(BYMA_DATA_REST_TEMPLATE) RestTemplate restTemplate) {
        this.configuration = configuration;
        this.restTemplate = restTemplate;

        this.urls = new EnumMap<>(AssetType.class);
        this.urls.put(AssetType.CEDEAR, configuration.getBaseUrl().concat(configuration.getCedearUrn()));
        this.urls.put(AssetType.ETF, configuration.getBaseUrl().concat(configuration.getEtfUrn()));
    }

    @Override
    public boolean isMarketOpen() {
        log.info("Checking if market is opened");
        try {
            String url = this.configuration.getBaseUrl().concat(this.configuration.getMarketOpenUrn());
            return Boolean.TRUE.equals(this.restTemplate.exchange(url, HttpMethod.GET,
                    new HttpEntity<>(HttpUtils.makeBaseHeaders()), Boolean.class).getBody());
        } catch (Exception exception) {
            log.error(exception.getMessage(), exception);
            throw new InternalServerException("Error obtaining market status", exception);
        }
    }

    @Override
    public List<AssetData> obtainCedearPrices() {
        log.info("Obtaining prices of cedears");
        try {
            HttpEntity<PriceRequest> body = new HttpEntity<>(HttpUtils.makeDefaultPriceBody(),
                    HttpUtils.makeBaseHeaders());
            return this.restTemplate.exchange(
                    this.urls.get(AssetType.CEDEAR), HttpMethod.POST, body,
                    new ParameterizedTypeReference<List<AssetData>>() {}).getBody();
        } catch (Exception exception) {
            log.error(exception.getMessage(), exception);
            throw new InternalServerException("Error obtaining cedear prices", exception);
        }
    }

    @Override
    public List<AssetData> obtainEtfPrices() {
        log.info("Obtaining prices of ETFs");
        try {
            HttpEntity<PriceRequest> body = new HttpEntity<>(HttpUtils.makeDefaultPriceBody(),
                    HttpUtils.makeBaseHeaders());
            return this.restTemplate.exchange(
                    this.urls.get(AssetType.ETF), HttpMethod.POST, body,
                    new ParameterizedTypeReference<List<AssetData>>() {}).getBody();
        } catch (Exception exception) {
            log.error(exception.getMessage(), exception);
            throw new InternalServerException("Error obtaining ETF prices", exception);
        }
    }
}
