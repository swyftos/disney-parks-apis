package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeNumberOfDaysAnalyticsManager extends ModsAnalyticsManager {
    private static final String TAG = "ChangeNumberOfDaysAnalyticsManager";

    public ChangeNumberOfDaysAnalyticsManager(boolean z, k kVar) {
        super(kVar, z ? TrackStates.NUMBER_OF_DAYS_UPGRADE_STEM : TrackStates.NUMBER_OF_DAYS_STEM, TAG);
    }

    public void trackActionCheckout(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getCurrentProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getEntitlementsForNumberOfDays(z, eligibleProduct, eligibleProduct2)).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2));
        this.analyticsHelper.b(TrackActions.CHECKOUT, iVar.f());
    }

    public void trackSelectNumberOfDaysAction(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2, int i) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getTicketDaysEntry(i)).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.b(TrackActions.SELECT_NUMBER_OF_DAYS, iVar.f());
    }

    public void trackState(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2, boolean z3) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.getChangeNumberOfDaysEntitlements(z, eligibleProduct, eligibleProduct2)).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getModViewType(z3));
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
