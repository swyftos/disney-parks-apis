package com.disney.wdpro.dinecheckin.analytics;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class MixedAnalyticsHelperImpl_Factory implements tk0.e<MixedAnalyticsHelperImpl> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<CheckInAnalyticsHelper> checkInAnalyticsHelperProvider;
    private final tk0.j<CheckInEventHelper> checkInEventHelperProvider;
    private final tk0.j<WalkUpAnalyticsHelper> walkUpAnalyticsHelperProvider;

    private MixedAnalyticsHelperImpl_Factory(tk0.j<CheckInAnalyticsHelper> jVar, tk0.j<WalkUpAnalyticsHelper> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<CheckInEventHelper> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5) {
        this.checkInAnalyticsHelperProvider = jVar;
        this.walkUpAnalyticsHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.checkInEventHelperProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
    }

    public static MixedAnalyticsHelperImpl_Factory create(tk0.j<CheckInAnalyticsHelper> jVar, tk0.j<WalkUpAnalyticsHelper> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<CheckInEventHelper> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5) {
        return new MixedAnalyticsHelperImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MixedAnalyticsHelperImpl newInstance(CheckInAnalyticsHelper checkInAnalyticsHelper, WalkUpAnalyticsHelper walkUpAnalyticsHelper, com.disney.wdpro.analytics.k kVar, CheckInEventHelper checkInEventHelper, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new MixedAnalyticsHelperImpl(checkInAnalyticsHelper, walkUpAnalyticsHelper, kVar, checkInEventHelper, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MixedAnalyticsHelperImpl m2get() {
        return newInstance((CheckInAnalyticsHelper) this.checkInAnalyticsHelperProvider.get(), (WalkUpAnalyticsHelper) this.walkUpAnalyticsHelperProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (CheckInEventHelper) this.checkInEventHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
