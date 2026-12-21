package com.disney.wdpro.httpclient;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class AuthenticationInterceptor implements Interceptor {
    private static final int MAX_AUTH_RETRIES = 2;
    protected final AuthenticationManager authManager;
    private final String authenticationType;
    private Request<?> request;
    private final String requesterSwid;
    private boolean requiresSecureScope;
    private final ArrayList<Integer> statusCodes;
    private boolean stopRetry;

    public AuthenticationInterceptor(AuthenticationManager authenticationManager, String str, String str2) {
        this(authenticationManager, str, str2, Collections.EMPTY_LIST);
    }

    public AuthenticationInterceptor(AuthenticationManager authenticationManager, String str, String str2, List<Integer> list) {
        ArrayList<Integer> arrayListNewArrayList = Lists.newArrayList(new Integer[]{401, 403});
        this.statusCodes = arrayListNewArrayList;
        this.authenticationType = str;
        this.requesterSwid = str2;
        this.authManager = authenticationManager;
        if (list == null || list.size() <= 0) {
            return;
        }
        arrayListNewArrayList.removeAll(list);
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
            DLog.w(e, "AuthenticationFailure while fetching token", new Object[0]);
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
                DLog.w(e, "Trying to get the authToken type %s", new Object[]{str});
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
            if ("com.disney.android.guest".equals(this.authenticationType)) {
                this.requiresSecureScope = true;
            } else {
                this.authManager.invalidateAuthToken("com.disney.android.public");
            }
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int i) {
        return this.statusCodes.contains(Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return !this.stopRetry && this.request.getRetryCount() < 2;
    }
}
