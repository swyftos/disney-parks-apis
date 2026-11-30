package com.disney.wdpro.facilityui.maps.provider;

import yn.p;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<p> finderConfigurationRepositoryProvider;

    private f(tk0.j<p> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.finderConfigurationRepositoryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static f a(tk0.j<p> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(p pVar, com.disney.wdpro.analytics.k kVar) {
        return new e(pVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((p) this.finderConfigurationRepositoryProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
