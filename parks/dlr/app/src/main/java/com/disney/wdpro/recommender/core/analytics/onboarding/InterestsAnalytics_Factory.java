package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class InterestsAnalytics_Factory implements e<InterestsAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<x> timeProvider;

    private InterestsAnalytics_Factory(j<x> jVar, j<k> jVar2, j<DestinationCode> jVar3) {
        this.timeProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.destinationCodeProvider = jVar3;
    }

    public static InterestsAnalytics_Factory create(j<x> jVar, j<k> jVar2, j<DestinationCode> jVar3) {
        return new InterestsAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static InterestsAnalytics newInstance(x xVar, k kVar, DestinationCode destinationCode) {
        return new InterestsAnalytics(xVar, kVar, destinationCode);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InterestsAnalytics m63get() {
        return newInstance((x) this.timeProvider.get(), (k) this.analyticsHelperProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
