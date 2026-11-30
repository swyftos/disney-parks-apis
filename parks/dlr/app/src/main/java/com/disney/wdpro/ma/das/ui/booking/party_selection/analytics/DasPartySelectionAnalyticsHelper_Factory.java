package com.disney.wdpro.ma.das.ui.booking.party_selection.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasPartySelectionAnalyticsHelper_Factory implements e<DasPartySelectionAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasPartySelectionAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasPartySelectionAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new DasPartySelectionAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasPartySelectionAnalyticsHelper newInstance(String str, k kVar) {
        return new DasPartySelectionAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartySelectionAnalyticsHelper m45get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
