package com.disney.wdpro.mblecore.common;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Interceptor;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.Response;
import com.google.common.primitives.Ints;

/* JADX INFO: loaded from: classes4.dex */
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
        request.putHeader(AbstractCBLWebSocket.HEADER_AUTH, "BEARER " + getToken());
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int statusCode) {
        return Ints.asList(C4Constants.HttpError.AUTH_REQUIRED, C4Constants.HttpError.FORBIDDEN).contains(Integer.valueOf(statusCode));
    }
}
