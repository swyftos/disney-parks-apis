package com.disney.wdpro.commercecheckout.analytics;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.commercecheckout.mvp.models.AgeGroupCount;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.text.DecimalFormat;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AnalyticsContextData {
    public static final String AFFILIATION = "affiliation";
    public static final String ANNUAL_PASSES_TIME_TO_PURCHASE = "TimeToPurchaseAP";
    public static final String ANNUAL_PASSES_TIME_TO_RENEW = "TimeToRenewAP";
    public static final String ANNUAL_PASSES_TIME_TO_UPGRADE = "TimeToUpgradeAP";
    public static final String AP_CONFIRMATION = "ap.confirmation";
    public static final String BOOKING_PARTY_SIZE = "booking.partysize";
    public static final String COLON_SYMBOL = ":";
    public static final String COMMA_SYMBOL = ",";
    public static final String DOUBLE_SEMICOLON_SYMBOL = ";;";
    public static final String EQUALS_SYMBOL = "=";
    public static final String EVAR136 = "eVar136";
    public static final String EVAR34 = "eVar34";
    public static final String EVAR_15_KEY = "eVar15";
    public static final String EVAR_16_KEY = "eVar16";
    public static final String EVAR_17_KEY = "eVar17";
    public static final String EVAR_18_KEY = "eVar18";
    public static final String EVAR_20_KEY = "eVar20";
    public static final String EVENT320 = "event320";
    public static final String EVENT321 = "event321";
    public static final String EVENT322 = "event322";
    public static final String EVENT323 = "event323";
    public static final String EVENT324 = "event324";
    public static final String FAST_PASS_LINK_CATEGORY = "FastPass+";
    public static final String FAST_PASS_MODIFICATION_TYPE = "Modification.type";
    public static final String FAST_PASS_MOD_LINK_CATEGORY = "FastPassMod";
    public static final String FAST_PASS_MOD_STEM = "modification/fastpassplus/";
    public static final String FAST_PASS_PARTY_SIZE = "fastpass.partysize";
    public static final String FAST_PASS_STEM = "commerce/fastpassplus/";
    public static final String FAST_PASS_WINDOW = "fastpass.window";
    public static final String FLOW_NAME = "flow.name";
    public static final String GUEST_SWID = "guest.swid";
    public static final String KEY_CURRENCY_CODE_STRING = "&&currencyCode";
    public static final String KEY_EVENTS = "&&events";
    public static final String KEY_PRICE = "price";
    public static final String LINK_CATEGORY = "link.category";
    public static final String M_ORDER_ID = "m.orderid";
    public static final int M_PURCHASE_DEFAULT = 1;
    public static final String M_PURCHASE_ID = "m.purchaseid";
    public static final String NUMBER_ONE = "1";
    public static final String PAGE_DETAIL_AP_DEMOGRAPHIC_ADD_GUEST = "AddGuest";
    public static final String PAGE_DETAIL_AP_DEMOGRAPHIC_EDIT_GUEST = "EditGuest";
    public static final String PAGE_DETAIL_ASSIGN_GUEST = "AssignGuest";
    public static final String PAGE_DETAIL_CONFIRMATION = "Confirmation";
    public static final String PAGE_DETAIL_CONFIRM_AND_PURCHASE = "ConfirmAndPurchase";
    public static final String PAGE_DETAIL_IMPORTANT_DETAILS = "ImportantDetails";
    public static final String PAGE_DETAIL_NAME = "page.detailname";
    public static final String PAGE_DETAIL_REVIEW_AND_PURCHASE = "ReviewAndPurchase";
    public static final String PAGE_DETAIL_VIEW_AND_SIGN_AGREEMENT = "ViewAndSignAgreement";
    public static final String PARTY_MAKEUP = "party.makeup";
    public static final String PARTY_SIZE = "party.size";
    public static final String PAYMENT_METHOD = "paymentmethod";
    public static final String PHOTO_PASS_AR_PLUS_LINK_CATEGORY = "PhotoPassARplus";
    public static final String PHOTO_PASS_KEY_EVENT_STRING = "&&events";
    public static final String PHOTO_PASS_LINK_CATEGORY = "PhotoPass";
    public static final String PHOTO_PASS_TIME_TO_PURCHASE = "TimeToPurchase";
    public static final String PHOTO_PASS_VALUE_EVENT_STRING = "event34:%1$s,scView:%1$s";
    public static final String PIPELINE_SYMBOL = "|";
    public static final String PRICE_MODULE_ACCEPT = "Pricemodule.accept";
    public static final String PRICE_MODULE_CHANGE = "pricechange";
    public static final String PRICE_MODULE_REMOVE = "Pricemodule.remove";
    public static final String PRODUCT_STRING = "&&products";
    private static final String PRODUCT_STRING_JOINER_TIX = "tix;:::";
    public static final String RESIDENT_VALIDATION = "resident.validation";
    public static final String SEMICOLON_SYMBOL = ";";
    public static final String SPECIAL_EVENT_TIME_TO_PURCHASE_ACTION = "TimeToPurchase";
    public static final String STATUS_NO_PRICE_CHAGE = "NoPriceChange";
    public static final String STATUS_PRICE_CHAGE = "PriceChange";
    public static final String S_LIST_1 = "s.list1";
    public static final String TICKET_DAYS = "ticket.days ";
    public static final String TICKET_MOD = "Ticket_Mod";
    public static final String TOTAL_TIME = "time.total";
    public static final String VISUAL_ID = "visualid";
    private static DecimalFormat decimalFormat = new DecimalFormat("0.00");
    public static final String STORE = "store";
    public static final String CONSUMER = "Consumer";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_STORE_CONSUMER = new AbstractMap.SimpleImmutableEntry<>(STORE, CONSUMER);
    public static final String FAST_PASS_COMM = "FastPassComm";
    public static final AbstractMap.SimpleImmutableEntry<String, String> LINK_STORE_FAST_PASS = new AbstractMap.SimpleImmutableEntry<>(STORE, FAST_PASS_COMM);
    public static final String M_PURCHASE = "m.purchase";
    public static final AbstractMap.SimpleImmutableEntry<String, Integer> LINK_M_PURCHASE = new AbstractMap.SimpleImmutableEntry<>(M_PURCHASE, 1);
    public static final String TICKET_SALES_PURCHASE = "ticketsales.purchase";
    public static final AbstractMap.SimpleImmutableEntry<String, Integer> LINK_TICKET_SALES_PURCHASE = new AbstractMap.SimpleImmutableEntry<>(TICKET_SALES_PURCHASE, 1);

    private AnalyticsContextData() {
    }

    public static String buildPCMProductString(String str, String str2, String str3, String str4, List<AgeGroupCount> list) {
        double d = Double.parseDouble(str4) * ((double) getIntOrZero(str2));
        return PRODUCT_STRING_JOINER_TIX + str + SEMICOLON_SYMBOL + str2 + SEMICOLON_SYMBOL + decimalFormat.format(d) + SEMICOLON_SYMBOL + getPCMProductStringEvents(d, Double.parseDouble(str3) * ((double) getIntOrZero(str2)), str2) + SEMICOLON_SYMBOL + getPCMProductStringEvars(str3, str4, list) + ",";
    }

    public static int countPartySize(List<AgeGroupCount> list) {
        return list.stream().mapToInt(new ToIntFunction() { // from class: com.disney.wdpro.commercecheckout.analytics.e
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((AgeGroupCount) obj).getCount();
            }
        }).sum();
    }

    public static String createPartyMakeup(List<AgeGroupCount> list) {
        return createPartyMakeupString(((Integer) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.commercecheckout.analytics.a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ModalAgeGroup.ADULT.equals(((AgeGroupCount) obj).getAgeGroup());
            }
        }).map(new Function() { // from class: com.disney.wdpro.commercecheckout.analytics.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((AgeGroupCount) obj).getCount());
            }
        }).findFirst().orElse(0)).intValue(), ((Integer) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.commercecheckout.analytics.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ModalAgeGroup.CHILD.equals(((AgeGroupCount) obj).getAgeGroup());
            }
        }).map(new Function() { // from class: com.disney.wdpro.commercecheckout.analytics.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((AgeGroupCount) obj).getCount());
            }
        }).findFirst().orElse(0)).intValue(), ((Integer) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.commercecheckout.analytics.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ModalAgeGroup.ALL_AGES.equals(((AgeGroupCount) obj).getAgeGroup());
            }
        }).map(new Function() { // from class: com.disney.wdpro.commercecheckout.analytics.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((AgeGroupCount) obj).getCount());
            }
        }).findFirst().orElse(0)).intValue(), true);
    }

    public static String createPartyMakeupString(int i, int i2, int i3, boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(i + i2 + i3);
            sb.append(":");
        }
        sb.append(i);
        sb.append("A");
        sb.append(":");
        sb.append(i2);
        sb.append("C");
        sb.append(":");
        sb.append(i3);
        sb.append("I");
        sb.append(":");
        sb.append("0S");
        return sb.toString();
    }

    public static final i formatAnalyticsExtras(Map<String, String> map, i iVar) {
        return getExtras(map, iVar);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getAPConfirmation(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(AP_CONFIRMATION, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getAffiliation(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(AFFILIATION, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getBookingOrderId(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(M_ORDER_ID, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getBookingPartySize(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(BOOKING_PARTY_SIZE, Integer.valueOf(i));
    }

    private static String getEvar136(String str, String str2) {
        return "eVar136=" + (str != str2 ? STATUS_PRICE_CHAGE : STATUS_NO_PRICE_CHAGE);
    }

    private static i getExtras(Map<String, String> map, i iVar) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!"upgradesProductString".equals(entry.getKey())) {
                iVar.c(entry.getKey(), entry.getValue());
            }
        }
        return iVar;
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getFastPassPartySize(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(FAST_PASS_PARTY_SIZE, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getFastPassWindow(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(FAST_PASS_WINDOW, Integer.valueOf(i));
    }

    private static int getIntOrZero(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return Integer.parseInt(str.trim());
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getModificationType(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(FAST_PASS_MODIFICATION_TYPE, str);
    }

    private static String getPCMProductStringEvars(String str, String str2, List<AgeGroupCount> list) {
        return "eVar34=" + createPartyMakeup(list) + PIPELINE_SYMBOL + getEvar136(str, str2);
    }

    private static String getPCMProductStringEvents(double d, double d2, String str) {
        double dAbs = Math.abs(d - d2);
        StringBuilder sb = new StringBuilder();
        sb.append("event320=" + decimalFormat.format(d));
        sb.append(PIPELINE_SYMBOL);
        sb.append("event321=" + str);
        sb.append(PIPELINE_SYMBOL);
        sb.append("event322=" + decimalFormat.format(d2));
        sb.append(PIPELINE_SYMBOL);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d > d2 ? EVENT323 : EVENT324);
        sb2.append(EQUALS_SYMBOL);
        sb2.append(decimalFormat.format(dAbs));
        sb.append(sb2.toString());
        return sb.toString();
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPageDetailName(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PAGE_DETAIL_NAME, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPartyMakeup(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PARTY_MAKEUP, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getPartySize(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(PARTY_SIZE, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPaymentMethod(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PAYMENT_METHOD, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPhotoPassEventParam(String str) {
        return new AbstractMap.SimpleImmutableEntry<>("&&events", String.format(PHOTO_PASS_VALUE_EVENT_STRING, str));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getProductString(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(PRODUCT_STRING, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getPurchaseId(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(M_PURCHASE_ID, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getSList1(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(S_LIST_1, str);
    }

    public static final AbstractMap.SimpleImmutableEntry<String, Integer> getTicketDays(int i) {
        return new AbstractMap.SimpleImmutableEntry<>(TICKET_DAYS, Integer.valueOf(i));
    }

    public static final AbstractMap.SimpleImmutableEntry<String, String> getVisualId(String str) {
        return new AbstractMap.SimpleImmutableEntry<>(VISUAL_ID, str);
    }

    public static class Builder {
        private boolean allowNull;
        private List<Map.Entry<String, Object>> entries = n1.i();

        public Builder(boolean z) {
            this.allowNull = z;
        }

        public Builder addEntries(Map<? extends String, Object> map) {
            if (map != null) {
                Iterator<Map.Entry<? extends String, Object>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    addEntry(it.next());
                }
            }
            return this;
        }

        public Builder addEntry(String str, Object obj) {
            if (!this.allowNull && (str == null || obj == null)) {
                return this;
            }
            this.entries.add(new AbstractMap.SimpleImmutableEntry(str, obj));
            return this;
        }

        public Map<String, Object> buildMap() {
            HashMap mapT = q1.t();
            for (Map.Entry<String, Object> entry : this.entries) {
                mapT.put(entry.getKey(), entry.getValue());
            }
            return mapT;
        }

        public Builder addEntry(String str, int i) {
            addEntry(str, Integer.valueOf(i));
            return this;
        }

        public Builder addEntry(Map.Entry<? extends String, ?> entry) {
            if (!this.allowNull && (entry == null || entry.getKey() == null || entry.getValue() == null)) {
                return this;
            }
            this.entries.add(new AbstractMap.SimpleImmutableEntry(entry));
            return this;
        }
    }
}
