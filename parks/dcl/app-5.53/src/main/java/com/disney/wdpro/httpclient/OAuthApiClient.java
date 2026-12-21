package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Preconditions;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class OAuthApiClient {
    private final AuthConfig authConfig;
    private AuthenticationManager authManager;
    private HttpApiClient client;

    @Inject
    public OAuthApiClient(AuthenticationManager authenticationManager, HttpApiClient httpApiClient, AuthConfig authConfig) {
        this.client = httpApiClient;
        this.authManager = authenticationManager;
        this.authConfig = (AuthConfig) Preconditions.checkNotNull(authConfig);
    }

    public <T> RequestBuilder<T> get(String str, Class<T> cls) {
        return new RequestBuilder<>(this.client.get(str, cls));
    }

    public <T> RequestBuilder<T> post(String str, Class<T> cls) {
        return new RequestBuilder<>(this.client.post(str, cls));
    }

    public <T> RequestBuilder<T> delete(String str, Class<T> cls) {
        return new RequestBuilder<>(this.client.delete(str, cls));
    }

    public class RequestBuilder<T> {
        private final HttpApiClient.RequestBuilder<T> httpRequestBuilder;
        private AuthenticationInterceptor interceptor;

        public RequestBuilder(HttpApiClient.RequestBuilder<T> requestBuilder) {
            this.httpRequestBuilder = requestBuilder;
        }

        public HttpApiClient.RequestBuilder<T> withGuestAuthentication() {
            return withGuestAuthentication(null);
        }

        public HttpApiClient.RequestBuilder<T> withGuestAuthentication(List<Integer> list) {
            Preconditions.checkState(this.interceptor == null, "The authentication type is already set");
            setCommonInterceptor("com.disney.android.guest", OAuthApiClient.this.authManager.getUserSwid(), list);
            return this.httpRequestBuilder;
        }

        public HttpApiClient.RequestBuilder<T> withPublicAuthentication() {
            return withPublicAuthentication(null);
        }

        public HttpApiClient.RequestBuilder<T> withPublicAuthentication(List<Integer> list) {
            Preconditions.checkState(this.interceptor == null, "The authentication type is already set");
            setCommonInterceptor("com.disney.android.public", null, list);
            return this.httpRequestBuilder;
        }

        private void setCommonInterceptor(String str, String str2, List<Integer> list) {
            AuthenticationInterceptor authenticationInterceptor = new AuthenticationInterceptor(OAuthApiClient.this.authManager, str, str2, list);
            this.interceptor = authenticationInterceptor;
            this.httpRequestBuilder.withRequestInterceptor(authenticationInterceptor);
            this.httpRequestBuilder.withResponseInterceptor(this.interceptor);
        }
    }
}
