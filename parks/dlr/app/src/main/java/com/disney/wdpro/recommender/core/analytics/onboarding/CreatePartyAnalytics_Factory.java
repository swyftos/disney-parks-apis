package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CreatePartyAnalytics_Factory implements e<CreatePartyAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<x> timeProvider;

    private CreatePartyAnalytics_Factory(j<k> jVar, j<n> jVar2, j<x> jVar3, j<AnalyticsUtils> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.timeProvider = jVar3;
        this.analyticsUtilsProvider = jVar4;
    }

    public static CreatePartyAnalytics_Factory create(j<k> jVar, j<n> jVar2, j<x> jVar3, j<AnalyticsUtils> jVar4) {
        return new CreatePartyAnalytics_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CreatePartyAnalytics newInstance(k kVar, n nVar, x xVar, AnalyticsUtils analyticsUtils) {
        return new CreatePartyAnalytics(kVar, nVar, xVar, analyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreatePartyAnalytics m57get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (x) this.timeProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
