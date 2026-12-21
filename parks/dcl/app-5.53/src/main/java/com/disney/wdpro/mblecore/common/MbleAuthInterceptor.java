package com.disney.wdpro.mblecore.common;

import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Interceptor;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.Response;
import com.google.common.primitives.Ints;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public abstract class MbleAuthInterceptor implements Interceptor {
    public abstract String getToken();

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response<?> response) throws InterceptException {
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request<?> request) throws InterceptException {
        if (getToken() == null) {
            throw new InterceptException("No Token provided.");
        }
        request.putHeader("Authorization", "BEARER " + getToken());
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int statusCode) {
        return Ints.asList(new int[]{401, 403}).contains(Integer.valueOf(statusCode));
    }
}
