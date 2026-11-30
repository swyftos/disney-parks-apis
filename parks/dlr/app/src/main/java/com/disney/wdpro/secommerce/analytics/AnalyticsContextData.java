package com.disney.wdpro.secommerce.analytics;

import java.util.AbstractMap;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class AnalyticsContextData {
    public static final String AFFILIATIONS = "affiliations";
    public static final String ANALYTICS_CHAT_OPTION = "chat.option";
    public static final String BOOKING_DATE = "booking.date";
    public static final String BOOKING_PARTY_SIZE = "booking.partysize";
    public static final String BOOKING_WINDOW = "booking.window";
    public static final String CALENDAR_DATE = "cal.date";
    public static final String CALENDAR_WINDOW = "cal.window";
    private static final String FLOW_NAME_PROPERTY = "flow.name";
    private static final String GUEST_SWID_PROPERTY = "guest.swid";
    public static final String LINK_CATEGORY = "link.category";
    private static final int M_PURCHASE_DEFAULT = 1;
    private static final String M_PURCHASE_ID = "m.purchaseid";
    public static final String OCCASION = "occasion";
    public static final String PAGE_DETAIL_NAME = "page.detailname";
    private static final String PARTY_SIZE = "party.size";
    private static final String PRODUCT_STRING = "&&products";
    public static final String PROMO = "promo";
    private static final String SE_CHECKOUT_CONFIRMATION = "SpecialEvents%1s";
    private static final String SE_CONTINUE = "Continue";
    public static final String SE_DETAIL_PAGE_CONFIGURATION = "SpecialEventsConfiguration";
    public static final String SE_DETAIL_PAGE_LISTING = "SpecialEventsListing";
    private static final String SE_EVENT_CONFIGURATION = "SpecialEventConfigure%1s";
    public static final String SE_FLOW_NAME = "SpecialEvents";
    private static final String SE_LEARN_MORE = "LearnMore";
    private static final String SE_SEE_ADDITIONAL_PRICES = "SeeAdditionalPrices";
    private static final String SE_SEE_IMPORTANT_DETAILS = "SeeImportantDetails";
    private static final String TICKET_WAITING_ROOM = "Ticket_Waitingroom";
    private static final String TKT_SALES = "tktsales";
    public static final String WAITING_ROOM_STATE = "commerce/tktsales/specialevents/waitingroom";
    private static final String STORE = "store";
    private static final String CONSUMER = "Consumer";
    public static final AbstractMap.SimpleImmutableEntry<String, String> STORE_ENTRY = new AbstractMap.SimpleImmutableEntry<>(STORE, CONSUMER);
    private static final String M_PURCHASE = "m.purchase";
    public static final AbstractMap.SimpleImmutableEntry<String, Integer> LINK_M_PURCHASE = new AbstractMap.SimpleImmutableEntry<>(M_PURCHASE, 1);
    private static final String TKT_SALES_ADMISSIONS_OVERVIEW = "TktSalesLanding";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_ADMISSIONS_OVERVIEW = new AbstractMap.SimpleImmutableEntry<>("link.category", TKT_SALES_ADMISSIONS_OVERVIEW);
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_SPECIAL_EVENTS_FLOW = new AbstractMap.SimpleImmutableEntry<>("link.category", "SpecialEvents");
    public static final String SE_EVENTS_LIST = "SpecialEvent";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_SPECIAL_EVENTS_LIST = new AbstractMap.SimpleImmutableEntry<>("link.category", SE_EVENTS_LIST);
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_SEE_PRICES = new AbstractMap.SimpleImmutableEntry<>("link.category", "SeeAdditionalPrices");
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_LEARN_MORE = new AbstractMap.SimpleImmutableEntry<>("link.category", "LearnMore");
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_SEE_IMPORTANT_DETAILS = new AbstractMap.SimpleImmutableEntry<>("link.category", "SeeImportantDetails");
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_CONTINUE = new AbstractMap.SimpleImmutableEntry<>("link.category", "Continue");
    private static final String LIST = "s.list1";
    private static final String SE_DETAIL_PAGE_CTA_AVAILABLE = "DetailPageCTAAvail";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_DETAIL_PAGE_CTA_AVAILABLE = new AbstractMap.SimpleImmutableEntry<>(LIST, SE_DETAIL_PAGE_CTA_AVAILABLE);
    private static final String SE_DETAIL_PAGE_CTA_UNAVAILABLE = "DetailPageNotAvail";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_DETAIL_PAGE_CTA_UNAVAILABLE = new AbstractMap.SimpleImmutableEntry<>(LIST, SE_DETAIL_PAGE_CTA_UNAVAILABLE);
    private static final String SE_DETAIL_PAGE_CTA_CHECK = "DetailPageCTACheckAvail";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_DETAIL_PAGE_CTA_CHECK = new AbstractMap.SimpleImmutableEntry<>(LIST, SE_DETAIL_PAGE_CTA_CHECK);

    public static final AbstractMap.SimpleImmutableEntry<String, String> getAffiliations(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("affiliations", str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getBookingDate(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(BOOKING_DATE, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getBookingPartySize(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(BOOKING_PARTY_SIZE, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getBookingWindow(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(BOOKING_WINDOW, String.valueOf(i));
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getCalendarDateEntry(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(CALENDAR_DATE, str);
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getCalendarWindowEntry(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(CALENDAR_WINDOW, String.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getConfigureTicketOccasion(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(OCCASION, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getDetailPageName(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PAGE_DETAIL_NAME, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getGuestSwid(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(GUEST_SWID_PROPERTY, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getLinkCategoryCheckoutConfirmation(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("link.category", String.format(SE_CHECKOUT_CONFIRMATION, str));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getLinkCategoryConfigureTicket(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("link.category", String.format(SE_EVENT_CONFIGURATION, str));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getPartySize(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(PARTY_SIZE, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getProductString(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PRODUCT_STRING, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPromoEvent(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PROMO, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPurchaseId(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(M_PURCHASE_ID, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getWaitingRoomFlowName() {
        return new AbstractMap.SimpleImmutableEntry<>(FLOW_NAME_PROPERTY, TICKET_WAITING_ROOM);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getWaitingRoomStore() {
        return new AbstractMap.SimpleImmutableEntry<>(STORE, TKT_SALES);
    }
}
