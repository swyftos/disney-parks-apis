package com.disney.wdpro.httpclient;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Strings;
import com.google.common.primitives.Ints;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AuthenticationInterceptor implements Interceptor {
    private static final int MAX_AUTH_RETRIES = 2;
    protected final AuthenticationManager authManager;
    private final String authenticationType;
    private Request<?> request;
    private final String requesterSwid;
    private boolean requiresSecureScope;
    private boolean stopRetry;

    public AuthenticationInterceptor(AuthenticationManager authenticationManager, String str, String str2) {
        this.authenticationType = str;
        this.requesterSwid = str2;
        this.authManager = authenticationManager;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request<?> request) throws InterceptException {
        this.request = request;
        if (Strings.isNullOrEmpty(this.authenticationType)) {
            return;
        }
        try {
            request.putHeader("Authorization", "BEARER " + getToken(this.authenticationType, this.requesterSwid));
        } catch (AuthenticatorException e) {
            DLog.e(e, "AuthenticationFailure while fetching token", new Object[0]);
            throw new InterceptException(e);
        }
    }

    protected String getToken(String str, String str2) throws AuthenticatorException {
        try {
            try {
                String authToken = this.authManager.getAuthToken(str, str2, this.requiresSecureScope);
                this.requiresSecureScope = false;
                return authToken;
            } catch (AuthenticatorException e) {
                DLog.e(e, "Trying to get the authToken type %s", str);
                throw e;
            }
        } catch (Throwable th) {
            this.requiresSecureScope = false;
            throw th;
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response<?> response) throws InterceptException {
        int statusCode = response.getStatusCode();
        if (statusCode == 401) {
            this.authManager.invalidateAuthToken(this.authenticationType);
        } else {
            if (statusCode != 403) {
                return;
            }
            if (Constants.GUEST_AUTH_TOKEN_TYPE.equals(this.authenticationType)) {
                this.requiresSecureScope = true;
            } else {
                this.authManager.invalidateAuthToken(Constants.PUBLIC_AUTH_TOKEN_TYPE);
            }
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int i) {
        return Ints.asList(new int[]{HttpStatus.SC_UNAUTHORIZED, HttpStatus.SC_FORBIDDEN}).contains(Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return !this.stopRetry && this.request.getRetryCount() < 2;
    }
}
