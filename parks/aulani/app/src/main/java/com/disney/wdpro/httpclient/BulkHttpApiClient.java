package com.disney.wdpro.httpclient;

import com.disney.wdpro.dlog.DLog;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    public BulkRequestBuilder createBulkRequestWithPublicAuthentication() {
        return new BulkRequestBuilder(false);
    }

    public BulkRequestBuilder createBulkRequestWithGuestAuthentication() {
        return new BulkRequestBuilder(true);
    }

    public class BulkRequestBuilder {
        private HttpApiClient.RequestBuilder<BulkRequestResponses> builder;
        private List<HttpApiClient.RequestBuilder<?>> requests = Lists.newArrayList();

        public BulkRequestBuilder(boolean z) {
            if (z) {
                this.builder = BulkHttpApiClient.this.oAuthApiClient.post(BulkHttpApiClient.this.serviceBaseUrl, BulkRequestResponses.class).withGuestAuthentication();
            } else {
                this.builder = BulkHttpApiClient.this.oAuthApiClient.post(BulkHttpApiClient.this.serviceBaseUrl, BulkRequestResponses.class).withPublicAuthentication();
            }
            this.builder.appendEncodedPath("bulk-service/execute").setJsonContentType().acceptsJson();
        }

        public <T> HttpApiClient.RequestBuilder<T> addGetRequest(String str, Class<T> cls) {
            return addRequest(BulkHttpApiClient.this.httpClient.get(str, cls));
        }

        public <T> HttpApiClient.RequestBuilder<T> addPostRequest(String str, Class<T> cls) {
            return addRequest(BulkHttpApiClient.this.httpClient.post(str, cls));
        }

        public <T> HttpApiClient.RequestBuilder<T> addPutRequest(String str, Class<T> cls) {
            return addRequest(BulkHttpApiClient.this.httpClient.put(str, cls));
        }

        public <T> HttpApiClient.RequestBuilder<T> addDeleteRequest(String str, Class<T> cls) {
            return addRequest(BulkHttpApiClient.this.httpClient.delete(str, cls));
        }

        private <T> HttpApiClient.RequestBuilder<T> addRequest(HttpApiClient.RequestBuilder<T> requestBuilder) {
            this.requests.add(requestBuilder);
            return requestBuilder;
        }

        public BulkRequestBuilder withResponseDecoder(Decoder decoder) {
            this.builder.withResponseDecoder(decoder);
            return this;
        }

        public Response<BulkRequestResponses> execute() throws IOException {
            RequestContainer requestContainer = new RequestContainer(this.requests);
            this.builder.withBody(requestContainer);
            Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
            gsonDecoder.getBuilder().registerTypeAdapter(BulkResponse.BulkResponseBody.class, new BulkResponseBodyDeserializer(this.requests));
            this.builder.withResponseDecoder(gsonDecoder);
            Response<BulkRequestResponses> responseExecute = this.builder.execute();
            logBulkServiceErrors(responseExecute.getPayload(), requestContainer);
            return responseExecute;
        }

        private void logBulkServiceErrors(BulkRequestResponses bulkRequestResponses, RequestContainer requestContainer) {
            if (bulkRequestResponses == null || bulkRequestResponses.responses == null) {
                return;
            }
            List list = bulkRequestResponses.responses;
            for (int i = 0; i < list.size(); i++) {
                BulkResponse bulkResponse = (BulkResponse) list.get(i);
                if (bulkResponse.getErrorMessage() != null) {
                    DLog.d("Error message: %s - For Bulk request: %s", bulkResponse.getErrorMessage(), ((BulkRequest) requestContainer.requests.get(i)).url);
                }
            }
        }

        private class RequestContainer {
            private List<BulkRequest> requests = Lists.newArrayList();

            public RequestContainer(List<HttpApiClient.RequestBuilder<?>> list) {
                Iterator<HttpApiClient.RequestBuilder<?>> it = list.iterator();
                while (it.hasNext()) {
                    this.requests.add(BulkRequestBuilder.this.new BulkRequest(it.next().build()));
                }
            }
        }

        private class BulkRequest {
            private Object body;
            private Map<String, String> headers;
            private String method;
            private String url;

            public BulkRequest(Request<?> request) {
                this.url = request.getUrl().toString();
                this.method = request.getMethod().name();
                Object requestBody = request.getRequestBody();
                this.body = requestBody;
                if (requestBody != null && !(requestBody instanceof String)) {
                    Gson gson = new Gson();
                    Object obj = this.body;
                    this.body = !(gson instanceof Gson) ? gson.toJson(obj) : GsonInstrumentation.toJson(gson, obj);
                }
                this.headers = request.getHttpHeaders();
            }
        }
    }

    public static class BulkRequestResponses {
        private List<BulkResponse> responses;

        public List<BulkResponse> getResponses() {
            return this.responses;
        }

        public boolean isCompleteBulkSuccess() {
            Iterator<BulkResponse> it = this.responses.iterator();
            while (it.hasNext()) {
                int responseCode = it.next().getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    return false;
                }
            }
            return true;
        }
    }

    public static class BulkResponseBodyDeserializer implements JsonDeserializer<BulkResponse.BulkResponseBody> {
        private int index;
        private List<HttpApiClient.RequestBuilder<?>> requests;

        public BulkResponseBodyDeserializer(List<HttpApiClient.RequestBuilder<?>> list) {
            this.requests = list;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public BulkResponse.BulkResponseBody m504deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            List<HttpApiClient.RequestBuilder<?>> list = this.requests;
            int i = this.index;
            this.index = i + 1;
            HttpApiClient.RequestBuilder<?> requestBuilder = list.get(i);
            try {
                return new BulkResponse.BulkResponseBody(requestBuilder.decoder.decode(new ByteArrayInputStream(jsonElement.getAsString().getBytes()), requestBuilder.payloadClass));
            } catch (IOException e) {
                throw new JsonParseException(e);
            }
        }
    }
}
