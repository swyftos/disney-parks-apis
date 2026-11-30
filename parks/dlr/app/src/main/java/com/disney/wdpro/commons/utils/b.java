package com.disney.wdpro.commons.utils;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private b(tk0.j<com.disney.wdpro.commons.n> jVar) {
        this.parkAppConfigurationProvider = jVar;
    }

    public static b a(tk0.j<com.disney.wdpro.commons.n> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.commons.n nVar) {
        return new a(nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
