package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChoosePartyEligibilityAnalyticsHelper_Factory implements e<OrionChoosePartyEligibilityAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private OrionChoosePartyEligibilityAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static OrionChoosePartyEligibilityAnalyticsHelper_Factory create(j<k> jVar) {
        return new OrionChoosePartyEligibilityAnalyticsHelper_Factory(jVar);
    }

    public static OrionChoosePartyEligibilityAnalyticsHelper newInstance(k kVar) {
        return new OrionChoosePartyEligibilityAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChoosePartyEligibilityAnalyticsHelper m674get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
