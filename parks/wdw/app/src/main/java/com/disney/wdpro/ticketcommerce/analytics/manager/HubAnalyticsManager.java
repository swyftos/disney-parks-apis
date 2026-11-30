package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class HubAnalyticsManager extends ModsAnalyticsManager {
    private static final String TAG = "HubAnalyticsManager";

    public HubAnalyticsManager(String str, k kVar) {
        super(kVar, str, TAG);
    }

    public void trackActionChangePark(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        trackAction(TrackActions.PARK_SELECTION, z, eligibleProduct, eligibleProduct2, list, z2);
    }

    public void trackActionCheckout(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2) {
        i iVar = new i(false);
        if (list2 != null) {
            iVar.d(AnalyticsContextData.getHubProductStringFromPricingPerSku(z, eligibleProduct, eligibleProduct2, list, list2, z2));
        } else {
            iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2));
        }
        iVar.d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getEntitlements(z, eligibleProduct, eligibleProduct2));
        if (AnalyticsContextData.CATEGORY_TKT_MOD_REVIEW.equals(getLinkCategory().getValue())) {
            iVar.d(AnalyticsContextData.getLinkModType(AnalyticsContextData.MOD_TYPE_TICKET_SALES));
        } else {
            iVar.d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2));
        }
        this.analyticsHelper.b(TrackActions.CHECKOUT, iVar.f());
    }

    public void trackActionNumberOfDays(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        trackAction(TrackActions.NUMBER_OF_DAYS, z, eligibleProduct, eligibleProduct2, list, z2);
    }

    public void trackActionTicketType(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        trackAction(TrackActions.TICKET_TYPE, z, eligibleProduct, eligibleProduct2, list, z2);
    }

    public void trackActionUndoChanges(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        trackAction(TrackActions.UNDO_CHANGES, z, eligibleProduct, eligibleProduct2, list, z2);
    }

    public void trackActionValidTicketDates(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        trackAction(TrackActions.VALID_TICKET_DATES, z, eligibleProduct, eligibleProduct2, list, z2);
    }

    public void trackState(boolean z, int i, int i2, List<AgeGroupCount> list, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list2, List<PricingPerSku> list3, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        i iVar = new i(false);
        if (list3 != null) {
            z5 = z2;
            iVar.d(AnalyticsContextData.getHubProductStringFromPricingPerSku(z, eligibleProduct, eligibleProduct2, list2, list3, z5));
        } else {
            z5 = z2;
            iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list2, z5));
        }
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getPartySize(i)).d(AnalyticsContextData.getHubPartyMakeup(list)).d(AnalyticsContextData.getHubDaysLeft(i2)).d(AnalyticsContextData.getHubTicketExpired(z3)).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getTicketDaysEntry(eligibleProduct2.getNumberOfDays())).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z5)).d(AnalyticsContextData.getEntitlements(z, eligibleProduct, eligibleProduct2));
        if (z4) {
            iVar.d(AnalyticsContextData.getModLocation(eligibleProduct2.getPark()));
        }
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }

    public void trackViewCalendarAction(String str, String str2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.c("link.category", TicketCommerceConstants.CHECK_RESERVATIONS);
        iVar.c(AnalyticsContextData.LINK_TYPE, "Content:" + str2);
        iVar.c(AnalyticsContextData.TEMPLATE_TYPE, AnalyticsContextData.VIEW_CALENDAR_TEMPLATE_TYPE_VALUE);
        iVar.c(AnalyticsContextData.ASSET_ID, "None");
        iVar.c(AnalyticsContextData.PAGE_DETAIL_NAME, AnalyticsContextData.PARK_AVAILABILITY_PAGE_DETAIL_NAME);
        iVar.d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.b(TrackActions.CHECK_RESERVATIONS_AVAILABILITY, iVar.f());
    }
}
