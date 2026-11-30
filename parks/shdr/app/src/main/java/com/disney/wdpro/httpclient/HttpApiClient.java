package com.disney.wdpro.httpclient;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.net.HttpHeaders;
import com.networkbench.agent.impl.harvest.InitUrlConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HttpApiClient {
    private static LogLevel LOG_LEVEL;
    private Decoder defaultDecoder;
    private HttpClientAdapter httpClientAdapter;
    private InterceptorFactory interceptorFactory;

    public interface InterceptorFactory {
        List createInterceptors();
    }

    public enum LogLevel {
        NONE,
        BASIC,
        HEADERS,
        FULL
    }

    public class RequestBuilder {
        private Integer connectTimeout;
        protected Decoder decoder;
        private boolean executed;
        private Request.Method method;
        protected Class<Object> payloadClass;
        private Integer readTimeout;
        private Object requestBody;
        private Uri.Builder uriBuilder;
        private List<RequestInterceptor> requestInterceptors = Lists.newArrayList();
        private List<ResponseInterceptor> responseInterceptors = Lists.newArrayList();
        private Class<?> errorPayloadClass = ServerError.class;
        protected Encoder encoder = new Encoder.DefaultEncoder();
        private Map<String, String> httpHeaders = Maps.newHashMap();

        public RequestBuilder(String str, Request.Method method, Class cls) {
            this.payloadClass = cls;
            this.method = method;
            this.uriBuilder = Uri.parse(str).buildUpon();
            this.decoder = HttpApiClient.this.defaultDecoder;
            List listCreateInterceptors = HttpApiClient.this.interceptorFactory.createInterceptors();
            if (listCreateInterceptors != null) {
                this.requestInterceptors.addAll(listCreateInterceptors);
                this.responseInterceptors.addAll(listCreateInterceptors);
            }
        }

        public RequestBuilder acceptsAll() {
            this.httpHeaders.put(HttpHeaders.ACCEPT, "*/*");
            return this;
        }

        public RequestBuilder acceptsJson() {
            this.httpHeaders.put(HttpHeaders.ACCEPT, InitUrlConnection.CONTENT_TYPE_VALUE);
            return this;
        }

        public RequestBuilder addAllMediaContentTypeHeader() {
            this.httpHeaders.put("Content-Type", "*/*");
            return this;
        }

        public RequestBuilder appendEncodedPath(String str) {
            Preconditions.checkNotNull(str, "The new segment cannot be null.");
            this.uriBuilder.appendEncodedPath(str);
            return this;
        }

        public RequestBuilder appendPath(String str) {
            Preconditions.checkNotNull(str, "The new segment cannot be null.");
            this.uriBuilder.appendPath(str);
            return this;
        }

        protected Request build() {
            try {
                return new Request(new URL(this.uriBuilder.build().toString()), this.method, this.httpHeaders, this.payloadClass, this.errorPayloadClass, this.requestBody, this.connectTimeout, this.readTimeout);
            } catch (MalformedURLException e) {
                throw new RuntimeException("Creating the url", e);
            }
        }

        public Response execute() {
            Preconditions.checkState(!this.executed, "The request is already executed.");
            Response responseSubmit = HttpApiClient.this.httpClientAdapter.submit(build(), this.decoder, this.encoder, this.requestInterceptors, this.responseInterceptors);
            this.executed = true;
            return responseSubmit;
        }

        public RequestBuilder setJsonContentType() {
            this.httpHeaders.put("Content-Type", InitUrlConnection.CONTENT_TYPE_VALUE);
            return this;
        }

        public RequestBuilder setUrlEncodedContentType() {
            this.httpHeaders.put("Content-Type", "application/x-www-form-urlencoded");
            return this;
        }

        public RequestBuilder withBody(Object obj) {
            Preconditions.checkNotNull(obj, "The requestBody cannot be null.");
            Preconditions.checkState(this.method != Request.Method.GET, "The requestBody is not allowed in a 'Get' method");
            this.requestBody = obj;
            return this;
        }

        public RequestBuilder withConnectionTimeout(int i) {
            this.connectTimeout = Integer.valueOf(i);
            return this;
        }

        public RequestBuilder withErrorPayload(Class cls) {
            Preconditions.checkNotNull(cls, "The response interceptor cannot be null.");
            this.errorPayloadClass = cls;
            return this;
        }

        public RequestBuilder withHeader(String str, String str2) {
            Preconditions.checkNotNull(str, "The header key cannot be null.");
            Preconditions.checkNotNull(str, "The header value cannot be null.");
            this.httpHeaders.put(str, str2);
            return this;
        }

        public RequestBuilder withParam(String str, String str2) {
            Preconditions.checkNotNull(str, "The param key cannot be null.");
            Preconditions.checkNotNull(str2, "The param value cannot be null.");
            this.uriBuilder.appendQueryParameter(str, str2);
            return this;
        }

        public RequestBuilder withReadTimeout(int i) {
            this.readTimeout = Integer.valueOf(i);
            return this;
        }

        public RequestBuilder withRequestInterceptor(RequestInterceptor requestInterceptor) {
            Preconditions.checkNotNull(requestInterceptor, "The request interceptor cannot be null.");
            this.requestInterceptors.add(requestInterceptor);
            return this;
        }

        public RequestBuilder withResponseDecoder(Decoder decoder) {
            Preconditions.checkNotNull(decoder, "The decoder cannot be null.");
            this.decoder = decoder;
            return this;
        }

        public RequestBuilder withResponseInterceptor(ResponseInterceptor responseInterceptor) {
            Preconditions.checkNotNull(responseInterceptor, "The response interceptor cannot be null.");
            this.responseInterceptors.add(responseInterceptor);
            return this;
        }
    }

    public HttpApiClient(HttpClientAdapter httpClientAdapter) {
        this(httpClientAdapter, new Decoder.GsonDecoder());
    }

    public HttpApiClient(HttpClientAdapter httpClientAdapter, Decoder decoder) {
        this(httpClientAdapter, new InterceptorFactory() { // from class: com.disney.wdpro.httpclient.HttpApiClient.1
            @Override // com.disney.wdpro.httpclient.HttpApiClient.InterceptorFactory
            public List createInterceptors() {
                return Lists.newArrayList();
            }
        }, decoder);
    }

    public HttpApiClient(HttpClientAdapter httpClientAdapter, InterceptorFactory interceptorFactory, Decoder decoder) {
        Preconditions.checkNotNull(httpClientAdapter, "The adapter cannot be null.");
        Preconditions.checkNotNull(interceptorFactory, "The interceptor factory cannot be null.");
        this.httpClientAdapter = httpClientAdapter;
        this.interceptorFactory = interceptorFactory;
        this.defaultDecoder = decoder;
    }

    public static LogLevel getLogLevel() {
        if (LOG_LEVEL == null) {
            LOG_LEVEL = LogLevel.NONE;
        }
        return LOG_LEVEL;
    }

    protected RequestBuilder createRequest(String str, Request.Method method, Class cls) {
        Preconditions.checkNotNull(str, "The url cannot be null.");
        Preconditions.checkNotNull(cls, "The payload class cannot be null.");
        return new RequestBuilder(str, method, cls);
    }

    public RequestBuilder delete(String str, Class cls) {
        return createRequest(str, Request.Method.DELETE, cls);
    }

    public RequestBuilder get(String str, Class cls) {
        return createRequest(str, Request.Method.GET, cls);
    }

    public RequestBuilder post(String str, Class cls) {
        return createRequest(str, Request.Method.POST, cls);
    }

    public RequestBuilder put(String str, Class cls) {
        return createRequest(str, Request.Method.PUT, cls);
    }
}
