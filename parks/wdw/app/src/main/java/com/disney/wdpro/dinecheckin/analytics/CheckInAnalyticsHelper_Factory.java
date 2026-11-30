package com.disney.wdpro.dinecheckin.analytics;

/* JADX INFO: loaded from: classes36.dex */
public final class CheckInAnalyticsHelper_Factory implements jm0.e<CheckInAnalyticsHelper> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private CheckInAnalyticsHelper_Factory(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static CheckInAnalyticsHelper_Factory create(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2) {
        return new CheckInAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static CheckInAnalyticsHelper newInstance(com.disney.wdpro.analytics.k kVar, com.disney.wdpro.commons.x xVar) {
        return new CheckInAnalyticsHelper(kVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInAnalyticsHelper m0get() {
        return newInstance((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
