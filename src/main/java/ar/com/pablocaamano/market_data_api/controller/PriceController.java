package ar.com.pablocaamano.market_data_api.controller;

import ar.com.pablocaamano.market_data_api.model.MarketData;
import ar.com.pablocaamano.market_data_api.service.PriceService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ar.com.pablocaamano.market_data_api.controller.PriceController.BEAN_NAME;

@RestController(BEAN_NAME)
@RequestMapping("/v1/prices")
public class PriceController {
    public static final String BEAN_NAME = "priceController";

    private final PriceService priceService;

    public PriceController(PriceService priceService) {
        this.priceService = priceService;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public MarketData getAllPrices() {
        return this.priceService.getPricesFromMarket();
    }
}
