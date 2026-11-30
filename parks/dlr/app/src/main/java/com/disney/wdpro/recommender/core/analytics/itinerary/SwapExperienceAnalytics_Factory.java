package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class SwapExperienceAnalytics_Factory implements e<SwapExperienceAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;

    private SwapExperienceAnalytics_Factory(j<AnalyticsUtils> jVar, j<k> jVar2, j<DestinationCode> jVar3) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.destinationCodeProvider = jVar3;
    }

    public static SwapExperienceAnalytics_Factory create(j<AnalyticsUtils> jVar, j<k> jVar2, j<DestinationCode> jVar3) {
        return new SwapExperienceAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static SwapExperienceAnalytics newInstance(AnalyticsUtils analyticsUtils, k kVar, DestinationCode destinationCode) {
        return new SwapExperienceAnalytics(analyticsUtils, kVar, destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SwapExperienceAnalytics m54get() {
        return newInstance((AnalyticsUtils) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
