package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2EligibleExperiencesAnalyticsHelper_Factory implements e<OrionGeniePlusV2EligibleExperiencesAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private OrionGeniePlusV2EligibleExperiencesAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static OrionGeniePlusV2EligibleExperiencesAnalyticsHelper_Factory create(j<k> jVar) {
        return new OrionGeniePlusV2EligibleExperiencesAnalyticsHelper_Factory(jVar);
    }

    public static OrionGeniePlusV2EligibleExperiencesAnalyticsHelper newInstance(k kVar) {
        return new OrionGeniePlusV2EligibleExperiencesAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2EligibleExperiencesAnalyticsHelper m755get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
