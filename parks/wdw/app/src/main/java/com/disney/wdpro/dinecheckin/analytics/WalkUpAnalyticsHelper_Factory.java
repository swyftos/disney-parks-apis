package com.disney.wdpro.dinecheckin.analytics;

import oo.a0;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpAnalyticsHelper_Factory implements jm0.e<WalkUpAnalyticsHelper> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<a0> mealPeriodRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private WalkUpAnalyticsHelper_Factory(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<a0> jVar2, jm0.j<com.disney.wdpro.commons.x> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.mealPeriodRepositoryProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static WalkUpAnalyticsHelper_Factory create(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<a0> jVar2, jm0.j<com.disney.wdpro.commons.x> jVar3) {
        return new WalkUpAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static WalkUpAnalyticsHelper newInstance(com.disney.wdpro.analytics.k kVar, a0 a0Var, com.disney.wdpro.commons.x xVar) {
        return new WalkUpAnalyticsHelper(kVar, a0Var, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpAnalyticsHelper m4get() {
        return newInstance((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (a0) this.mealPeriodRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
