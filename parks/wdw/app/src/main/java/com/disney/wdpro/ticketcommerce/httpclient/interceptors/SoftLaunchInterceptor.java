package com.disney.wdpro.ticketcommerce.httpclient.interceptors;

import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.u;
import com.disney.wdpro.httpclient.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes28.dex */
public class SoftLaunchInterceptor implements v {
    private static final String SOFT_LAUNCH_HEADER_KEY = "X-Disney-Internal-PoolOverride-WDPROAPI";
    private static final String SOFT_LAUNCH_HEADER_VALUE = "YYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYY";

    public void intercept(e0<?> e0Var) throws u {
    }

    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.f0*/.interceptException(iOException);
    }

    public boolean interceptResponse(int i) {
        return false;
    }

    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super/*com.disney.wdpro.httpclient.f0*/.responseBodyEnd();
    }

    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super/*com.disney.wdpro.httpclient.f0*/.responseBodyStart();
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(c0<?> c0Var) {
        c0Var.k(SOFT_LAUNCH_HEADER_KEY, SOFT_LAUNCH_HEADER_VALUE);
    }
}
