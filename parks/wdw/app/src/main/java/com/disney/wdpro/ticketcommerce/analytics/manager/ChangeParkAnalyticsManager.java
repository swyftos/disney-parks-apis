package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeParkAnalyticsManager extends ModsAnalyticsManager {
    private static final String TAG = "ChangeParkAnalyticsManager";

    public ChangeParkAnalyticsManager(k kVar) {
        super(kVar, TrackStates.PARK_STEM, TAG);
    }

    public void trackActionCheckout(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2, boolean z3) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getCurrentProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getModLocation(eligibleProduct2.getPark())).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2));
        this.analyticsHelper.b(z3 ? TrackActions.SUBMIT_CHANGES_ACTION : TrackActions.CHECKOUT, iVar.f());
    }

    public void trackMoreChangesAction(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2, boolean z3) {
        i iVar = new i(false);
        iVar.d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getCurrentProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(AnalyticsContextData.getEntitlements(z, eligibleProduct, eligibleProduct2)).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.b(z3 ? TrackActions.CANCEL_ACTION : TrackActions.MAKE_MORE_CHANGES, iVar.f());
    }

    public void trackParkSelection(String str, boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<ParkItem> list2, boolean z2, int i) {
        String strReplace = str.replace(" ", "").replace(TicketCommerceConstants.APOSTROPHE, "").replace(TicketCommerceConstants.SINGLE_QUOTE, "");
        String str2 = TrackActions.SELECT_PREFIX + strReplace;
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getCurrentProductString(z, eligibleProduct, eligibleProduct2, list, z2));
        iVar.d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getTicketDaysEntry(i)).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.getChangeParkEntitlements(z, eligibleProduct, eligibleProduct2)).d(AnalyticsContextData.getSingleProductList(strReplace)).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.b(str2, iVar.f());
    }

    public void trackState(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<ParkItem> list2, boolean z2, boolean z3) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.getChangeParkEntitlements(z, eligibleProduct, eligibleProduct2)).d(AnalyticsContextData.getAvailableParks(list2)).d(AnalyticsContextData.getModViewType(z3)).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
