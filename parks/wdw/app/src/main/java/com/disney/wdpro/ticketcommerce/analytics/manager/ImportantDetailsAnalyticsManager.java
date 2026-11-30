package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantDetailsAnalyticsManager extends BaseAnalyticsManager {
    public ImportantDetailsAnalyticsManager(k kVar, String str, String str2) {
        super(kVar, str, str2);
    }

    public void trackState() {
        this.analyticsHelper.i(this.pageStem, this.callingPageName, new Map.Entry[]{AnalyticsContextData.LINK_STORE_CONSUMER});
    }
}
