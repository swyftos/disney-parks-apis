package com.disney.wdpro.ma.das.ui.booking.party_selection.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPartySelectionAnalyticsHelper_Factory implements e<DasPartySelectionAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasPartySelectionAnalyticsHelper_Factory(j<String> jVar, j<qm.j> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasPartySelectionAnalyticsHelper_Factory create(j<String> jVar, j<qm.j> jVar2) {
        return new DasPartySelectionAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasPartySelectionAnalyticsHelper newInstance(String str, qm.j jVar) {
        return new DasPartySelectionAnalyticsHelper(str, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartySelectionAnalyticsHelper m83get() {
        return newInstance((String) this.callingClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
