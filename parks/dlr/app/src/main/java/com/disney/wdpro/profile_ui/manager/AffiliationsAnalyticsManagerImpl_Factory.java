package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AffiliationsAnalyticsManagerImpl_Factory implements tk0.e<AffiliationsAnalyticsManagerImpl> {
    private final j<k> analyticsHelperProvider;
    private final j<ProfileManagerAsyncApiCalls> profileManagerAsyncApiCallsProvider;

    private AffiliationsAnalyticsManagerImpl_Factory(j<ProfileManagerAsyncApiCalls> jVar, j<k> jVar2) {
        this.profileManagerAsyncApiCallsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static AffiliationsAnalyticsManagerImpl_Factory create(j<ProfileManagerAsyncApiCalls> jVar, j<k> jVar2) {
        return new AffiliationsAnalyticsManagerImpl_Factory(jVar, jVar2);
    }

    public static AffiliationsAnalyticsManagerImpl newInstance(ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, k kVar) {
        return new AffiliationsAnalyticsManagerImpl(profileManagerAsyncApiCalls, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationsAnalyticsManagerImpl m531get() {
        return newInstance((ProfileManagerAsyncApiCalls) this.profileManagerAsyncApiCallsProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
