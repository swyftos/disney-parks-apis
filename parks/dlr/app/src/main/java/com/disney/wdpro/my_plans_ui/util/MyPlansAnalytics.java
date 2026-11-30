package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.support.filter.w;
import com.google.common.collect.q1;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
public final class MyPlansAnalytics {
    public static final String ACTION_ADD_PLANS_CLOSE = "AddPlansClose";
    public static final String ACTION_ADD_PLANS_OPEN = "AddPlansOpen";
    public static final String ACTION_APPLY_FILTER = "ApplyFilter";
    public static final String ACTION_BACK = "Back";
    public static final String ACTION_BOOK_A_EXPERIENCE = "BookExperiences";
    public static final String ACTION_BOOK_A_HOTEL = "LinkBookAHotel";
    public static final String ACTION_CANCEL_EEC_RESERVATION = "EnchantingExtrasDetail_Cancel";
    public static final String ACTION_CANCEL_EEC_RESERVATION_CONFIRM = "EnchantingExtrasDetail_Cancel_Confirm";
    public static final String ACTION_CLEAR_FILTER = "ClearFilter";
    public static final String ACTION_DISMISS_FILTER = "DismissFilter";
    public static final String ACTION_GET_FP = "GetFP";
    public static final String ACTION_LINK_A_HOTEL = "LinkAHotel";
    public static final String ACTION_LINK_DINING_RESERVATION = "LinkDiningRes";
    public static final String ACTION_LINK_TO_ACCOUNT = "LinkToAccount";
    public static final String ACTION_LOAD_MY_PLANS = "LoadMyPlans";
    public static final String ACTION_OPEN_FILTER = "OpenFilter";
    public static final String ACTION_PLAN_CARD_TAP = "PlanCardTap";
    public static final String ACTION_RESERVE_DINING_RESERVATION = "ReserveDining";
    public static final String ACTION_STACK_LEVEL = "level";
    private static final String BOOKING_TIME = "reservation.bookingTime";
    public static final String COLON_SEPARATOR = ":";
    public static final String COMMA_SEPARATOR = ",";
    public static final String DATABASE_TIME = "time.database";
    private static final String DATE = "date";
    private static final String DATE_KEY = "Date";
    public static final String DINING = "dining";
    private static final String EMPTY_STRING = "";
    public static final String ENCHANTING_EXTRAS_COLLECTION = "Bookable Experience";
    public static final String FASTPASS = "fastPass";
    private static final String FILTERS_APPLIED = "s.list2";
    private static final String HOUR_MINUTE_FORMATTER = "HH:mm a";
    public static final String LINK_CATEGORY = "link.category";
    public static final String LOAD_TIMES = "LoadTimes";
    private static final String MULTIPLE_EXPERIENCES = "Multiple Experiences";
    public static final String NOTE = "note";
    private static final String PAGE_DETAIL_NAME = "page.detailname";
    public static final String PAGE_NAME = "List View";
    public static final String PAGE_NAME_EEC = "Detail Screen";
    private static final String PARTY = "reservation.partySize";
    public static final String PLAN_TOTAL_KEY = "plan.total";
    public static final String PLAN_TYPE_KEY = "plan.type";
    public static final String REMINDER = "reminder";
    public static final String RESORT = "resortres";
    private static final String SEMICOLON_SEPARATOR = ";";
    public static final String SERVICE_TIME = "time.service";
    public static final String STATE_EEC_DETAIL = "content/myplans/eec";
    public static final String STATE_FILTER_OPENED = "content/myplans/filter";
    public static final String STATE_MY_PLANS = "content/myplans";
    private static final String TYPE_KEY = "Type";
    private static final String WINDOW = "window";
    private static final String WINDOW_NO_DAYS = "0";
    private static final String YEAR_MONTH_DAY_FORMATTER = "yyyy/MM/dd";
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final Context context;
    private final SimpleDateFormat dateFormat;
    private final x time;
    private final SimpleDateFormat timeFormat;
    public static final String MY_PLANS = "MyPlans";
    public static final Map.Entry<String, String> LINK_CATEGORY_MY_PLANS = q1.m("link.category", MY_PLANS);

