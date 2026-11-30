package com.disney.wdpro.dinecheckin.analytics;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes36.dex */
public final class MixedAnalyticsHelperImpl_Factory implements jm0.e<MixedAnalyticsHelperImpl> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<CheckInAnalyticsHelper> checkInAnalyticsHelperProvider;
    private final jm0.j<CheckInEventHelper> checkInEventHelperProvider;
    private final jm0.j<WalkUpAnalyticsHelper> walkUpAnalyticsHelperProvider;

    private MixedAnalyticsHelperImpl_Factory(jm0.j<CheckInAnalyticsHelper> jVar, jm0.j<WalkUpAnalyticsHelper> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<CheckInEventHelper> jVar4, jm0.j<AuthenticationManager> jVar5) {
        this.checkInAnalyticsHelperProvider = jVar;
        this.walkUpAnalyticsHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.checkInEventHelperProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
    }

    public static MixedAnalyticsHelperImpl_Factory create(jm0.j<CheckInAnalyticsHelper> jVar, jm0.j<WalkUpAnalyticsHelper> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<CheckInEventHelper> jVar4, jm0.j<AuthenticationManager> jVar5) {
        return new MixedAnalyticsHelperImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MixedAnalyticsHelperImpl newInstance(CheckInAnalyticsHelper checkInAnalyticsHelper, WalkUpAnalyticsHelper walkUpAnalyticsHelper, com.disney.wdpro.analytics.k kVar, CheckInEventHelper checkInEventHelper, AuthenticationManager authenticationManager) {
        return new MixedAnalyticsHelperImpl(checkInAnalyticsHelper, walkUpAnalyticsHelper, kVar, checkInEventHelper, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MixedAnalyticsHelperImpl m2get() {
        return newInstance((CheckInAnalyticsHelper) this.checkInAnalyticsHelperProvider.get(), (WalkUpAnalyticsHelper) this.walkUpAnalyticsHelperProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (CheckInEventHelper) this.checkInEventHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
