package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;

    private b(tk0.j<com.disney.wdpro.analytics.o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static b a(tk0.j<com.disney.wdpro.analytics.o> jVar) {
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
