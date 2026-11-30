package com.disney.wdpro.facialpass.service.business;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HttpApiClientImpl<Response> {
    static final int GET = 1;
    static final int POST = 2;
    private final HttpApiClientHolder httpApiClientHolder;

    static class HttpApiClientHolder<Response, Request> {
        public String baseUrl;
        public int method;
        public OAuthApiClient oAuthApiClient;
        public String path;
        public Request request;
        public Class<Response> responseClass;

        HttpApiClientHolder() {
        }
    }

    public HttpApiClientImpl(HttpApiClientHolder httpApiClientHolder) {
        this.httpApiClientHolder = httpApiClientHolder;
    }

    public Response execute() throws IOException {
        Preconditions.checkNotNull(this.httpApiClientHolder, "the holder cannot be null");
        int i = this.httpApiClientHolder.method;
        if (i == 1) {
            Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
            HttpApiClientHolder httpApiClientHolder = this.httpApiClientHolder;
            return (Response) httpApiClientHolder.oAuthApiClient.get(httpApiClientHolder.baseUrl, httpApiClientHolder.responseClass).withGuestAuthentication().appendEncodedPath(this.httpApiClientHolder.path).withResponseDecoder(gsonDecoder).acceptsJson().setJsonContentType().execute().getPayload();
        }
        if (i != 2) {
            return null;
        }
        Decoder.GsonDecoder gsonDecoder2 = new Decoder.GsonDecoder();
        HttpApiClientHolder httpApiClientHolder2 = this.httpApiClientHolder;
        HttpApiClient.RequestBuilder jsonContentType = httpApiClientHolder2.oAuthApiClient.post(httpApiClientHolder2.baseUrl, httpApiClientHolder2.responseClass).withGuestAuthentication().appendEncodedPath(this.httpApiClientHolder.path).withResponseDecoder(gsonDecoder2).acceptsJson().setJsonContentType();
        Object obj = this.httpApiClientHolder.request;
        if (obj != null) {
            jsonContentType.withBody(obj);
        }
        return (Response) jsonContentType.execute().getPayload();
    }
}
