package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.model.reservation.Balance;
import com.go.disney.disneycruise.athome.model.reservation.Guest;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ResMap;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.util.StringUtils;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationUtils {
    private static final String COMMA = ",";
    private static final String COMMA_PLUS_SPACE = ", ";
    private static final DecimalFormat FORMATTER = new DecimalFormat("#,##0.00", DecimalFormatSymbols.getInstance(Locale.US));
    private static final String NEGATIVE_NUMBER_SYMBOL = "-";
    private static final String REGEX_WHITE_SPACE = "\\s+";
    private static final String SPACE = " ";

    private ReservationUtils() {
    }

    public static Map<String, List<Item>> getSortedStaterooms(List<Item> items) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        ArrayList arrayList = null;
        for (Item item : items) {
            String sailingId = item.getSailingId();
            if (!android.text.TextUtils.isEmpty(sailingId)) {
                if (!str.equalsIgnoreCase(sailingId)) {
                    if (arrayList != null) {
                        linkedHashMap.put(str, arrayList);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(item);
                    arrayList = arrayList2;
                    str = sailingId;
                } else if (arrayList != null) {
                    arrayList.add(item);
                }
            }
        }
        if (!android.text.TextUtils.isEmpty(str) && arrayList != null) {
            linkedHashMap.put(str, arrayList);
        }
        return linkedHashMap;
    }

    public static Map<String, List<PastVoyageItem>> getPastCruisesSorted(List<PastVoyageItem> items) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        items.sort(Comparator.comparing(new Function() { // from class: com.go.disney.disneycruise.athome.utils.ReservationUtils$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PastVoyageItem) obj).getStartDate();
            }
        }).reversed());
        for (PastVoyageItem pastVoyageItem : items) {
            String code = pastVoyageItem.getShip().getCode();
            String startDate = pastVoyageItem.getStartDate();
            String endDate = pastVoyageItem.getEndDate();
            if (!code.isEmpty() && !startDate.isEmpty() && !endDate.isEmpty()) {
                String str = code + startDate + Constants.SEMICOLON + endDate;
                linkedHashMap.putIfAbsent(str, new ArrayList());
                ((List) linkedHashMap.get(str)).add(pastVoyageItem);
            }
        }
        return linkedHashMap;
    }

    public static ArrayList<ResProfile> getProfileData(List<ResProfile> profileData, Guest[] guests) {
        ArrayList<ResProfile> arrayList = new ArrayList<>();
        for (Guest guest : guests) {
            for (ResProfile resProfile : profileData) {
                if (resProfile.getId().equalsIgnoreCase(guest.getId())) {
                    arrayList.add(resProfile);
                }
            }
        }
        return arrayList;
    }

    public static String getStateroomGuestName(ResProfile[] profileData, Guest[] guests) {
        return getStateroomGuestName(new ArrayList(Arrays.asList(profileData)), guests);
    }

    public static String getStateroomGuestName(List<ResProfile> profileData, Guest[] guests) {
        String strTrim;
        ArrayList<ResProfile> profileData2 = getProfileData(profileData, guests);
        if (profileData2.size() == 1) {
            strTrim = profileData2.get(0).getName().getFirstName();
        } else {
            Iterator<ResProfile> it = profileData2.iterator();
            String strConcat = "";
            while (it.hasNext()) {
                strConcat = strConcat.concat(it.next().getName().getFirstName() + COMMA_PLUS_SPACE);
            }
            strTrim = strConcat;
        }
        if (!android.text.TextUtils.isEmpty(strTrim)) {
            strTrim = strTrim.trim();
            if (strTrim.endsWith(",")) {
                strTrim = strTrim.substring(0, strTrim.length() - 1);
            }
            if (",".equals(strTrim)) {
                return "";
            }
        }
        return strTrim;
    }

    public static String getGJEGuestName(ResProfile[] profileData, Guest[] guests) {
        String[] strArrSplit = getStateroomGuestName(profileData, guests).toLowerCase(Locale.ROOT).split(",");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].trim().split(REGEX_WHITE_SPACE);
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArrSplit2) {
                if (!str.isEmpty()) {
                    sb2.append(str.substring(0, 1).toUpperCase(Locale.ROOT));
                    sb2.append(str.substring(1));
                    sb2.append(SPACE);
                }
            }
            if (sb2.length() > 0) {
                sb2.setLength(sb2.length() - 1);
            }
            sb.append((CharSequence) sb2);
            if (i < strArrSplit.length - 1) {
                sb.append(COMMA_PLUS_SPACE);
            }
        }
        return sb.toString();
    }

    public static String currencyFormat(BigDecimal amount, String currency) {
        if (amount == null || currency == null) {
            return "";
        }
        try {
            if (amount.compareTo(BigDecimal.ZERO) < 0) {
                return NEGATIVE_NUMBER_SYMBOL + Currency.getInstance(currency).getSymbol(Locale.US) + FORMATTER.format(amount.abs());
            }
            return Currency.getInstance(currency).getSymbol(Locale.US) + FORMATTER.format(amount);
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    public static String calculatePageVariant(List<Item> items) {
        if (items.size() == 0) {
            return AnalyticsConstants.NO_RESERVATION_PAGE_VARIANT;
        }
        if (items.size() == 1) {
            if (Constants.NON_DIRECT.equalsIgnoreCase(items.get(0).getReservationType())) {
                return AnalyticsConstants.TA_SINGLE;
            }
            return AnalyticsConstants.DIRECT_SINGLE;
        }
        String str = "";
        String str2 = str;
        for (Item item : items) {
            if (str.length() > 0 && str2.length() > 0) {
                break;
            }
            if (Constants.NON_DIRECT.equalsIgnoreCase(item.getReservationType())) {
                str = AnalyticsConstants.TA_MULTIPLE;
            } else if (Constants.DIRECT_RESERVATION.equalsIgnoreCase(item.getReservationType())) {
                str2 = AnalyticsConstants.DIRECT_MULTIPLE;
            }
        }
        if (str.length() > 0 && str2.length() > 0) {
            return AnalyticsConstants.TA_DIRECT_MULTIPLE;
        }
        if (str.length() <= 0 || str2.length() != 0) {
            return (str.length() != 0 || str2.length() <= 0) ? "" : str2;
        }
        return str;
    }

    public static boolean getIfRequiredFieldsValid(List<Item> items, List<ResProfile> profileData, AtHomeAnalytics atHomeAnalytics) {
        boolean z = true;
        if (profileData.size() > 0) {
            Iterator<ResProfile> it = profileData.iterator();
            while (it.hasNext()) {
                if (Strings.isNullOrEmpty(it.next().getName().getFirstName())) {
                    trackInvalidData(null, AnalyticsConstants.USER_NAME_FIRST_NAME_REASON, atHomeAnalytics);
                    z = false;
                }
            }
        }
        if (items.size() > 0) {
            for (Item item : items) {
                ArrayList arrayList = new ArrayList();
                if (Strings.isNullOrEmpty(item.getConfirmationNumber())) {
                    arrayList.add("confirmationNumber");
                }
                if (Strings.isNullOrEmpty(item.getItemStateroom().getName())) {
                    arrayList.add(AnalyticsConstants.STATEROOM_NAME_REASON);
                }
                if (Strings.isNullOrEmpty(item.getItemStateroom().getNumber())) {
                    arrayList.add(AnalyticsConstants.STATEROOM_NUMBER_REASON);
                }
                if (Strings.isNullOrEmpty(item.getSailingAsset().getResShip().getName())) {
                    arrayList.add(AnalyticsConstants.SAILING_ASSET_SHIP_NAME_REASON);
                }
                if (Strings.isNullOrEmpty(item.getStartDate())) {
                    arrayList.add(AnalyticsConstants.START_DATE_REASON);
                }
                if (Strings.isNullOrEmpty(item.getEndDate())) {
                    arrayList.add(AnalyticsConstants.END_DATE_REASON);
                }
                if (!arrayList.isEmpty()) {
                    trackInvalidData(item.getConfirmationNumber(), StringUtils.join(arrayList, ","), atHomeAnalytics);
                    z = false;
                }
            }
        }
        return z;
    }

    private static void trackInvalidData(String confirmationNumber, String reason, AtHomeAnalytics atHomeAnalytics) {
        if (Strings.isNullOrEmpty(confirmationNumber)) {
            confirmationNumber = "N/A";
        }
        atHomeAnalytics.recordInvalidDataInAtHomeReservationList(confirmationNumber, reason);
    }

    public static String getReasonIfActivityBookIsNotNull(Item item) {
        return (item.getBookActivities() == null || item.getBookActivities().getReason() == null) ? "" : item.getBookActivities().getReason();
    }

    public static List<String> getGuestIdsFromSelectedItem(Item selectedStateroomItem) {
        ArrayList arrayList = new ArrayList();
        for (Guest guest : selectedStateroomItem.getGuests()) {
            arrayList.add(guest.getId());
        }
        return arrayList;
    }

    public static Map<String, String> getJourneyUrls(Map<String, ResMap> links) {
        HashMap mapNewHashMap = Maps.newHashMap();
        for (Map.Entry<String, ResMap> entry : links.entrySet()) {
            String key = entry.getKey();
            String href = entry.getValue().getHref();
            int iIndexOf = href.indexOf(Constants.BASE_JOURNEY_URLS_PATH);
            if (iIndexOf != -1) {
                mapNewHashMap.put(key, href.substring(iIndexOf));
            }
        }
        return mapNewHashMap;
    }

    public static String getBalanceDue(Balance balance) {
        if (balance.getDue().compareTo(BigDecimal.ZERO) == 0) {
            return Constants.PAID_IN_FULL;
        }
        return currencyFormat(balance.getDue(), balance.getCurrency());
    }

    public static Boolean isShowBalance(Item item) {
        return Boolean.valueOf(Objects.equals(item.getReservationType(), Constants.DIRECT_RESERVATION) && item.getInvoice().getBalance().getDue() != null);
    }
}
