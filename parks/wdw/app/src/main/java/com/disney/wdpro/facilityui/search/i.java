package com.disney.wdpro.facilityui.search;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<h> {
    private final jm0.j<com.disney.wdpro.analytics.k> helperProvider;

    private i(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.helperProvider = jVar;
    }

    public static i a(jm0.j<com.disney.wdpro.analytics.k> jVar) {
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
