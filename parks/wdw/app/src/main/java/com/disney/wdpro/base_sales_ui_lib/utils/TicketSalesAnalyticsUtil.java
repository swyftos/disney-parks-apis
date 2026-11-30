package com.disney.wdpro.base_sales_ui_lib.utils;

import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.ticket_sales_base_lib.ResponseEvent;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.p;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public final class TicketSalesAnalyticsUtil {
    private TicketSalesAnalyticsUtil() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static void addEventDataToContext(Map<String, String> map, ResponseEvent responseEvent) {
        i0 throwable = responseEvent.getThrowable();
        if (throwable == null || !(throwable instanceof i0)) {
            return;
        }
        map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_ERROR_STATUS_CODE, String.valueOf(throwable.getStatusCode()));
    }

    public static void addResidentOfferAnalyticsContextDataForConfirmationAndPurchaseActions(Map<String, String> map, SelectedTicketProducts selectedTicketProducts) {
        map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODUCT_STRING, getAnalyticsProductString(selectedTicketProducts));
        map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_CARTOPEN, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT);
        map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_CARTADD, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT);
        map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_CHECKOUT, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT);
        map.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_STORE, TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_STORE);
    }

    private static StringBuilder formatProduct(StringBuilder sb, int i, p<Price> pVar, p<String> pVar2) {
        if (i > 0) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(String.format(TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_PRODUCT_STRING, pVar2.h(), Integer.valueOf(i), pVar.d() ? pVar.c().getValue() : null));
        }
        return sb;
    }

    public static String getAnalyticsDefaultProductString(int i) {
        return String.format(TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_PRODUCT_STRING, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODUCT_ATS_DEFAULT, Integer.valueOf(i), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODUCT_PRICE_DEFAULT);
    }

    public static String getAnalyticsLinkCategory(SelectedTicketProducts selectedTicketProducts) {
        return selectedTicketProducts.getProductCategoryType().getAnalyticsLinkCategory();
    }

    public static String getAnalyticsPartyMakeUp(SelectedTicketProducts selectedTicketProducts) {
        return String.format(TicketSalesAnalyticsConstants.TICKET_SALES_VALUE_PARTY_MAKEUP, Integer.valueOf(selectedTicketProducts.getNumberOfAdultTickets() + selectedTicketProducts.getNumberOfAllAgesTickets()), Integer.valueOf(selectedTicketProducts.getNumberOfChildTickets()));
    }

    public static String getAnalyticsProductString(SelectedTicketProducts selectedTicketProducts) {
        StringBuilder sb = new StringBuilder();
        formatProduct(sb, selectedTicketProducts.getNumberOfAllAgesTickets(), selectedTicketProducts.getAllAgesCombinedSubtotal(), selectedTicketProducts.getAllAgesATSCode());
        formatProduct(sb, selectedTicketProducts.getNumberOfAdultTickets(), selectedTicketProducts.getAdultCombinedSubtotal(), selectedTicketProducts.getAdultATSCode());
        formatProduct(sb, selectedTicketProducts.getNumberOfChildTickets(), selectedTicketProducts.getChildCombinedSubtotal(), selectedTicketProducts.getChildATSCode());
        formatProduct(sb, selectedTicketProducts.getNumberOfSeniorTickets(), selectedTicketProducts.getSeniorCombinedSubtotal(), selectedTicketProducts.getSeniorATSCode());
        return sb.toString();
    }

    public static String getAnalyticsProductStringWithEvar36(SelectedTicketProducts selectedTicketProducts) {
        StringBuilder product = formatProduct(new StringBuilder(), selectedTicketProducts.getNumberOfAllAgesTickets(), selectedTicketProducts.getCombinedTotal(), selectedTicketProducts.getAllAgesATSCode());
        product.append(String.format(TicketSalesAnalyticsConstants.TICKET_SALES_EVAR_PRODUCT_STRING, ((DisplayNames.TicketTitle) ((DisplayNames) selectedTicketProducts.getTicketDisplayNames().c()).getTicketTitle().c()).getTitle(DisplayNameMap.Type.PLAIN_TEXT).replace(",", TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE)));
        return product.toString();
    }
}
