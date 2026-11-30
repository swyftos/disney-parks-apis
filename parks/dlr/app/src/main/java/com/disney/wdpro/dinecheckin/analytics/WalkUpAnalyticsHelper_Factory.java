package com.disney.wdpro.dinecheckin.analytics;

import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpAnalyticsHelper_Factory implements tk0.e<WalkUpAnalyticsHelper> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<z> mealPeriodRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private WalkUpAnalyticsHelper_Factory(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<z> jVar2, tk0.j<com.disney.wdpro.commons.x> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.mealPeriodRepositoryProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static WalkUpAnalyticsHelper_Factory create(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<z> jVar2, tk0.j<com.disney.wdpro.commons.x> jVar3) {
        return new WalkUpAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static WalkUpAnalyticsHelper newInstance(com.disney.wdpro.analytics.k kVar, z zVar, com.disney.wdpro.commons.x xVar) {
        return new WalkUpAnalyticsHelper(kVar, zVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpAnalyticsHelper m4get() {
        return newInstance((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (z) this.mealPeriodRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
