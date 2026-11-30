package com.disney.wdpro.facilityui.search;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<com.disney.wdpro.analytics.k> helperProvider;

    private i(tk0.j<com.disney.wdpro.analytics.k> jVar) {
        this.helperProvider = jVar;
    }

    public static i a(tk0.j<com.disney.wdpro.analytics.k> jVar) {
        return new i(jVar);
    }

    public static h c(com.disney.wdpro.analytics.k kVar) {
        return new h(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((com.disney.wdpro.analytics.k) this.helperProvider.get());
    }
}
