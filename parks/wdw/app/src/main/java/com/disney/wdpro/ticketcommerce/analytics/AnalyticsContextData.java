package com.disney.wdpro.ticketcommerce.analytics;

import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import com.disney.wdpro.ticketcommerce.ui.model.OptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.model.UpgradeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes28.dex */
public final class AnalyticsContextData {
    private static final String ADULTS_MAKEUP = "A:";
    public static final String AFFILIATIONS = "affiliations";
    private static final String ALERT_MESSAGE = "alert.message";
    private static final String ALERT_TITLE = "alert.title";
    public static final String ASSET_ID = "assetid";
    public static final String AVAIL = "Avail";
    public static final String CALENDAR_DATE = "cal.date";
    public static final String CALENDAR_WINDOW = "cal.window";
    public static final String CALENDAR_WINDOW_MOD = "cal.window.mod";
    public static final String CATEGORY_TKT_MOD_REVIEW = "TktModReview";
    public static final String CATEGORY_TKT_UPGRADE = "TktModUpgrd";
    private static final String CHANGED_NUMBER_OF_DAYS = "NumDays";
    private static final String CHANGED_VALID_TICKET_DATES = "Date";
    private static final String CHANGE_GUESTS = "Guests";
    private static final String CHANGE_PARK = "Park";
    public static final String CHANGE_PARK_CATEGORY_MOD = "TktModChangePark";
    private static final String CHANGE_TICKET_TYPE = "Adder";
    public static final String CHAT_OPTION = "chat.option";
    private static final String CHILD_MAKEUP = "C";
    public static final String CONFIGURE_TICKETS_PAGE_DETAIL_NAME = "ConfigureYourTickets";
    private static final String CONSUMER = "Consumer";
    public static final String CONTENT_BUTTON_TYPE = "Content";
    public static final String DATES_CATEGORY_MOD = "TktModChangeDate";
    private static final String DAYS_LEFT = "days.left";
    private static final String EMPTY_STRING = "";
    public static final String EVAR125 = "eVar125";
    public static final String EVAR136 = "eVar136";
    public static final String EVAR31 = "eVar31";
    public static final String EVAR33 = "eVar33";
    public static final String EVAR34 = "eVar34";
    public static final String EVAR36 = "eVar36";
    public static final String EVAR37 = "eVar37";
    public static final String EVAR79 = "eVar79";
    public static final String EVENT320 = "event320";
    public static final String EVENT321 = "event321";
    public static final String EVENT322 = "event322";
    public static final String EVENT323 = "event323";
    public static final String EVENT324 = "event324";
    private static final String FLEX_DATES_OPTION = "flexdate";
    private static final String FLEX_DATES_OPTION_SELECTED = "Selected";
    private static final String FLEX_DATES_OPTION_UNSELECTED = "Unselected";
    public static final String FRONT = "front";
    public static final String KEY_EVENTS = "&&events";
    public static final String LINK_CATEGORY = "link.category";
    public static final String LINK_TYPE = "link.type";
    private static final String LIST = "s.list1";
    private static final String MODS_CHANGES = ",Chg:";
    private static final String MODS_CHANGES_PREFIX = "Chg:";
    private static final String MOD_ENTITLEMENTS = "entitlements";
    private static final String MOD_LOCATION = "location";
    public static final String MOD_TYPE = "mod.type";
    public static final String MOD_TYPE_TICKET_SALES = "Ticket_Sales";
    private static final String NA_STRING = "NA";
    public static final String NONE_ASSET_ID = "None";
    public static final String NO_AVAIL = "NoAvail";
    private static final String NO_CALENDAR = "no_calendar";
    private static final String NUMBER_ONE = "1";
    public static final String NUM_DAYS_CATEGORY_MOD = "TktModNumberofDays";
    public static final String NUM_DAYS_CATEGORY_UPGRADE = "TktModUpgrdNumberofDays";
    public static final String OFFER = "offer";
    public static final String OTHER = "Other";
    public static final String PAGE_DETAIL_NAME = "page.detailname";
    public static final String PARK_AVAILABILITY_PAGE_DETAIL_NAME = "Park Availability Calendar";
    public static final String PARK_HOURS = "ParkHours";
    public static final String PARTY_MAKEUP = "party.makeup";
    public static final String PARTY_SELECT_CATEGORY_MOD = "TktModTicketsToChange";
    public static final String PARTY_SELECT_CATEGORY_UPGRADE = "TktModUpgrdTicketsToChange";
    public static final String PARTY_SIZE = "party.size";
    public static final String PRICE_MODULE_CHANGE_KEY = "pricechange";
    public static final String PRICE_MODULE_GUEST_SWID = "guest.swid";
    public static final String PRICE_MODULE_PAGE_DETAIL_NAME = "pricechange";
    private static final String PRODUCT_STRING = "&&products";
    private static final String PRODUCT_STRING_JOINER_COLON = ":";
    private static final String PRODUCT_STRING_JOINER_COMMA = ",";
    private static final String PRODUCT_STRING_JOINER_DOUBLE_SEMI_COLON = ";;";
    private static final String PRODUCT_STRING_JOINER_EQUAL = "=";
    private static final String PRODUCT_STRING_JOINER_SEMI_COLON = ";";
    private static final String PRODUCT_STRING_JOINER_TIX = "tix;:::";
    private static final String PRODUCT_STRING_JOINER_VERTICAL_BAR = "|";
    public static final String SEARCH_RESULTS = "search.results";
    public static final String STATUS_NO_PRICE_CHAGE = "NoPriceChange";
    public static final String STATUS_PRICE_CHAGE = "PriceChange";
    private static final String STORE = "store";
    public static final String TEMPLATE_TYPE = "templateType";
    private static final String TICKET_DAYS = "ticket.days";
    private static final String TICKET_EXPIRED = "ticket.expired";
    public static final int TICKET_EXPIRED_VALUE = 1;
    public static final int TICKET_NOT_EXPIRED_VALUE = 0;
    private static final String TICKET_SALES_LOCATION = "location";
    private static final String TICKET_SALES_NEW_FLOW = "Ticket_Sales";
    private static final String TICKET_SALES_SEARCH = "ticketsales.search";
    public static final String TICKET_TYPE = "ticket.type";
    public static final String TICKET_TYPE_CATEGORY_MOD = "TktModChangeTicketType";
    public static final String TICKET_TYPE_CATEGORY_UPGRADE = "TktModUpgrdChangeTicketType";
    private static final String TIX_MOD = "TixMod";
    private static final String TIX_MOD_UPGRD = "TixModUpgrd";
    public static final String VIEW_CALENDAR_TEMPLATE_TYPE_VALUE = "parkavailabilitycalendar_reopening";
    private static final String VIEW_TYPE = "view.type";
    public static final String VIEW_TYPE_OPEN = "Open";
    public static final String VIEW_TYPE_STOP_SALE = "StopSale";
    public static final String ZERO = "zero";
    private static DecimalFormat decimalFormat = new DecimalFormat("0.00");
    private static final String TICKET_SALES = "TicketSales";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_COMMERCE_SALES_CHAT = new AbstractMap.SimpleImmutableEntry<>("link.category", TICKET_SALES);
    public static final String TKT_SALES = "TktSales";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_COMMERCE = new AbstractMap.SimpleImmutableEntry<>("link.category", TKT_SALES);
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_STORE_CONSUMER = new AbstractMap.SimpleImmutableEntry<>("store", "Consumer");
    private static final String CATEGORY_TKT_SALES_CONFIGURE = "TktSalesConfigure";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_TICKET_SALES_CONFIGURE = new AbstractMap.SimpleImmutableEntry<>("link.category", CATEGORY_TKT_SALES_CONFIGURE);
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_TICKET_SALES_SEARCH = new AbstractMap.SimpleImmutableEntry<>("ticketsales.search", "1");
    private static final String CART_ADD = "cartadd";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CART_ADD = new AbstractMap.SimpleImmutableEntry<>(CART_ADD, "1");
    private static final String CART_OPEN = "cartopen";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CART_OPEN = new AbstractMap.SimpleImmutableEntry<>(CART_OPEN, "1");
    private static final String CHECKOUT = "checkout";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CHECKOUT = new AbstractMap.SimpleImmutableEntry<>(CHECKOUT, "1");
    private static final String FLOW_NAME = "flow.name";
    public static final AbstractMap.SimpleImmutableEntry<String, String> TICKET_SALES_FLOW_NAME = new AbstractMap.SimpleImmutableEntry<>(FLOW_NAME, "Ticket_Sales");
    private static final String TICKET_MOD = "Ticket_Mod";
    public static final AbstractMap.SimpleImmutableEntry<String, String> MOD_FLOW_NAME = new AbstractMap.SimpleImmutableEntry<>(FLOW_NAME, TICKET_MOD);
    public static final String PRICE_MODULE_ACCEPT_KEY = "Pricemodule.accept";
    public static final AbstractMap.SimpleImmutableEntry<String, String> PRICE_MODULE_ACCEPT = new AbstractMap.SimpleImmutableEntry<>(PRICE_MODULE_ACCEPT_KEY, "1");
    public static final String PRICE_MODULE_REMOVE_KEY = "Pricemodule.remove";
    public static final AbstractMap.SimpleImmutableEntry<String, String> PRICE_MODULE_REMOVE = new AbstractMap.SimpleImmutableEntry<>(PRICE_MODULE_REMOVE_KEY, "1");
    public static final String CATEGORY_TKT_MOD = "TktMod";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_CATEGORY_MODS = new AbstractMap.SimpleImmutableEntry<>("link.category", CATEGORY_TKT_MOD);
    private static final String MOD_START = "mod.start";
    public static final AbstractMap.SimpleImmutableEntry<String, String> MOD_START_PARTY_SELECT = new AbstractMap.SimpleImmutableEntry<>(MOD_START, "1");

