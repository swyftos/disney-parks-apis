package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Preconditions;
import javax.inject.Inject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    public <T> RequestBuilder<T> put(String str, Class<T> cls) {
        return new RequestBuilder<>(this.client.put(str, cls));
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
            Preconditions.checkState(this.interceptor == null, "The authentication type is already set");
            setCommonInterceptor(Constants.GUEST_AUTH_TOKEN_TYPE, OAuthApiClient.this.authManager.getUserSwid());
            return this.httpRequestBuilder;
        }

        public HttpApiClient.RequestBuilder<T> withPublicAuthentication() {
            Preconditions.checkState(this.interceptor == null, "The authentication type is already set");
            setCommonInterceptor(Constants.PUBLIC_AUTH_TOKEN_TYPE, null);
            return this.httpRequestBuilder;
        }

        private void setCommonInterceptor(String str, String str2) {
            AuthenticationInterceptor authenticationInterceptor = new AuthenticationInterceptor(OAuthApiClient.this.authManager, str, str2);
            this.interceptor = authenticationInterceptor;
            this.httpRequestBuilder.withRequestInterceptor(authenticationInterceptor);
            this.httpRequestBuilder.withResponseInterceptor(this.interceptor);
        }
    }
}
