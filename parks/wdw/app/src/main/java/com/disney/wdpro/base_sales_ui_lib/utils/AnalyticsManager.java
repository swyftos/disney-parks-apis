package com.disney.wdpro.base_sales_ui_lib.utils;

import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.s;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public abstract class AnalyticsManager {
    public abstract String getConfirmationNextAction();

    public abstract String getConfirmationState();

    public abstract String getOrderSummaryState();

    public abstract String getPurchaseAction();

    public abstract String getViewAndSignAgreementState();

    public Map<String, String> populateOrderSummaryTrackStateContext(SelectedTicketProducts selectedTicketProducts, List<TicketUpgradeEntitlement> list, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, String str) {
        s.e(ticketSalesAnalyticsHelper != null, "Analytics helper cannot be null.");
        int numberOfAdultTickets = selectedTicketProducts.getNumberOfAdultTickets();
        int numberOfChildTickets = selectedTicketProducts.getNumberOfChildTickets();
        int numberOfSeniorTickets = selectedTicketProducts.getNumberOfSeniorTickets();
        int numberOfAllAgesTickets = selectedTicketProducts.getNumberOfAllAgesTickets();
        Map<String, String> defaultContext = ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODUCT_STRING, TicketSalesAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE, TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_STORE);
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(selectedTicketProducts));
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PARTY_SIZE, String.valueOf(numberOfAdultTickets + numberOfChildTickets + numberOfSeniorTickets + numberOfAllAgesTickets));
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_EVENT_STRING, String.format(TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_EVENT_STRING, str));
        return defaultContext;
    }
}
