package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeTicketTypeAnalyticsManager extends ModsAnalyticsManager {
    private static final String TAG = "ChangeTicketTypeAnalyticsManager";

    public ChangeTicketTypeAnalyticsManager(boolean z, k kVar) {
        super(kVar, z ? TrackStates.TICKET_TYPE_UPGRADE_STEM : TrackStates.TICKET_TYPE_STEM, TAG);
    }

    public void trackActionCheckout(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<NoAgeGroupAddonItem> list2, boolean z2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getCurrentProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getEntitlements(z, eligibleProduct, eligibleProduct2)).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getSingleProductList(eligibleProduct2.getName()));
        this.analyticsHelper.b(TrackActions.CHECKOUT, iVar.f());
    }

    public void trackRadioAction(String str, boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<NoAgeGroupAddonItem> list2, boolean z2) {
        String strReplace = str.replace(" ", "");
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getCurrentProductString(z, eligibleProduct, eligibleProduct2, list, z2));
        iVar.d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getSingleProductList(eligibleProduct2.getName())).d(AnalyticsContextData.getTicketDaysEntry(eligibleProduct2.getNumberOfDays()));
        this.analyticsHelper.b(strReplace, iVar.f());
    }

    public void trackState(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<NoAgeGroupAddonItem> list2, boolean z2, boolean z3) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.getEntitlementsForNumberOfDays(z, eligibleProduct, eligibleProduct2)).d(AnalyticsContextData.getModViewType(z3)).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getAvailableTicketTypes(list2));
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
