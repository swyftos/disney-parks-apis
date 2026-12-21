package com.disney.wdpro.httpclient.authentication;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.AuthenticationInterceptor;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import java.io.IOException;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class AuthenticationApiClient {
    private final AuthConfig authConfig;
    private final HttpApiClient client;
    private final AuthEnvironment environment;

    @Inject
    public AuthenticationApiClient(HttpApiClient httpApiClient, AuthEnvironment authEnvironment, AuthConfig authConfig) {
        this.environment = (AuthEnvironment) Preconditions.checkNotNull(authEnvironment, "The AuthEnvironment cannot be null.");
        Preconditions.checkNotNull(authEnvironment.getAuthzServiceUrl());
        Preconditions.checkNotNull(authEnvironment.getProfileServiceBaseUrl());
        Preconditions.checkNotNull(authEnvironment.getAuthzClientId());
        this.client = (HttpApiClient) Preconditions.checkNotNull(httpApiClient);
        this.authConfig = (AuthConfig) Preconditions.checkNotNull(authConfig);
    }

    public JSONObject publicAuthentication(String str) throws JSONException, IOException {
        return (JSONObject) this.client.post(this.environment.getAuthzServiceUrl(), JSONObject.class).appendPath("token").withBody("grant_type=assertion&assertion_type=public&client_id=" + str).setUrlEncodedContentType().withResponseDecoder(new Decoder.JSONObjectDecoder()).execute().getPayload();
    }

    @Deprecated
    public LoginResponse loginWithRefreshToken(AuthenticationManager authenticationManager, String str, String str2, String str3) throws JSONException, IOException {
        PublicAuthenticationInterceptor publicAuthenticationInterceptor = new PublicAuthenticationInterceptor(authenticationManager, str);
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.client.post(this.environment.getProfileServiceBaseUrl(), LoginResponse.class).appendEncodedPath("v4/clients").appendPath(str).appendEncodedPath("guests/login/refreshToken").setJsonContentType().withResponseInterceptor(publicAuthenticationInterceptor).withRequestInterceptor(publicAuthenticationInterceptor).withErrorPayload(LoginResponse.class).withBody(new LoginWithRefreshTokenRequest(str2)).withResponseDecoder(new Decoder.GsonDecoder());
        if (!Strings.isNullOrEmpty(str3)) {
            requestBuilderWithResponseDecoder.withParam("generateJwt", str3);
        }
        return (LoginResponse) requestBuilderWithResponseDecoder.execute().getPayload();
    }

    private static class LoginWithRefreshTokenRequest {
        private String refreshToken;

        public LoginWithRefreshTokenRequest(String str) {
            this.refreshToken = str;
        }
    }

    private class PublicAuthenticationInterceptor extends AuthenticationInterceptor {
        private final String clientId;

        @Override // com.disney.wdpro.httpclient.ResponseInterceptor
        public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
            super.interceptException(iOException);
        }

        @Override // com.disney.wdpro.httpclient.ResponseInterceptor
        public /* bridge */ /* synthetic */ void responseBodyEnd() {
            super.responseBodyEnd();
        }

        @Override // com.disney.wdpro.httpclient.ResponseInterceptor
        public /* bridge */ /* synthetic */ void responseBodyStart() {
            super.responseBodyStart();
        }

        public PublicAuthenticationInterceptor(AuthenticationManager authenticationManager, String str) {
            super(authenticationManager, "com.disney.android.public", null);
            this.clientId = str;
        }

        @Override // com.disney.wdpro.httpclient.AuthenticationInterceptor
        protected String getToken(String str, String str2) throws AuthenticatorException {
            try {
                Optional<String> optionalPeekAuthToken = this.authManager.peekAuthToken(this.clientId, str);
                return optionalPeekAuthToken.isPresent() ? (String) optionalPeekAuthToken.get() : this.authManager.getPublicToken(this.clientId);
            } catch (Exception e) {
                DLog.w(e, "Trying to get the authToken type %s", new Object[]{str});
                throw new AuthenticatorException(e);
            }
        }
    }

    private static class LoginRequest {
        private String loginValue;
        private String password;

        public LoginRequest(String str, String str2) {
            this.loginValue = str;
            this.password = str2;
        }
    }
}
