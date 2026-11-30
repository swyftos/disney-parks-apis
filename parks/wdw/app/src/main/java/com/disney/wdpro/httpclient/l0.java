package com.disney.wdpro.httpclient;

import com.disney.wdpro.android.mdx.application.di.c5;

/* JADX INFO: loaded from: classes3.dex */
public class l0 implements v {
    private final c5 mdxConfig;

    public l0(c5 c5Var) {
        this.mdxConfig = c5Var;
    }

    @Override // com.disney.wdpro.httpclient.f0
    public void intercept(e0<?> e0Var) throws u {
    }

    @Override // com.disney.wdpro.httpclient.f0
    public boolean interceptResponse(int i) {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.f0
    public boolean shouldRetryRequest() {
        return false;
    }

    @Override // com.disney.wdpro.httpclient.d0
    public void intercept(c0<?> c0Var) {
        if (this.mdxConfig.q0()) {
            c0Var.k("X-PREREL-ITINERARY-WEBAPI", Boolean.TRUE.toString());
        }
        if (this.mdxConfig.r0()) {
            c0Var.k("X-PREREL-ROOMCHECKIN-WEBAPI", Boolean.TRUE.toString());
        }
        if (this.mdxConfig.o0()) {
            c0Var.k("X-PREREL-DINE-WEBAPI", Boolean.TRUE.toString());
        }
        if (this.mdxConfig.p0()) {
            c0Var.k("X-PREREL-FOLIO-WEBAPI", Boolean.TRUE.toString());
        }
    }
}
