package com.disney.wdpro.dinecheckin.analytics;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInAnalyticsHelper_Factory implements tk0.e<CheckInAnalyticsHelper> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private CheckInAnalyticsHelper_Factory(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static CheckInAnalyticsHelper_Factory create(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2) {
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
