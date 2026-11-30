package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackActions;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationAnalyticsManager extends AnalyticsManager {
    public AffiliationAnalyticsManager(k kVar, String str, String str2) {
        super(kVar, str, str2);
    }

    public void trackState(String str, boolean z) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextDataConstants.AFFILIATIONS, str);
        if (z) {
            iVar.d(AnalyticsContextDataConstants.AP_CHAT_OPTION);
        }
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }

    public void trackUpdateProductAction(String str) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextDataConstants.LINK_CATEGORY_AP_UPGRADE);
        iVar.a(this.analyticsHelper.r());
        iVar.c(AnalyticsContextDataConstants.AFFILIATIONS, str);
        this.analyticsHelper.b(TrackActions.UPDATE_PRODUCTS_ACTION, iVar.f());
    }
}
