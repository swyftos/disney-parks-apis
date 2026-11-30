package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;

/* JADX INFO: loaded from: classes28.dex */
public class InformationAnalyticsManager extends BaseAnalyticsManager {
    public InformationAnalyticsManager(k kVar, String str, String str2) {
        super(kVar, str, str2);
    }

    public void trackMagicMorningState() {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        this.analyticsHelper.d(TrackStates.MAGIC_MORNING_STEM, this.callingPageName, iVar.f());
    }

    public void trackTicketSalesPricingDetailsState() {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        this.analyticsHelper.d(TrackStates.PRICING_DETAILS_STEM, this.callingPageName, iVar.f());
    }
}
