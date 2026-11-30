package com.disney.wdpro.profile_ui.manager;

import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class AffiliationsAnalyticsManagerImpl_Factory implements dl0.e<AffiliationsAnalyticsManagerImpl> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<ProfileManagerAsyncApiCalls> profileManagerAsyncApiCallsProvider;

    private AffiliationsAnalyticsManagerImpl_Factory(j<ProfileManagerAsyncApiCalls> jVar, j<qm.j> jVar2) {
        this.profileManagerAsyncApiCallsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static AffiliationsAnalyticsManagerImpl_Factory create(j<ProfileManagerAsyncApiCalls> jVar, j<qm.j> jVar2) {
        return new AffiliationsAnalyticsManagerImpl_Factory(jVar, jVar2);
    }

    public static AffiliationsAnalyticsManagerImpl newInstance(ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, qm.j jVar) {
        return new AffiliationsAnalyticsManagerImpl(profileManagerAsyncApiCalls, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationsAnalyticsManagerImpl m45get() {
        return newInstance((ProfileManagerAsyncApiCalls) this.profileManagerAsyncApiCallsProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