    private AnalyticsContextData() {
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> buildPCMProductString(EligibleProduct eligibleProduct, ProductPricing productPricing, ProductPricing productPricing2, List<AgeGroupCount> list) {
        StringBuilder sb = new StringBuilder();
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(countPartySize(list));
        if (eligibleProduct != null && !eligibleProduct.getEntitlementMap().isEmpty()) {
            sb.append(PRODUCT_STRING_JOINER_TIX + eligibleProduct.getName());
            sb.append(";");
            sb.append(bigDecimalValueOf);
            sb.append(";");
            sb.append(decimalFormat.format(productPricing.getTotal()));
            sb.append(";");
            sb.append(getPCMProductStringEvents(productPricing, productPricing2, bigDecimalValueOf));
            sb.append(";");
            sb.append(getPCMProductStringEvars(eligibleProduct, productPricing, productPricing2, list));
        }
        return new AbstractMap.SimpleImmutableEntry<>("&&products", sb.toString());
    }

    public static String buildPartyMakeup(List<AgeGroupCount> list, boolean z) {
        int iIntValue = ((Integer) list.stream().filter(new Predicate() { // from class: g90.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AgeGroup.ADULT.equals(((AgeGroupCount) obj).getAgeGroup());
            }
        }).map(new Function() { // from class: g90.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((AgeGroupCount) obj).getCount());
            }
        }).findFirst().orElse(0)).intValue();
        int iIntValue2 = ((Integer) list.stream().filter(new Predicate() { // from class: g90.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AgeGroup.CHILD.equals(((AgeGroupCount) obj).getAgeGroup());
            }
        }).map(new Function() { // from class: g90.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((AgeGroupCount) obj).getCount());
            }
        }).findFirst().orElse(0)).intValue();
        int iIntValue3 = ((Integer) list.stream().filter(new Predicate() { // from class: g90.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AgeGroup.ALL_AGES.equals(((AgeGroupCount) obj).getAgeGroup());
            }
        }).map(new Function() { // from class: g90.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((AgeGroupCount) obj).getCount());
            }
        }).findFirst().orElse(0)).intValue();
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(iIntValue + iIntValue2 + iIntValue3);
            sb.append(PRODUCT_STRING_JOINER_COLON);
        }
        sb.append(iIntValue);
        sb.append("A");
        sb.append(PRODUCT_STRING_JOINER_COLON);
        sb.append(iIntValue2);
        sb.append(CHILD_MAKEUP);
        sb.append(PRODUCT_STRING_JOINER_COLON);
        sb.append(iIntValue3);
        sb.append("I");
        sb.append(PRODUCT_STRING_JOINER_COLON);
        sb.append("0S");
        return sb.toString();
    }

    private static String buildProductString(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2, boolean z3, boolean z4) {
        StringBuilder sb = new StringBuilder();
        if (eligibleProduct2 == null || eligibleProduct2.getEntitlementMap().isEmpty()) {
            return sb.toString();
        }
        Iterator<Map.Entry<String, List<String>>> it = getVisualIdsGroupedByProductInstance(eligibleProduct2.getEntitlementMap()).entrySet().iterator();
        while (it.hasNext()) {
            sb.append(getProductStringBasics(eligibleProduct2, list, it.next(), list2, sb.toString().isEmpty(), z3));
            if (z4) {
                sb.append(getEvar36(eligibleProduct2));
            } else {
                sb.append(getEvar36(eligibleProduct));
            }
            sb.append(getEvar37(z, eligibleProduct, eligibleProduct2, z2));
        }
        return sb.toString();
    }

    public static int countPartySize(List<AgeGroupCount> list) {
        return list.stream().mapToInt(new ToIntFunction() { // from class: g90.a
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((AgeGroupCount) obj).getCount();
            }
        }).sum();
    }

    private static TreeMap<String, BigDecimal> findSkuAndSubtotalByAgeGroup(Map<String, PartySelectItem> map, String str) {
        if (d.b(map)) {
            return null;
        }
        TreeMap<String, BigDecimal> treeMapZ = t1.z();
        for (Map.Entry<String, PartySelectItem> entry : map.entrySet()) {
            String key = entry.getKey();
            PartySelectItem value = entry.getValue();
            if (str.equalsIgnoreCase(value.getAgeGroup()) && value.getModificationPrice().d()) {
                treeMapZ.put(key, !y.b(((Pricing) value.getModificationPrice().c()).getSubtotal()) ? new BigDecimal(((Pricing) value.getModificationPrice().c()).getSubtotal()) : BigDecimal.ZERO);
                return treeMapZ;
            }
        }
        return null;
    }

    private static TreeMap<String, BigDecimal> findSkuAndSubtotalByAgeGroupForChangeDates(List<PricingPerSku> list, String str) {
        if (d.a(list)) {
            return null;
        }
        TreeMap<String, BigDecimal> treeMapZ = t1.z();
        for (PricingPerSku pricingPerSku : list) {
            String sku = pricingPerSku.getSku();
            if (str.equalsIgnoreCase(pricingPerSku.getAgeGroup()) && pricingPerSku.getPricing() != null) {
                treeMapZ.put(sku, pricingPerSku.getPricing().getSubtotal() != null ? pricingPerSku.getPricing().getSubtotal() : BigDecimal.ZERO);
                return treeMapZ;
            }
        }
        return null;
    }

    private static String formatChangeNumberOfDaysEntitlements(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? TIX_MOD_UPGRD : TIX_MOD);
        sb.append(':');
        sb.append(eligibleProduct.getNumberOfDays());
        sb.append(':');
        sb.append(eligibleProduct2.getNumberOfDays());
        return sb.toString();
    }

    private static String formatChangeParkEntitlements(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        StringBuilder sb = new StringBuilder();
        String park = eligibleProduct.getPark();
        if (y.b(park)) {
            park = NA_STRING;
        }
        sb.append(z ? TIX_MOD_UPGRD : TIX_MOD);
        sb.append(':');
        sb.append(park);
        sb.append(':');
        sb.append(eligibleProduct2.getPark());
        return sb.toString();
    }

    private static String formatEntitlements(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? TIX_MOD_UPGRD : TIX_MOD);
        sb.append(PRODUCT_STRING_JOINER_COLON);
        sb.append(eligibleProduct.getProductInstanceId());
        sb.append(PRODUCT_STRING_JOINER_COLON);
        sb.append(eligibleProduct2.getProductInstanceId());
        return sb.toString();
    }

    private static String formatEntitlementsForNumberOfDays(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? TIX_MOD_UPGRD : TIX_MOD);
        sb.append(PRODUCT_STRING_JOINER_COLON);
        sb.append(eligibleProduct.getNumberOfDays());
        sb.append(PRODUCT_STRING_JOINER_COLON);
        sb.append(eligibleProduct2.getNumberOfDays());
        return sb.toString();
    }

    private static String formatModTypeChanges(boolean z, List<String> list) {
        StringBuilder sb = new StringBuilder();
        if (list.size() <= 0) {
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(z ? TIX_MOD_UPGRD : TIX_MOD);
        for (String str : list) {
            sb2.append(MODS_CHANGES);
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getAddOnsListEntry(List<OptionItem> list, List<UpgradeItem> list2) {
        String title = "";
        for (UpgradeItem upgradeItem : list2) {
            title = y.b(title) ? upgradeItem.getTitle() : title + "," + upgradeItem.getTitle();
        }
        for (OptionItem optionItem : list) {
            title = y.b(title) ? optionItem.getTitle() : title + "," + optionItem.getTitle();
        }
        return new AbstractMap.SimpleImmutableEntry<>("s.list1", title);
    }

    private static AgeGroup getAgeGroupFromVisualIds(List<AgeGroupCount> list, List<String> list2) {
        s.t(list2, "Visual Ids cannot be null");
        AgeGroup ageGroup = AgeGroup.ADULT;
        String str = list2.get(0);
        for (AgeGroupCount ageGroupCount : list) {
            if (ageGroupCount.getVisualIds().contains(str)) {
                return ageGroupCount.getAgeGroup();
            }
        }
        return ageGroup;
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getAlertMessageEntry(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(ALERT_MESSAGE, str);
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getAlertTitleEntry(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(ALERT_TITLE, str);
    }

    public static String getAnalyticsTicketTypeLabelForProductAddOn(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "P":
                return TicketCommerceConstants.PARK_HOPPER_OPTION;
            case "T":
                return "1 Park Per Day";
            case "PHP":
                return "Park Hopper Plus Option";
            case "WPS":
                return "Water Park and Sports Option";
            default:
                return null;
        }
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getAvailableParks(List<ParkItem> list) {
        String park = "";
        for (ParkItem parkItem : list) {
            if (parkItem.isEligible()) {
                park = y.b(park) ? parkItem.getPark() : park + "," + parkItem.getPark();
            }
        }
        return new AbstractMap.SimpleImmutableEntry<>("s.list1", park);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getAvailableTicketTypes(List<NoAgeGroupAddonItem> list) {
        String title = "";
        for (NoAgeGroupAddonItem noAgeGroupAddonItem : list) {
            title = y.b(title) ? noAgeGroupAddonItem.getTitle() : title + "," + noAgeGroupAddonItem.getTitle();
        }
        return new AbstractMap.SimpleImmutableEntry<>("s.list1", title);
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getCalendarDateEntry(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("cal.date", str);
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getCalendarDateEntryNoCalendar() {
        return new AbstractMap.SimpleImmutableEntry<>("cal.date", NO_CALENDAR);
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getCalendarWindowEntry(int i) {
        return new AbstractMap.SimpleImmutableEntry<>("cal.window", String.valueOf(i));
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getCalendarWindowModEntry(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(CALENDAR_WINDOW_MOD, String.valueOf(i));
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getCalendarWindowNoCalendar() {
        return new AbstractMap.SimpleImmutableEntry<>("cal.window", NO_CALENDAR);
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getChangeNumberOfDaysEntitlements(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        return new AbstractMap.SimpleImmutableEntry<>("entitlements", formatChangeNumberOfDaysEntitlements(z, eligibleProduct, eligibleProduct2));
    }

    public static AbstractMap.SimpleImmutableEntry<String, String> getChangeParkEntitlements(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        return new AbstractMap.SimpleImmutableEntry<>("entitlements", formatChangeParkEntitlements(z, eligibleProduct, eligibleProduct2));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getCurrentProductString(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        return new AbstractMap.SimpleImmutableEntry<>("&&products", buildProductString(z, eligibleProduct, eligibleProduct2, list, null, z2, false, true));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getEntitlements(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        return new AbstractMap.SimpleImmutableEntry<>("entitlements", formatEntitlements(z, eligibleProduct, eligibleProduct2));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getEntitlementsForNumberOfDays(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2) {
        return new AbstractMap.SimpleImmutableEntry<>("entitlements", formatEntitlementsForNumberOfDays(z, eligibleProduct, eligibleProduct2));
    }

    private static String getEvar136(ProductPricing productPricing, ProductPricing productPricing2) {
        return "eVar136=" + (productPricing2.getTotal() != productPricing.getTotal() ? STATUS_PRICE_CHAGE : STATUS_NO_PRICE_CHAGE);
    }

    public static String getEvar36(EligibleProduct eligibleProduct) {
        return ";;eVar36=" + eligibleProduct.getAddOn().getName();
    }

    public static String getEvar37(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, boolean z2) {
        boolean zEquals = eligibleProduct2.getValidityStartDate().equals(eligibleProduct.getValidityStartDate());
        boolean z3 = false;
        boolean z4 = eligibleProduct2.getNumberOfDays() != eligibleProduct.getNumberOfDays();
        boolean zEquals2 = eligibleProduct2.getAddOn().getId().equals(eligibleProduct.getAddOn().getId());
        if (y.b(eligibleProduct.getPark()) ? !y.b(eligibleProduct2.getPark()) : !(y.b(eligibleProduct2.getPark()) || eligibleProduct.getPark().equals(eligibleProduct2.getPark()))) {
            z3 = true;
        }
        if (zEquals && !z4 && zEquals2 && !z3 && !z2) {
            return "";
        }
        return "|eVar37=" + getModTypeChanges(z, eligibleProduct, eligibleProduct2, z2);
    }

    private static String getFlexDates(boolean z) {
        return z ? FLEX_DATES_OPTION_SELECTED : FLEX_DATES_OPTION_UNSELECTED;
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getFlexDatesOption(boolean z) {
        return new AbstractMap.SimpleImmutableEntry<>(FLEX_DATES_OPTION, getFlexDates(z));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getHubDaysLeft(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(DAYS_LEFT, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getHubPartyMakeup(List<AgeGroupCount> list) {
        return new AbstractMap.SimpleImmutableEntry<>(PARTY_MAKEUP, getHubPartyMakeupMix(list));
    }

    private static String getHubPartyMakeupMix(List<AgeGroupCount> list) {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        int count2 = 0;
        for (AgeGroupCount ageGroupCount : list) {
            if (AgeGroup.ADULT.equals(ageGroupCount.getAgeGroup())) {
                count = ageGroupCount.getCount();
            } else if (AgeGroup.CHILD.equals(ageGroupCount.getAgeGroup())) {
                count2 = ageGroupCount.getCount();
            }
        }
        sb.append(count);
        sb.append(ADULTS_MAKEUP);
        sb.append(count2);
        sb.append(CHILD_MAKEUP);
        return sb.toString();
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getHubProductString(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        return new AbstractMap.SimpleImmutableEntry<>("&&products", buildProductString(z, eligibleProduct, eligibleProduct2, list, null, z2, false, false));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getHubProductStringFromPricingPerSku(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2) {
        return new AbstractMap.SimpleImmutableEntry<>("&&products", buildProductString(z, eligibleProduct, eligibleProduct2, list, list2, z2, true, false));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getHubTicketExpired(boolean z) {
        return new AbstractMap.SimpleImmutableEntry<>(TICKET_EXPIRED, Integer.valueOf(z ? 1 : 0));
    }

    public static int getInclusiveDaysBetween(Date date, Date date2) {
        if (date2 != null && !date.equals(date2)) {
            long calendarWindow = CalendarUtils.getCalendarWindow(date2, date);
            if (calendarWindow >= 0) {
                return ((int) calendarWindow) + 1;
            }
        }
        return 0;
    }

    public static String getLengthOfStay(EligibleProduct eligibleProduct) {
        return eligibleProduct.getNumberOfDays() + PRODUCT_STRING_JOINER_COLON + getInclusiveDaysBetween(eligibleProduct.getValidityStartDate(), eligibleProduct.getValidityEndDate());
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getLinkModType(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, boolean z2) {
        return new AbstractMap.SimpleImmutableEntry<>(MOD_TYPE, getModTypeChanges(z, eligibleProduct, eligibleProduct2, z2));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getModLocation(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("location", str);
    }

    public static String getModTypeChanges(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, boolean z2) {
        return formatModTypeChanges(z, getModTypeChangesList(z, eligibleProduct, eligibleProduct2, z2, false));
    }

    public static List<String> getModTypeChangesList(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, boolean z2, boolean z3) {
        ArrayList arrayListI = q1.i();
        String str = z3 ? MODS_CHANGES_PREFIX : "";
        if (eligibleProduct2.getNumberOfDays() != eligibleProduct.getNumberOfDays()) {
            arrayListI.add(str + CHANGED_NUMBER_OF_DAYS);
        }
        if (!eligibleProduct2.getAddOn().getId().equals(eligibleProduct.getAddOn().getId()) && !eligibleProduct.getAddOn().getId().equals(TicketCommerceConstants.PARK_HOPPER_PLUS) && !eligibleProduct.getAddOn().getId().equals(TicketCommerceConstants.PARK_HOPPER_PLUS_V2)) {
            arrayListI.add(str + CHANGE_TICKET_TYPE);
        }
        if (!eligibleProduct2.getValidityStartDate().equals(eligibleProduct.getValidityStartDate())) {
            arrayListI.add(str + CHANGED_VALID_TICKET_DATES);
        }
        if (y.b(eligibleProduct.getPark())) {
            if (!y.b(eligibleProduct2.getPark())) {
                arrayListI.add(str + CHANGE_PARK);
            }
        } else if (!y.b(eligibleProduct2.getPark()) && !eligibleProduct.getPark().equals(eligibleProduct2.getPark())) {
            arrayListI.add(str + CHANGE_PARK);
        }
        if (z2) {
            arrayListI.add(str + CHANGE_GUESTS);
        }
        return arrayListI;
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getModViewType(boolean z) {
        return new AbstractMap.SimpleImmutableEntry<>("view.type", z ? "StopSale" : VIEW_TYPE_OPEN);
    }

    private static int getNumberOfAdultsFromPartyMix(List<PartyMixItem> list) {
        int value = 0;
        for (PartyMixItem partyMixItem : list) {
            if (partyMixItem.getAgeGroup().equals(AgeGroup.ADULT)) {
                value = partyMixItem.getValue();
            }
        }
        return value;
    }

    private static int getNumberOfChildsFromPartyMix(List<PartyMixItem> list) {
        int value = 0;
        for (PartyMixItem partyMixItem : list) {
            if (partyMixItem.getAgeGroup().equals(AgeGroup.CHILD)) {
                value = partyMixItem.getValue();
            }
        }
        return value;
    }

    private static String getPCMProductStringEvars(EligibleProduct eligibleProduct, ProductPricing productPricing, ProductPricing productPricing2, List<AgeGroupCount> list) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        int calendarWindow = CalendarUtils.getCalendarWindow(eligibleProduct.getValidityStartDate(), new Date());
        String string = calendarWindow == 0 ? ZERO : Integer.toString(calendarWindow);
        StringBuilder sb = new StringBuilder();
        sb.append("eVar31=" + string);
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        sb.append("eVar33=" + getLengthOfStay(eligibleProduct));
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        sb.append("eVar34=" + buildPartyMakeup(list, true));
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        sb.append("eVar36=:::" + simpleDateFormat.format(eligibleProduct.getValidityStartDate()) + PRODUCT_STRING_JOINER_COLON);
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        sb.append("eVar79=" + string);
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        sb.append(getEvar136(productPricing, productPricing2));
        return sb.toString();
    }

    private static String getPCMProductStringEvents(ProductPricing productPricing, ProductPricing productPricing2, BigDecimal bigDecimal) {
        BigDecimal total = productPricing.getTotal();
        BigDecimal total2 = productPricing2.getTotal();
        BigDecimal bigDecimalAbs = total.subtract(total2).abs();
        StringBuilder sb = new StringBuilder();
        sb.append("event320=" + decimalFormat.format(total));
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        sb.append("event321=" + bigDecimal);
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        sb.append("event322=" + decimalFormat.format(total2));
        sb.append(PRODUCT_STRING_JOINER_VERTICAL_BAR);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(total.compareTo(total2) == 1 ? EVENT323 : EVENT324);
        sb2.append(PRODUCT_STRING_JOINER_EQUAL);
        sb2.append(decimalFormat.format(bigDecimalAbs));
        sb.append(sb2.toString());
        return sb.toString();
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPageDetailName(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PAGE_DETAIL_NAME, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPartyMakeUpEntry(List<PartyMixItem> list) {
        return new AbstractMap.SimpleImmutableEntry<>(PARTY_MAKEUP, getNumberOfAdultsFromPartyMix(list) + ADULTS_MAKEUP + getNumberOfChildsFromPartyMix(list) + CHILD_MAKEUP);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getPartySize(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(PARTY_SIZE, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getPartySizeEntry(List<PartyMixItem> list) {
        return new AbstractMap.SimpleImmutableEntry<>(PARTY_SIZE, Integer.valueOf(getNumberOfAdultsFromPartyMix(list) + getNumberOfChildsFromPartyMix(list)));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getProductString(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("&&products", str);
    }

    public static String getProductStringBasics(EligibleProduct eligibleProduct, List<AgeGroupCount> list, Map.Entry<String, List<String>> entry, List<PricingPerSku> list2, boolean z, boolean z2) {
        BigDecimal subtotal;
        AgeGroup ageGroupFromVisualIds = getAgeGroupFromVisualIds(list, entry.getValue());
        TreeMap<String, BigDecimal> treeMapFindSkuAndSubtotalByAgeGroupForChangeDates = z2 ? findSkuAndSubtotalByAgeGroupForChangeDates(list2, ageGroupFromVisualIds.getName()) : findSkuAndSubtotalByAgeGroup(eligibleProduct.getModificationPricing().getPartySelectMap(), ageGroupFromVisualIds.getName());
        String sku = eligibleProduct.getSku();
        if (treeMapFindSkuAndSubtotalByAgeGroupForChangeDates != null) {
            sku = treeMapFindSkuAndSubtotalByAgeGroupForChangeDates.firstKey();
            subtotal = BigDecimal.ZERO;
            if (!subtotal.equals(treeMapFindSkuAndSubtotalByAgeGroupForChangeDates.firstEntry().getValue()) || z) {
                subtotal = treeMapFindSkuAndSubtotalByAgeGroupForChangeDates.firstEntry().getValue();
            }
        } else {
            subtotal = z ? eligibleProduct.getModificationPricing().getSubtotal() : BigDecimal.ZERO;
        }
        StringBuilder sb = new StringBuilder();
        if (!z) {
            sb.append(",");
        }
        sb.append(PRODUCT_STRING_JOINER_TIX);
        sb.append(sku);
        sb.append(";");
        sb.append(entry.getValue().size());
        sb.append(";");
        sb.append(subtotal);
        return sb.toString();
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getSearchResultsEntry(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(SEARCH_RESULTS, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getSingleProductList(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("s.list1", str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getTicketDaysEntry(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(TICKET_DAYS, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getTicketSalesLocation(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("location", str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getTicketTypeEntry(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("ticket.type", str);
    }

    private static Map<String, List<String>> getVisualIdsGroupedByProductInstance(Map<String, String> map) {
        HashMap mapT = t1.t();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (!mapT.containsKey(value)) {
                ArrayList arrayListI = q1.i();
                arrayListI.add(entry.getKey());
                mapT.put(value, arrayListI);
            } else if (!((List) mapT.get(value)).contains(entry.getKey())) {
                ((List) mapT.get(value)).add(entry.getKey());
            }
        }
        return mapT;
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getLinkModType(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(MOD_TYPE, str);
    }
}
