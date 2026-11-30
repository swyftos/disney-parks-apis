package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OAuthApiClient {
    private AuthenticationManager authManager;
    private HttpApiClient client;

    public class RequestBuilder {
        private final HttpApiClient.RequestBuilder httpRequestBuilder;
        private AuthenticationInterceptor interceptor;

        public RequestBuilder(HttpApiClient.RequestBuilder requestBuilder) {
            this.httpRequestBuilder = requestBuilder;
        }

        private void setInterceptor(String str, String str2) {
            AuthenticationInterceptor authenticationInterceptor = new AuthenticationInterceptor(OAuthApiClient.this.authManager, str, str2);
            this.interceptor = authenticationInterceptor;
            this.httpRequestBuilder.withRequestInterceptor(authenticationInterceptor);
            this.httpRequestBuilder.withResponseInterceptor(this.interceptor);
        }

        public HttpApiClient.RequestBuilder withGuestAuthentication() {
            Preconditions.checkState(this.interceptor == null, "The authentication type is already set");
            setInterceptor("com.disney.wdpro.android.mdx.guest", OAuthApiClient.this.authManager.getUserSwid());
            return this.httpRequestBuilder;
        }

        public HttpApiClient.RequestBuilder withPublicAuthentication() {
            Preconditions.checkState(this.interceptor == null, "The authentication type is already set");
            setInterceptor("com.disney.wdpro.android.mdx.public", null);
            return this.httpRequestBuilder;
        }
    }

    public OAuthApiClient(AuthenticationManager authenticationManager, HttpApiClient httpApiClient) {
        this.client = httpApiClient;
        this.authManager = authenticationManager;
    }

    public RequestBuilder delete(String str, Class cls) {
        return new RequestBuilder(this.client.delete(str, cls));
    }

    public RequestBuilder get(String str, Class cls) {
        return new RequestBuilder(this.client.get(str, cls));
    }

    public RequestBuilder post(String str, Class cls) {
        return new RequestBuilder(this.client.post(str, cls));
    }

    public RequestBuilder put(String str, Class cls) {
        return new RequestBuilder(this.client.put(str, cls));
    }
}
