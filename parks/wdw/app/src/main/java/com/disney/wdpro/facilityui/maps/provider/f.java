package com.disney.wdpro.facilityui.maps.provider;

import oo.q;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<q> finderConfigurationRepositoryProvider;

    private f(jm0.j<q> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        this.finderConfigurationRepositoryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static f a(jm0.j<q> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(q qVar, com.disney.wdpro.analytics.k kVar) {
        return new e(qVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((q) this.finderConfigurationRepositoryProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
