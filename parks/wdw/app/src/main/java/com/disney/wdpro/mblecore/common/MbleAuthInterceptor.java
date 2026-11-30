package com.disney.wdpro.mblecore.common;

import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.u;
import com.disney.wdpro.httpclient.v;
import com.google.common.primitives.g;
import java.io.IOException;

/* JADX INFO: loaded from: classes20.dex */
public abstract class MbleAuthInterceptor implements v {
    public abstract String getToken();

    public void intercept(e0<?> e0Var) throws u {
    }

    public /* bridge */ /* synthetic */ void interceptException(IOException iOException) {
        super/*com.disney.wdpro.httpclient.f0*/.interceptException(iOException);
    }

    public boolean interceptResponse(int i) {
        return g.c(new int[]{401, 403}).contains(Integer.valueOf(i));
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.u */
    public void intercept(c0<?> c0Var) throws u {
        if (getToken() == null) {
            throw new u("No Token provided.");
        }
        c0Var.k("Authorization", "BEARER " + getToken());
    }
}
