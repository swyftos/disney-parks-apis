package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class WelcomeAnalytics_Factory implements e<WelcomeAnalytics> {
    private final j<k> analyticsHelperProvider;

    private WelcomeAnalytics_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static WelcomeAnalytics_Factory create(j<k> jVar) {
        return new WelcomeAnalytics_Factory(jVar);
    }

    public static WelcomeAnalytics newInstance(k kVar) {
        return new WelcomeAnalytics(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WelcomeAnalytics m70get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
