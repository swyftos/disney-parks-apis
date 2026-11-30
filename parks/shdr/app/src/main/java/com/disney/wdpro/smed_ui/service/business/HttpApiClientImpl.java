package com.disney.wdpro.smed_ui.service.business;

import android.text.TextUtils;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class HttpApiClientImpl<Response> {
    static final int GET = 1;
    static final int POST = 2;
    private final HttpApiClientHolder httpApiClientHolder;

    static class HttpApiClientHolder<Response, Request> {
        public String baseUrl;
        public Decoder decoder;
        public int method;
        public OAuthApiClient oAuthApiClient;
        public String paramName;
        public String paramValue;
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
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
            HttpApiClientHolder httpApiClientHolder = this.httpApiClientHolder;
            return (Response) httpApiClientHolder.oAuthApiClient.post(httpApiClientHolder.baseUrl, httpApiClientHolder.responseClass).withGuestAuthentication().appendEncodedPath(this.httpApiClientHolder.path).withBody(this.httpApiClientHolder.request).withResponseDecoder(gsonDecoder).acceptsJson().setJsonContentType().execute().getPayload();
        }
        Decoder gsonDecoder2 = new Decoder.GsonDecoder();
        HttpApiClientHolder httpApiClientHolder2 = this.httpApiClientHolder;
        HttpApiClient.RequestBuilder requestBuilderAppendEncodedPath = httpApiClientHolder2.oAuthApiClient.get(httpApiClientHolder2.baseUrl, httpApiClientHolder2.responseClass).withGuestAuthentication().appendEncodedPath(this.httpApiClientHolder.path);
        Decoder decoder = this.httpApiClientHolder.decoder;
        if (decoder != null) {
            gsonDecoder2 = decoder;
        }
        HttpApiClient.RequestBuilder jsonContentType = requestBuilderAppendEncodedPath.withResponseDecoder(gsonDecoder2).acceptsJson().setJsonContentType();
        if (!TextUtils.isEmpty(this.httpApiClientHolder.paramName) && !TextUtils.isEmpty(this.httpApiClientHolder.paramValue)) {
            HttpApiClientHolder httpApiClientHolder3 = this.httpApiClientHolder;
            jsonContentType.withParam(httpApiClientHolder3.paramName, httpApiClientHolder3.paramValue);
        }
        return (Response) jsonContentType.execute().getPayload();
    }
}
