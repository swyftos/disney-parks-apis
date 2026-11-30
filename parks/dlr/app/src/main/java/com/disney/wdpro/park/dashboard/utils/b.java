package com.disney.wdpro.park.dashboard.utils;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements tk0.e<a> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;

    private b(j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static b a(j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.httpclient.authentication.f fVar) {
        return new a(fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
