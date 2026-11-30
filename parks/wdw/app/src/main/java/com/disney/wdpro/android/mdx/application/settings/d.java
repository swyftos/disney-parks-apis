package com.disney.wdpro.android.mdx.application.settings;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.dash.couchbase.i;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CHARACTERS_APPEARANCES' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes32.dex */
public final class d implements i {
    private static final /* synthetic */ d[] $VALUES;
    public static final d ANALYTICS_WATCHER_SURVEY;
    public static final d CATEGORIES;
    public static final d CATEGORY_FILTERS;
    public static final d CATEGORY_LIST;
    public static final d CHARACTERS_APPEARANCES;
    public static final d CHARACTERS_APPEARANCES_V2;
    public static final d CLOSED_RESTAURANTS;
    public static final d COMMERCE;
    public static final d CONFIGURATIONS;
    public static final d CONTENT;
    public static final d DASHBOARD;
    public static final d DASH_SECURE;
    public static final d DASH_SECURE_COMMON;
    public static final String DESTINATION = "wdw";
    public static final d EXPERIENCE;
    public static final d EXTENDED_CATEGORIES;
    public static final d FACILITIES;
    public static final d FEATURED_HAPPENINGS;
    public static final d FEATURE_MENU;
    public static final d FOOD_AND_BEVERAGE;
    public static final d FORECASTED_WAIT_TIME;
    public static final d GLOBAL_NAV;
    public static final d GLUETEXT;
    public static final d HUB;
    public static final d LINK_TO_ACCOUNT_CHANNEL;
    public static final d MAGIC_ACCESS;
    public static final d MERLIN;
    public static final d MOBILE_NETWORK;
    public static final d MY_PLANS;
    public static final d NOTIFICATION_CENTER;
    public static final d PERMISSIONS;
    public static final d PHOTOPASS;
    public static final d RESORT_UI;
    public static final d SEARCH_SUGGESTIONS;
    public static final d TRIPS;
    public static final d VIRTUAL_QUEUE;
    private final i.a baseName;
    private final String completeName;
    private final boolean isMultiLanguage;
    private final String name;
    private final String simplifiedName;
    public static final d FACILITY_STATUS = new d("FACILITY_STATUS", 0, i.a.FACILITY_STATUS, "facilitystatus", "1_0", false);
    public static final d ACTIONSHEET = new d("ACTIONSHEET", 1, i.a.ACTIONSHEET, "actionsheet", "8_26", true);
    public static final d BLOCKOUT_DATES = new d("BLOCKOUT_DATES", 2, i.a.BLOCKOUT_DATES, "blockouts", "2_0", true);
    public static final d TODAY = new d("TODAY", 3, i.a.TODAY, "today", "1_0", false);
    public static final d CHECKLIST = new d("CHECKLIST", 4, i.a.CHECKLIST, "checklist", "1_0", true);
    public static final d USERDATA = new d("USERDATA", 5, i.a.USERDATA, "userdata", "1_0.en_us", false);
    public static final d CALENDAR = new d("CALENDAR", 6, i.a.CALENDAR, "calendar", "1_0", false);

    private static /* synthetic */ d[] $values() {
        return new d[]{FACILITY_STATUS, ACTIONSHEET, BLOCKOUT_DATES, TODAY, CHECKLIST, USERDATA, CALENDAR, CHARACTERS_APPEARANCES, CHARACTERS_APPEARANCES_V2, CLOSED_RESTAURANTS, FEATURED_HAPPENINGS, FACILITIES, SEARCH_SUGGESTIONS, CATEGORIES, CATEGORY_LIST, CATEGORY_FILTERS, VIRTUAL_QUEUE, MOBILE_NETWORK, DASHBOARD, DASH_SECURE, DASH_SECURE_COMMON, FEATURE_MENU, HUB, EXPERIENCE, MERLIN, LINK_TO_ACCOUNT_CHANNEL, FOOD_AND_BEVERAGE, MAGIC_ACCESS, MY_PLANS, RESORT_UI, COMMERCE, PHOTOPASS, GLUETEXT, FORECASTED_WAIT_TIME, EXTENDED_CATEGORIES, ANALYTICS_WATCHER_SURVEY, PERMISSIONS, NOTIFICATION_CENTER, CONFIGURATIONS, CONTENT, GLOBAL_NAV, TRIPS};
    }

