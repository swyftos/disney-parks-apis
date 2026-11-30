package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesAnalyticsManager extends ModsAnalyticsManager {
    private static final String TAG = "ChangeDatesAnalyticsManager";

    public ChangeDatesAnalyticsManager(k kVar) {
        super(kVar, TrackStates.DATES_STEM, TAG);
    }

    private i createCategoryContextData() {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.LINK_CATEGORY_TICKET_SALES_CONFIGURE);
        return iVar;
    }

    public void trackActionCheckout(String str, boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductStringFromPricingPerSku(z, eligibleProduct, eligibleProduct2, list, list2, z2));
        iVar.d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.MOD_FLOW_NAME).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2));
        this.analyticsHelper.b(str, iVar.f());
    }

    public void trackImportantDetailsAction() {
        this.analyticsHelper.b(TrackActions.SEE_IMPORTANT_DETAILS_ACTION, createCategoryContextData().f());
    }

    public void trackNewDateRequiredState(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductStringFromPricingPerSku(z, eligibleProduct, eligibleProduct2, list, list2, z2)).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.d(TrackStates.NEW_DATE_REQUIRED_STEM, this.callingPageName, iVar.f());
    }

    public void trackSelectFlexibleDatesOption(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2, boolean z3) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductStringFromPricingPerSku(z, eligibleProduct, eligibleProduct2, list, list2, z2)).d(AnalyticsContextData.LINK_CATEGORY_MODS).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getFlexDatesOption(z3));
        this.analyticsHelper.b(TrackActions.SELECT_FLEXIBLE_DATES_OPTIONS, iVar.f());
    }

    public void trackState(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductStringFromPricingPerSku(z, eligibleProduct, eligibleProduct2, list, list2, z2)).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getLinkModType(z, eligibleProduct, eligibleProduct2, z2)).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }

    public void trackViewCalendarAction(String str, String str2) {
        i iVar = new i(false);
        iVar.c("link.category", TicketCommerceConstants.TICKET_MODS);
        iVar.c(AnalyticsContextData.LINK_TYPE, "Content:" + str2);
        iVar.c(AnalyticsContextData.TEMPLATE_TYPE, AnalyticsContextData.VIEW_CALENDAR_TEMPLATE_TYPE_VALUE);
        iVar.c(AnalyticsContextData.ASSET_ID, "None");
        iVar.c(AnalyticsContextData.PAGE_DETAIL_NAME, AnalyticsContextData.PARK_AVAILABILITY_PAGE_DETAIL_NAME);
        this.analyticsHelper.b(TrackActions.MODULE_CLICK_ACTION, iVar.f());
    }
}
