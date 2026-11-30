package com.disney.wdpro.facilityui.util;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements jm0.e<c0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private d0(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static d0 a(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new d0(jVar);
    }

    public static c0 c(com.disney.wdpro.analytics.k kVar) {
        return new c0(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
