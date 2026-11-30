package com.disney.wdpro.httpclient;

import android.content.Context;
import android.net.ConnectivityManager;
import javax.inject.Inject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ConnectivityInterceptor implements Interceptor {
    private final Context context;

    public static class NoConnectionException extends InterceptException {
        private static final long serialVersionUID = 1;
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response<?> response) throws InterceptException {
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int i) {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return false;
    }

    @Inject
    public ConnectivityInterceptor(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request<?> request) throws InterceptException {
        if (!isOnline()) {
            throw new NoConnectionException();
        }
    }

    public boolean isOnline() {
        return ((ConnectivityManager) this.context.getSystemService("connectivity")).getActiveNetworkInfo() != null;
    }
}
