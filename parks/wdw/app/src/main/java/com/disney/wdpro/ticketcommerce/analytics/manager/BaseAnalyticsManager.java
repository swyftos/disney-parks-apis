package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.k;

/* JADX INFO: loaded from: classes28.dex */
public class BaseAnalyticsManager {
    protected k analyticsHelper;
    protected String callingPageName;
    protected String pageStem;

    public BaseAnalyticsManager(k kVar, String str, String str2) {
        this.analyticsHelper = kVar;
        this.pageStem = str;
        this.callingPageName = str2;
    }

    public String getCallingPageName() {
        return this.callingPageName;
    }

    public String getPageStem() {
        return this.pageStem;
    }
}
