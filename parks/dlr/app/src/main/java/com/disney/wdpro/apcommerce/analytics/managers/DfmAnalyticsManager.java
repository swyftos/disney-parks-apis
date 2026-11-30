package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class DfmAnalyticsManager extends AnalyticsManager {
    public DfmAnalyticsManager(k kVar, String str, String str2) {
        super(kVar, str, str2);
    }

    public void trackState() {
        i iVar = new i(false);
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
