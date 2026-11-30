package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackActions;
import com.disney.wdpro.commons.f;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class BlockoutCalendarAnalyticsManager extends AnalyticsManager {
    private static final String PRODUCT_TYPE = "Product Type:";

    public BlockoutCalendarAnalyticsManager(k kVar, f fVar) {
        super(kVar, fVar);
    }

    public void trackFilterAction(String str) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextDataConstants.FILTER_KEY, PRODUCT_TYPE + str);
        iVar.d(AnalyticsContextDataConstants.BLOCKOUT_CALENDAR_LINK_CATEGORY);
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.b(TrackActions.BLOCKOUT_FILTER_ACTION, iVar.f());
    }
}