    /* JADX INFO: renamed from: com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$service$business$ItineraryType;

        static {
            int[] iArr = new int[ItineraryType.values().length];
            $SwitchMap$com$disney$wdpro$service$business$ItineraryType = iArr;
            try {
                iArr[ItineraryType.RESORT_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.FASTPASS_ITINERARY_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Inject
    public MyPlansAnalytics(x xVar, Context context, com.disney.wdpro.analytics.k kVar) {
        this.time = xVar;
        this.analyticsHelper = kVar;
        this.context = context;
        this.dateFormat = xVar.b(YEAR_MONTH_DAY_FORMATTER);
        this.timeFormat = xVar.b(HOUR_MINUTE_FORMATTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getDateWithoutComma(String str) {
        return str.contains(COMMA_SEPARATOR) ? str.replace(COMMA_SEPARATOR, "") : str;
    }

    private static List<String> getDates(Collection<w> collection) {
        return (List) collection.stream().map(new Function() { // from class: com.disney.wdpro.my_plans_ui.util.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MyPlansAnalytics.getDateWithoutComma(((w) obj).getId());
            }
        }).collect(Collectors.toList());
    }

    private static String getPlanType(UIItineraryItem uIItineraryItem) {
        switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$service$business$ItineraryType[ItineraryType.findType(uIItineraryItem.getType()).ordinal()]) {
            case 1:
                return RESORT;
            case 2:
                return DINING;
            case 3:
                return FASTPASS;
            case 4:
                return NOTE;
            case 5:
                return REMINDER;
            case 6:
                return ENCHANTING_EXTRAS_COLLECTION;
            default:
                return "";
        }
    }

    private static String getTitle(UIItineraryItem uIItineraryItem) {
        return (ItineraryType.findType(uIItineraryItem.getType()).equals(ItineraryType.FASTPASS_ITINERARY_TYPE) && (uIItineraryItem instanceof UINonStandardFastPassItem) && ((UINonStandardFastPassItem) uIItineraryItem).hasMultipleExperiences()) ? MULTIPLE_EXPERIENCES : uIItineraryItem.getName();
    }

    private static List<String> getTypes(Collection<w> collection) {
        return (List) collection.stream().map(new Function() { // from class: com.disney.wdpro.my_plans_ui.util.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((w) obj).getValue();
            }
        }).collect(Collectors.toList());
    }

    private static String getWindowType(UIItineraryItem uIItineraryItem, x xVar) {
        return uIItineraryItem.getStartDate() != null ? String.valueOf(xVar.f(xVar.w(), uIItineraryItem.getStartDate())) : WINDOW_NO_DAYS;
    }

    public Map<String, String> getContextForLandingBackAction(int i) {
        Map<String, String> mapR = this.analyticsHelper.r();
        mapR.put("link.category", MY_PLANS);
        mapR.put(ACTION_STACK_LEVEL, String.valueOf(i));
        return mapR;
    }

    public Map<String, String> getContextInfoForCard(UIItineraryItem uIItineraryItem) {
        Map<String, String> mapR = this.analyticsHelper.r();
        mapR.put("link.category", MY_PLANS);
        mapR.put(PLAN_TYPE_KEY, getPlanType(uIItineraryItem));
        mapR.put("page.detailname", getTitle(uIItineraryItem));
        mapR.put(WINDOW, getWindowType(uIItineraryItem, this.time));
        mapR.put(PARTY, String.valueOf(uIItineraryItem.getGuestNumber()));
        if (uIItineraryItem.getStartDate() != null) {
            mapR.put(DATE, this.dateFormat.format(uIItineraryItem.getStartDate()));
            mapR.put(BOOKING_TIME, this.timeFormat.format(uIItineraryItem.getStartDate()));
        }
        return mapR;
    }

    public Map<String, String> getFiltersInfo(Collection<w> collection, Collection<w> collection2) {
        Map<String, String> mapR = this.analyticsHelper.r();
        mapR.put("link.category", MY_PLANS);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (!collection.isEmpty()) {
            List<String> dates = getDates(collection);
            sb.append(DATE_KEY);
            sb.append(COLON_SEPARATOR);
            sb.append(com.google.common.base.l.k(SEMICOLON_SEPARATOR).f(dates));
        }
        if (!collection2.isEmpty()) {
            List<String> types = getTypes(collection2);
            sb2.append(TYPE_KEY);
            sb2.append(COLON_SEPARATOR);
            sb2.append(com.google.common.base.l.k(SEMICOLON_SEPARATOR).f(types));
        }
        mapR.put(FILTERS_APPLIED, com.google.common.base.l.k(COMMA_SEPARATOR).g(sb.toString(), sb2.toString(), new Object[0]));
        return mapR;
    }
}
