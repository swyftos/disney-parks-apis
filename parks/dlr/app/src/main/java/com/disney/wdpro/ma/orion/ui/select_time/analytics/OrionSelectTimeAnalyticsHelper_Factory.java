package com.disney.wdpro.ma.orion.ui.select_time.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectTimeAnalyticsHelper_Factory implements e<OrionSelectTimeAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<OrionGenieOnboarding> orionGenieOnboardingProvider;
    private final j<x> timeProvider;

    private OrionSelectTimeAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2, j<x> jVar3, j<OrionGenieOnboarding> jVar4) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
        this.orionGenieOnboardingProvider = jVar4;
    }

    public static OrionSelectTimeAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2, j<x> jVar3, j<OrionGenieOnboarding> jVar4) {
        return new OrionSelectTimeAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionSelectTimeAnalyticsHelper newInstance(String str, k kVar, x xVar, OrionGenieOnboarding orionGenieOnboarding) {
        return new OrionSelectTimeAnalyticsHelper(str, kVar, xVar, orionGenieOnboarding);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectTimeAnalyticsHelper m942get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (OrionGenieOnboarding) this.orionGenieOnboardingProvider.get());
    }
}
