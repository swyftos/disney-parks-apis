package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.f;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class AnalyticsManager {
    protected k analyticsHelper;
    protected String callingPageName;
    protected String pageStem;

    public AnalyticsManager(k kVar, f fVar) {
        this(kVar, fVar.getAnalyticsPageName(), fVar.getClass().getSimpleName());
    }

    public String getCallingPageName() {
        return this.callingPageName;
    }

    public String getPageStem() {
        return this.pageStem;
    }

    public AnalyticsManager(k kVar, String str, String str2) {
        this.analyticsHelper = kVar;
        this.pageStem = str;
        this.callingPageName = str2;
    }
}