    static {
        i.a aVar = i.a.CHARACTERS_APPEARANCES;
        CHARACTERS_APPEARANCES = new d("CHARACTERS_APPEARANCES", 7, aVar, "characters", "1_0", false);
        CHARACTERS_APPEARANCES_V2 = new d("CHARACTERS_APPEARANCES_V2", 8, aVar, "characters", "2_0", true);
        CLOSED_RESTAURANTS = new d("CLOSED_RESTAURANTS", 9, i.a.CLOSED_RESTAURANTS, "closedrestaurants", "1_0", false);
        FEATURED_HAPPENINGS = new d("FEATURED_HAPPENINGS", 10, i.a.FEATURED_HAPPENINGS, "featured-happenings", "1_0", true);
        FACILITIES = new d("FACILITIES", 11, i.a.FACILITIES, "facilities", "1_0", true);
        SEARCH_SUGGESTIONS = new d("SEARCH_SUGGESTIONS", 12, i.a.SEARCH_SUGGESTIONS, "search_content-page", "1_0", true);
        CATEGORIES = new d("CATEGORIES", 13, i.a.CATEGORIES, "categories", "3_0", true);
        CATEGORY_LIST = new d("CATEGORY_LIST", 14, i.a.CATEGORY_LIST, "category-list", "2_0", true);
        CATEGORY_FILTERS = new d("CATEGORY_FILTERS", 15, i.a.CATEGORY_FILTERS, "category-filters", "2_0", true);
        VIRTUAL_QUEUE = new d("VIRTUAL_QUEUE", 16, i.a.VIRTUAL_QUEUE, "virtual-queue_content-page", "1_0", true);
        MOBILE_NETWORK = new d("MOBILE_NETWORK", 17, i.a.MOBILE_NETWORK, "mobile-network", "1_0", true);
        DASHBOARD = new d("DASHBOARD", 18, i.a.DASHBOARD, "dashboard", "1_0", true);
        DASH_SECURE = new d("DASH_SECURE", 19, i.a.DASH_SECURE, UXProxyConstants.DeviceCapabilities.PLATFORM_EXPERIENCE_KEY, "1_0", true);
        DASH_SECURE_COMMON = new d("DASH_SECURE_COMMON", 20, i.a.DASH_SECURE_COMMON, "expcommon", "1_0", false);
        FEATURE_MENU = new d("FEATURE_MENU", 21, i.a.FEATURE_MENU, "feature-menu", "8_26", true);
        HUB = new d("HUB", 22, i.a.HUB, "hub", "1_0", true);
        EXPERIENCE = new d("EXPERIENCE", 23, i.a.EXPERIENCE, "experience", "1_0", true);
        MERLIN = new d("MERLIN", 24, i.a.MERLIN, "merlin", "1_0", true);
        LINK_TO_ACCOUNT_CHANNEL = new d("LINK_TO_ACCOUNT_CHANNEL", 25, i.a.LINK_TO_ACCOUNT_CHANNEL, "feature-link-account", "1_0", true);
        FOOD_AND_BEVERAGE = new d("FOOD_AND_BEVERAGE", 26, i.a.FOOD_AND_BEVERAGE, "food-and-beverage", "1_0", true);
        MAGIC_ACCESS = new d("MAGIC_ACCESS", 27, i.a.MAGIC_ACCESS, "mobile-magic-access", "1_0", true);
        MY_PLANS = new d("MY_PLANS", 28, i.a.MY_PLANS, "itinerary", "1_0", true);
        RESORT_UI = new d("RESORT_UI", 29, null, "e-services", "1_0", true);
        COMMERCE = new d("COMMERCE", 30, i.a.COMMERCE, "commerce", "1_0", true);
        PHOTOPASS = new d("PHOTOPASS", 31, i.a.PHOTOPASS, "photopass", "1_0", true);
        GLUETEXT = new d("GLUETEXT", 32, i.a.GLUETEXT, "gluetext", "1_0", true);
        FORECASTED_WAIT_TIME = new d("FORECASTED_WAIT_TIME", 33, i.a.FORECASTED_WAIT_TIME, "forecastedwaittimes", "1_0", true);
        EXTENDED_CATEGORIES = new d("EXTENDED_CATEGORIES", 34, i.a.EXTENDED_CATEGORIES, "extended-categories", "1_0", true);
        ANALYTICS_WATCHER_SURVEY = new d("ANALYTICS_WATCHER_SURVEY", 35, i.a.ANALYTICS, "analytics", "1_0", true);
        PERMISSIONS = new d("PERMISSIONS", 36, i.a.PERMISSIONS, "permissions", "2_0", true);
        NOTIFICATION_CENTER = new d("NOTIFICATION_CENTER", 37, i.a.NOTIFICATION_CENTER, "notification-center", "1_0", true);
        CONFIGURATIONS = new d("CONFIGURATIONS", 38, i.a.CONFIGURATIONS, "configurations", "1_0", false);
        CONTENT = new d("CONTENT", 39, i.a.CONTENT, UXProxyConstants.FlowControl.CONTENT_KEY, "1_0", true);
        GLOBAL_NAV = new d("GLOBAL_NAV", 40, i.a.GLOBAL_NAV, "global-nav", "1_0", true);
        TRIPS = new d("TRIPS", 41, i.a.TRIPS, "trips", "1_0", false);
        $VALUES = $values();
    }

    private d(String str, int i, i.a aVar, String str2, String str3, boolean z) {
        super(str, i);
        this.simplifiedName = str2;
        String str4 = String.format("%s.%s", "wdw", str2);
        this.name = str4;
        this.completeName = String.format("%s.%s", str4, str3);
        this.isMultiLanguage = z;
        this.baseName = aVar;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public i.a getBaseName() {
        return this.baseName;
    }

    public String getCompleteName() {
        return this.completeName;
    }

    public String getName() {
        return this.name;
    }

    public String getSimplifiedName() {
        return this.simplifiedName;
    }

    public /* bridge */ /* synthetic */ boolean isChannelNameEqualsTo(String str) {
        return super.isChannelNameEqualsTo(str);
    }

    public boolean isMultiLanguage() {
        return this.isMultiLanguage;
    }
}
