package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChoosePartyGeneralAnalyticsHelper_Factory implements e<OrionChoosePartyGeneralAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private OrionChoosePartyGeneralAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static OrionChoosePartyGeneralAnalyticsHelper_Factory create(j<k> jVar) {
        return new OrionChoosePartyGeneralAnalyticsHelper_Factory(jVar);
    }

    public static OrionChoosePartyGeneralAnalyticsHelper newInstance(k kVar) {
        return new OrionChoosePartyGeneralAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChoosePartyGeneralAnalyticsHelper m675get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
