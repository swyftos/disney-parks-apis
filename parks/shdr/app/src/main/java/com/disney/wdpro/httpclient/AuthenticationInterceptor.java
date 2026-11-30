package com.disney.wdpro.httpclient;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Optional;
import com.google.common.base.Strings;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AuthenticationInterceptor implements RequestInterceptor, ResponseInterceptor {
    protected AuthenticationManager authManager;
    private String authenticationType;
    private Request request;
    private String requesterSwid;

    public AuthenticationInterceptor(AuthenticationManager authenticationManager, String str, String str2) {
        this.authenticationType = str;
        this.requesterSwid = str2;
        this.authManager = authenticationManager;
    }

    protected String getGuestToken(String str) {
        return this.authManager.getAuthTokenFromNative(this.authenticationType, str, false);
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request request) throws InterceptException {
        this.request = request;
        if (Strings.isNullOrEmpty(this.authenticationType)) {
            return;
        }
        try {
            String path = request.getUrl().getPath();
            String randomString = CodeVerifyUtil.getRandomString(43, 128);
            long jCurrentTimeMillis = System.currentTimeMillis();
            request.putHeader("timestamp", String.valueOf(jCurrentTimeMillis));
            String hashVerifierString = CodeVerifyUtil.getHashVerifierString(CodeVerifyUtil.getVerifierString(path, randomString, jCurrentTimeMillis));
            if (this.authManager.isUserAuthenticated() && "com.disney.wdpro.android.mdx.guest".equals(this.authenticationType)) {
                request.putHeader("x-disney-ctoken", Base64.getEncoder().encodeToString((getGuestToken(this.requesterSwid) + "&SHDR_APP_Android&API_GW").getBytes(StandardCharsets.UTF_8)));
            }
            request.putHeader("SHDR_R", randomString);
            request.putHeader("SHDR_V", hashVerifierString);
        } catch (AuthenticatorException e) {
            throw new InterceptException(e);
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response response) {
        int statusCode = response.getStatusCode();
        if (statusCode != 401) {
            if (statusCode != 403) {
                return;
            }
            this.authManager.logout();
        } else {
            Optional<String> optionalPeekAuthToken = this.authManager.peekAuthToken("com.disney.wdpro.android.mdx.guest.refresh");
            try {
                if (optionalPeekAuthToken.isPresent()) {
                    this.authManager.refreshGuestToken(optionalPeekAuthToken.get());
                }
            } catch (IOException | JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int i) {
        return Ints.asList(401, 403).contains(Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return this.request.getRetryCount() < 2;
    }
}
