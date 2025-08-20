package ar.com.pablocaamano.market_data_api.util;

import ar.com.pablocaamano.market_data_api.client.model.PriceRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

public class HttpUtils {
    public static PriceRequest makeDefaultPriceBody() {
        return PriceRequest.builder()
                .excludeZeroPxAndQty(Boolean.TRUE)
                .t0(Boolean.FALSE)
                .t1(Boolean.TRUE)
                .build();
    }

    public static HttpHeaders makeBaseHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
        headers.add(HttpHeaders.ACCEPT, "*/*");
        headers.add(HttpHeaders.ACCEPT_ENCODING, "gzip, deflate, br, zstd");
        headers.add(HttpHeaders.ACCEPT_LANGUAGE, "es-AR,es;q=0.8,en=US;q=0.5,en;q=0.3");
        headers.add(HttpHeaders.HOST, "open.bymadata.com.ar");
        return headers;
    }
}
