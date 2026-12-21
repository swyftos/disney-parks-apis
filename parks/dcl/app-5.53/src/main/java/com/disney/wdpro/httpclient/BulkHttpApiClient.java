package com.disney.wdpro.httpclient;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class BulkHttpApiClient {
    private HttpApiClient httpClient;
    private OAuthApiClient oAuthApiClient;
    private String serviceBaseUrl;

    @Inject
    public BulkHttpApiClient(OAuthApiClient oAuthApiClient, HttpApiClient httpApiClient, String str) {
        this.oAuthApiClient = oAuthApiClient;
        this.httpClient = httpApiClient;
        this.serviceBaseUrl = str;
    }

    public static class BulkResponseBodyDeserializer implements JsonDeserializer<BulkResponse$BulkResponseBody> {
        private int index;
        private List<HttpApiClient.RequestBuilder<?>> requests;

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX WARN: Type inference failed for: r2v5, types: [com.disney.wdpro.httpclient.BulkResponse$BulkResponseBody] */
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public BulkResponse$BulkResponseBody m9734deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            List<HttpApiClient.RequestBuilder<?>> list = this.requests;
            int i = this.index;
            this.index = i + 1;
            HttpApiClient.RequestBuilder<?> requestBuilder = list.get(i);
            try {
                final Object objDecode = requestBuilder.decoder.decode(new ByteArrayInputStream(jsonElement.getAsString().getBytes()), requestBuilder.payloadClass);
                return new Object(objDecode) { // from class: com.disney.wdpro.httpclient.BulkResponse$BulkResponseBody
                    private Object response;

                    {
                        this.response = objDecode;
                    }
                };
            } catch (IOException e) {
                throw new JsonParseException(e);
            }
        }
    }
}
