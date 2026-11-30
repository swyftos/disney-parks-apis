package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;

    private b(jm0.j<com.disney.wdpro.analytics.o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static b a(jm0.j<com.disney.wdpro.analytics.o> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.analytics.o oVar) {
        return new a(oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
