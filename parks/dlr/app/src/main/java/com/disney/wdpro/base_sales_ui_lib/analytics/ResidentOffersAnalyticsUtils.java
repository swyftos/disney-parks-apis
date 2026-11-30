package com.disney.wdpro.base_sales_ui_lib.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesAboutFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesSpannableAboutFragment;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.utils.AnalyticsManager;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.utils.DateUtils;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ResidentOffersAnalyticsUtils {
    private ResidentOffersAnalyticsUtils() {
    }

    public static void addConfirmationScreenContextAnalytics(Map<String, String> map, ResidentOfferManager residentOfferManager) {
        map.put("affiliation", residentOfferManager.getUserAffiliationIdList().toString());
        Calendar selectedDate = residentOfferManager.getSelectedDate();
        if (selectedDate != null) {
            map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_CAL_DATE, new x(selectedDate.getTimeZone(), Locale.US).y().format(selectedDate.getTime()));
            map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_CAL_WINDOW, String.valueOf(DateUtils.subtractDays(selectedDate, Calendar.getInstance(selectedDate.getTimeZone()))));
            map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_CAL_DATE, selectedDate.toString());
        }
    }

    public static void sendAnalyticsPickAnOffer(k kVar, String str, String str2) {
        Map mapR = kVar.r();
        mapR.put("link.category", str);
        mapR.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_OFFER, str2);
        kVar.b(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_OFFER, mapR);
    }

    public static void sendAnalyticsTrackStateForOffersViewDetails(TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, String str, String str2) {
        Map<String, String> defaultContext = ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("affiliation", str);
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_OFFER, str2);
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE, TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_STORE);
        ticketSalesAnalyticsHelper.trackStateWithSTEM(TicketSalesAnalyticsConstants.TICKET_SALES_OFFER_DETAILS_STATE_SELECTION, TicketSalesSpannableAboutFragment.class.getSimpleName(), defaultContext);
    }

    public static void sendAnalyticsViewOfferDetails(k kVar, String str) {
        Map mapR = kVar.r();
        mapR.put("link.category", str);
        kVar.b(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_VIEW_DETAILS, mapR);
    }

    public static void trackActionBlockOutDates(TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, SelectedTicketProducts selectedTicketProducts, String str) {
        HashMap map = new HashMap();
        map.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(selectedTicketProducts));
        map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_OFFER, ((DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c()).getTitle(DisplayNameMap.Type.PLAIN_TEXT));
        ticketSalesAnalyticsHelper.trackAction(str, map);
    }

    public static void trackStateConfirmationScreen(Map<String, String> map, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, AnalyticsManager analyticsManager, String str, ResidentOfferManager residentOfferManager) {
        map.put(TicketSalesConstants.KEY_OFFER_TYPE, residentOfferManager.getSelectedOffer().getOfferId());
        ticketSalesAnalyticsHelper.trackStateWithSTEM(analyticsManager.getConfirmationState(), str, map);
    }

    public static void trackStateForBlockOutDates(TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, String str) {
        Map<String, String> defaultContext = ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE, TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_STORE);
        ticketSalesAnalyticsHelper.trackStateWithSTEM(str, TicketSalesAboutFragment.class.getSimpleName(), defaultContext);
    }
}
