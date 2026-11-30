package com.disney.wdpro.commons.monitor;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<d> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private e(tk0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static e a(tk0.j<com.disney.wdpro.analytics.k> jVar) {
        return new e(jVar);
    }

    public static d c(com.disney.wdpro.analytics.k kVar) {
        return new d(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
