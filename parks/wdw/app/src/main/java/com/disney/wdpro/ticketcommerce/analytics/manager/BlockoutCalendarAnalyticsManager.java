package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;

/* JADX INFO: loaded from: classes28.dex */
public class BlockoutCalendarAnalyticsManager extends BaseAnalyticsManager {
    public BlockoutCalendarAnalyticsManager(k kVar, String str, String str2) {
        super(kVar, str, str2);
    }

    public void trackBlockoutDatesState() {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
