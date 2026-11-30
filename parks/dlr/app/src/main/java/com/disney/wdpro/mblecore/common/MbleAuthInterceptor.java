package com.disney.wdpro.mblecore.common;

import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.w;
import com.google.common.primitives.g;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public abstract class MbleAuthInterceptor implements w {
    public abstract String getToken();

    public void intercept(f0<?> f0Var) throws v {
    }

    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.g0*/.interceptException(iOException);
    }

    public boolean interceptResponse(int i) {
        return g.c(new int[]{401, 403}).contains(Integer.valueOf(i));
    }

    public /* bridge */ /* synthetic */ void responseBodyEnd() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyEnd();
    }

    public /* bridge */ /* synthetic */ void responseBodyStart() {
        super/*com.disney.wdpro.httpclient.g0*/.responseBodyStart();
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.v */
    public void intercept(d0<?> d0Var) throws v {
        if (getToken() == null) {
            throw new v("No Token provided.");
        }
        d0Var.k("Authorization", "BEARER " + getToken());
    }
}
