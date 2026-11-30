package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class EAExperiencesAnalytics_Factory implements e<EAExperiencesAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<x> timeProvider;

    private EAExperiencesAnalytics_Factory(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3, j<DestinationCode> jVar4) {
        this.timeProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.destinationCodeProvider = jVar4;
    }

    public static EAExperiencesAnalytics_Factory create(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3, j<DestinationCode> jVar4) {
        return new EAExperiencesAnalytics_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static EAExperiencesAnalytics newInstance(x xVar, AnalyticsUtils analyticsUtils, k kVar, DestinationCode destinationCode) {
        return new EAExperiencesAnalytics(xVar, analyticsUtils, kVar, destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EAExperiencesAnalytics m60get() {
        return newInstance((x) this.timeProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
