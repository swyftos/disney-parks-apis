package com.disney.wdpro.httpclient;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.akamai.AkamaiManager;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class HttpApiClient {
    private static LogLevel logLevel;
    private AkamaiManager akamaiManager;
    private Decoder defaultDecoder;
    private HttpClientAdapter httpClientAdapter;
    private InterceptorFactory interceptorFactory;

    public interface InterceptorFactory {
        List<Interceptor> createInterceptors();
    }

    public enum LogLevel {
        NONE,
        BASIC,
        HEADERS,
        FULL
    }

    public static void setLogLevel(LogLevel logLevel2) {
        Preconditions.checkNotNull(logLevel2, "logLevel cannot be null");
        LogLevel logLevel3 = logLevel;
        if (logLevel3 == null) {
            logLevel = logLevel2;
        } else {
            DLog.e("HttpApiClient log level already defined. Current log level: %s.", new Object[]{logLevel3});
        }
    }

    public static LogLevel getLogLevel() {
        if (logLevel == null) {
            logLevel = LogLevel.NONE;
        }
        return logLevel;
    }

    public <T> HttpApiClient() {
        this(new HttpUrlConnectionClientAdapter());
    }

    public <T> HttpApiClient(HttpClientAdapter httpClientAdapter) {
        this(httpClientAdapter, new Decoder.GsonDecoder());
    }

    public <T> HttpApiClient(HttpClientAdapter httpClientAdapter, Decoder decoder) {
        this(httpClientAdapter, new InterceptorFactory() { // from class: com.disney.wdpro.httpclient.HttpApiClient$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.httpclient.HttpApiClient.InterceptorFactory
            public final List createInterceptors() {
                return Lists.newArrayList();
            }
        }, decoder);
    }

    public <T> HttpApiClient(HttpClientAdapter httpClientAdapter, InterceptorFactory interceptorFactory, Decoder decoder) {
        this(httpClientAdapter, interceptorFactory, decoder, new AkamaiManager() { // from class: com.disney.wdpro.httpclient.HttpApiClient.1
            @Override // com.disney.wdpro.httpclient.akamai.AkamaiManager
            public String getTrafficProtectionHeaderData() {
                return "";
            }

            @Override // com.disney.wdpro.httpclient.akamai.AkamaiManager
            public String getUserAgentHeaderData() {
                return "";
            }
        });
    }

    @Inject
    public <T> HttpApiClient(HttpClientAdapter httpClientAdapter, InterceptorFactory interceptorFactory, Decoder decoder, AkamaiManager akamaiManager) {
        Preconditions.checkNotNull(httpClientAdapter, "The adapter cannot be null.");
        Preconditions.checkNotNull(interceptorFactory, "The interceptor factory cannot be null.");
        this.httpClientAdapter = httpClientAdapter;
        this.interceptorFactory = interceptorFactory;
        this.defaultDecoder = decoder;
        this.akamaiManager = akamaiManager;
    }

    public <T> RequestBuilder<T> get(String str, Class<T> cls) {
        return createRequest(str, Request.Method.GET, cls);
    }

    public <T> RequestBuilder<T> post(String str, Class<T> cls) {
        return createRequest(str, Request.Method.POST, cls);
    }

    public <T> RequestBuilder<T> delete(String str, Class<T> cls) {
        return createRequest(str, Request.Method.DELETE, cls);
    }

    protected <T> RequestBuilder<T> createRequest(String str, Request.Method method, Class<T> cls) {
        Preconditions.checkNotNull(str, "The url cannot be null.");
        Preconditions.checkNotNull(cls, "The payload class cannot be null.");
        return new RequestBuilder<>(str, method, cls);
    }

    public class RequestBuilder<T> {
        private Integer connectTimeout;
        protected Decoder decoder;
        private boolean executed;
        private Request.Method method;
        protected Class<T> payloadClass;
        private Integer readTimeout;
        private Object requestBody;
        private Uri.Builder uriBuilder;
        private List<RequestInterceptor> requestInterceptors = Lists.newArrayList();
        private List<ResponseInterceptor> responseInterceptors = Lists.newArrayList();
        private Class<?> errorPayloadClass = ServerError.class;
        protected Encoder encoder = new Encoder.DefaultEncoder();
        private Map<String, String> httpHeaders = Maps.newHashMap();

        public RequestBuilder(String str, Request.Method method, Class<T> cls) {
            this.payloadClass = cls;
            this.method = method;
            this.uriBuilder = Uri.parse(str).buildUpon();
            this.decoder = HttpApiClient.this.defaultDecoder;
            List<Interceptor> listCreateInterceptors = HttpApiClient.this.interceptorFactory.createInterceptors();
            if (listCreateInterceptors != null) {
                this.requestInterceptors.addAll(listCreateInterceptors);
                this.responseInterceptors.addAll(listCreateInterceptors);
            }
        }

        public RequestBuilder<T> withParam(String str, String str2) {
            Preconditions.checkNotNull(str, "The param key cannot be null.");
            Preconditions.checkNotNull(str2, "The param value cannot be null.");
            this.uriBuilder.appendQueryParameter(str, str2);
            return this;
        }

        public RequestBuilder<T> appendPath(String str) {
            Preconditions.checkNotNull(str, "The new segment cannot be null.");
            this.uriBuilder.appendPath(str);
            return this;
        }

        public RequestBuilder<T> appendEncodedPath(String str) {
            Preconditions.checkNotNull(str, "The new segment cannot be null.");
            this.uriBuilder.appendEncodedPath(str);
            return this;
        }

        public RequestBuilder<T> withBody(Object obj) {
            Preconditions.checkNotNull(obj, "The requestBody cannot be null.");
            Preconditions.checkState(this.method != Request.Method.GET, "The requestBody is not allowed in a 'Get' method");
            this.requestBody = obj;
            return this;
        }

        public RequestBuilder<T> withHeader(String str, String str2) {
            Preconditions.checkNotNull(str, "The header key cannot be null.");
            Preconditions.checkNotNull(str, "The header value cannot be null.");
            this.httpHeaders.put(str, str2);
            return this;
        }

        public RequestBuilder<T> withRequestInterceptor(RequestInterceptor requestInterceptor) {
            Preconditions.checkNotNull(requestInterceptor, "The request interceptor cannot be null.");
            this.requestInterceptors.add(requestInterceptor);
            return this;
        }

        public RequestBuilder<T> withResponseInterceptor(ResponseInterceptor responseInterceptor) {
            Preconditions.checkNotNull(responseInterceptor, "The response interceptor cannot be null.");
            this.responseInterceptors.add(responseInterceptor);
            return this;
        }

        public RequestBuilder<T> withErrorPayload(Class<Object> cls) {
            Preconditions.checkNotNull(cls, "The response interceptor cannot be null.");
            this.errorPayloadClass = cls;
            return this;
        }

        public RequestBuilder<T> withConnectionTimeout(int i) {
            this.connectTimeout = Integer.valueOf(i);
            return this;
        }

        public RequestBuilder<T> withReadTimeout(int i) {
            this.readTimeout = Integer.valueOf(i);
            return this;
        }

        public RequestBuilder<T> acceptsJson() {
            this.httpHeaders.put("Accept", "application/json");
            return this;
        }

        public RequestBuilder<T> acceptsAll() {
            this.httpHeaders.put("Accept", "*/*");
            return this;
        }

        public RequestBuilder<T> setJsonContentType() {
            this.httpHeaders.put("Content-Type", "application/json");
            return this;
        }

        public RequestBuilder<T> addAllMediaContentTypeHeader() {
            this.httpHeaders.put("Content-Type", "*/*");
            return this;
        }

        public RequestBuilder<T> setUrlEncodedContentType() {
            this.httpHeaders.put("Content-Type", "application/x-www-form-urlencoded");
            return this;
        }

        public RequestBuilder<T> withAkamaiTrafficProtectionHeader() {
            String trafficProtectionHeaderData = HttpApiClient.this.akamaiManager.getTrafficProtectionHeaderData();
            String userAgentHeaderData = HttpApiClient.this.akamaiManager.getUserAgentHeaderData();
            withHeader("X-acf-sensor-data", trafficProtectionHeaderData);
            withHeader("User-Agent", userAgentHeaderData);
            return this;
        }

        public RequestBuilder<T> withResponseDecoder(Decoder decoder) {
            Preconditions.checkNotNull(decoder, "The decoder cannot be null.");
            this.decoder = decoder;
            return this;
        }

        protected Request<T> build() {
            try {
                return new Request<>(new URL(this.uriBuilder.build().toString()), this.method, this.httpHeaders, this.payloadClass, this.errorPayloadClass, this.requestBody, this.connectTimeout, this.readTimeout);
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException("Creating the url", e);
            }
        }

        public Response<T> execute() throws IOException {
            Preconditions.checkState(!this.executed, "The request is already executed.");
            this.executed = true;
            try {
                DLog.d("Calling execute() on Request builder.", new Object[0]);
                return HttpApiClient.this.httpClientAdapter.submit(build(), this.decoder, this.encoder, this.requestInterceptors, this.responseInterceptors);
            } catch (UnSuccessStatusException e) {
                DLog.e("UnSuccessStatusException", new Object[]{e});
                throw e;
            } catch (IOException e2) {
                DLog.e("IOException occurred", new Object[]{e2});
                throw e2;
            }
        }
    }
}
