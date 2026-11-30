package com.disney.wdpro.dlr.settings;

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
/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DLRCouchBaseChannel implements com.disney.wdpro.dash.couchbase.i {
    private static final /* synthetic */ DLRCouchBaseChannel[] $VALUES;
    public static final DLRCouchBaseChannel ANALYTICS_WATCHER_SURVEY;
    public static final DLRCouchBaseChannel BLOCKOUT_DATES;
    public static final DLRCouchBaseChannel CALENDAR;
    public static final DLRCouchBaseChannel CATEGORIES;
    public static final DLRCouchBaseChannel CATEGORY_FILTERS;
    public static final DLRCouchBaseChannel CATEGORY_LIST;
    public static final DLRCouchBaseChannel CHARACTERS_APPEARANCES;
    public static final DLRCouchBaseChannel CHARACTERS_APPEARANCES_V2;
    public static final DLRCouchBaseChannel CLOSED_RESTAURANTS;
    public static final DLRCouchBaseChannel COMMERCE;
    public static final DLRCouchBaseChannel CONFIGURATIONS;
    public static final DLRCouchBaseChannel CONTENT;
    public static final DLRCouchBaseChannel DASHBOARD;
    public static final DLRCouchBaseChannel DASH_SECURE;
    public static final DLRCouchBaseChannel DASH_SECURE_COMMON;
    public static final String DESTINATION = "dlr";
    public static final DLRCouchBaseChannel EXPERIENCE;
    public static final DLRCouchBaseChannel EXTENDED_CATEGORIES;
    public static final DLRCouchBaseChannel FACILITIES;
    public static final DLRCouchBaseChannel FEATURED_HAPPENINGS;
    public static final DLRCouchBaseChannel FEATURE_MENU;
    public static final DLRCouchBaseChannel FOOD_AND_BEVERAGE;
    public static final DLRCouchBaseChannel FORECASTED_WAIT_TIME;
    public static final DLRCouchBaseChannel GLOBAL_NAV;
    public static final DLRCouchBaseChannel GLUETEXT;
    public static final DLRCouchBaseChannel HUB;
    public static final DLRCouchBaseChannel LINK_TO_ACCOUNT_CHANNEL;
    public static final DLRCouchBaseChannel MAGIC_ACCESS;
    public static final DLRCouchBaseChannel MERLIN;
    public static final DLRCouchBaseChannel MOBILE_NETWORK;
    public static final DLRCouchBaseChannel MY_PLANS;
    public static final DLRCouchBaseChannel NOTIFICATION_CENTER;
    public static final DLRCouchBaseChannel PERMISSIONS;
    public static final DLRCouchBaseChannel PHOTOPASS;
    public static final DLRCouchBaseChannel RESORT_UI;
    public static final DLRCouchBaseChannel SEARCH_SUGGESTIONS;
    public static final DLRCouchBaseChannel TODAY;
    public static final DLRCouchBaseChannel TRIPS;
    public static final DLRCouchBaseChannel VIRTUAL_QUEUE;
    private final com.disney.wdpro.dash.couchbase.i.a baseName;
    private final String completeName;
    private final boolean isMultiLanguage;
    private final String name;
    private final String simplifiedName;
    public static final DLRCouchBaseChannel FACILITY_STATUS = new DLRCouchBaseChannel("FACILITY_STATUS", 0, com.disney.wdpro.dash.couchbase.i.a.FACILITY_STATUS, "facilitystatus", "1_0", false);
    public static final DLRCouchBaseChannel ACTIONSHEET = new DLRCouchBaseChannel("ACTIONSHEET", 1, com.disney.wdpro.dash.couchbase.i.a.ACTIONSHEET, "actionsheet", "8_26", true);
    public static final DLRCouchBaseChannel CHECKLIST = new DLRCouchBaseChannel("CHECKLIST", 2, com.disney.wdpro.dash.couchbase.i.a.CHECKLIST, "checklist", "1_0", true);
    public static final DLRCouchBaseChannel USERDATA = new DLRCouchBaseChannel("USERDATA", 3, com.disney.wdpro.dash.couchbase.i.a.USERDATA, "userdata", "1_0.en_us", false);

    private static /* synthetic */ DLRCouchBaseChannel[] $values() {
        return new DLRCouchBaseChannel[]{FACILITY_STATUS, ACTIONSHEET, CHECKLIST, USERDATA, CHARACTERS_APPEARANCES, CHARACTERS_APPEARANCES_V2, BLOCKOUT_DATES, TODAY, CALENDAR, CLOSED_RESTAURANTS, FEATURED_HAPPENINGS, FACILITIES, SEARCH_SUGGESTIONS, CATEGORIES, CATEGORY_LIST, CATEGORY_FILTERS, VIRTUAL_QUEUE, MOBILE_NETWORK, FEATURE_MENU, LINK_TO_ACCOUNT_CHANNEL, DASHBOARD, DASH_SECURE, DASH_SECURE_COMMON, HUB, EXPERIENCE, FOOD_AND_BEVERAGE, MY_PLANS, RESORT_UI, COMMERCE, MAGIC_ACCESS, PHOTOPASS, GLUETEXT, MERLIN, FORECASTED_WAIT_TIME, EXTENDED_CATEGORIES, ANALYTICS_WATCHER_SURVEY, PERMISSIONS, NOTIFICATION_CENTER, CONFIGURATIONS, CONTENT, GLOBAL_NAV, TRIPS};
    }

    static {
        com.disney.wdpro.dash.couchbase.i.a aVar = com.disney.wdpro.dash.couchbase.i.a.CHARACTERS_APPEARANCES;
        CHARACTERS_APPEARANCES = new DLRCouchBaseChannel("CHARACTERS_APPEARANCES", 4, aVar, "characters", "1_0", false);
        CHARACTERS_APPEARANCES_V2 = new DLRCouchBaseChannel("CHARACTERS_APPEARANCES_V2", 5, aVar, "characters", "2_0", true);
        BLOCKOUT_DATES = new DLRCouchBaseChannel("BLOCKOUT_DATES", 6, com.disney.wdpro.dash.couchbase.i.a.BLOCKOUT_DATES, "blockouts", "2_0", true);
        TODAY = new DLRCouchBaseChannel("TODAY", 7, com.disney.wdpro.dash.couchbase.i.a.TODAY, "today", "1_0", false);
        CALENDAR = new DLRCouchBaseChannel("CALENDAR", 8, com.disney.wdpro.dash.couchbase.i.a.CALENDAR, "calendar", "1_0", false);
        CLOSED_RESTAURANTS = new DLRCouchBaseChannel("CLOSED_RESTAURANTS", 9, com.disney.wdpro.dash.couchbase.i.a.CLOSED_RESTAURANTS, "closedrestaurants", "1_0", false);
        FEATURED_HAPPENINGS = new DLRCouchBaseChannel("FEATURED_HAPPENINGS", 10, com.disney.wdpro.dash.couchbase.i.a.FEATURED_HAPPENINGS, "featured-happenings", "1_0", true);
        FACILITIES = new DLRCouchBaseChannel("FACILITIES", 11, com.disney.wdpro.dash.couchbase.i.a.FACILITIES, "facilities", "1_0", true);
        SEARCH_SUGGESTIONS = new DLRCouchBaseChannel("SEARCH_SUGGESTIONS", 12, com.disney.wdpro.dash.couchbase.i.a.SEARCH_SUGGESTIONS, "search_content-page", "1_0", true);
        CATEGORIES = new DLRCouchBaseChannel("CATEGORIES", 13, com.disney.wdpro.dash.couchbase.i.a.CATEGORIES, "categories", "3_0", true);
        CATEGORY_LIST = new DLRCouchBaseChannel("CATEGORY_LIST", 14, com.disney.wdpro.dash.couchbase.i.a.CATEGORY_LIST, "category-list", "2_0", true);
        CATEGORY_FILTERS = new DLRCouchBaseChannel("CATEGORY_FILTERS", 15, com.disney.wdpro.dash.couchbase.i.a.CATEGORY_FILTERS, "category-filters", "2_0", true);
        VIRTUAL_QUEUE = new DLRCouchBaseChannel("VIRTUAL_QUEUE", 16, com.disney.wdpro.dash.couchbase.i.a.VIRTUAL_QUEUE, "virtual-queue_content-page", "1_0", true);
        MOBILE_NETWORK = new DLRCouchBaseChannel("MOBILE_NETWORK", 17, com.disney.wdpro.dash.couchbase.i.a.MOBILE_NETWORK, "mobile-network", "1_0", true);
        FEATURE_MENU = new DLRCouchBaseChannel("FEATURE_MENU", 18, com.disney.wdpro.dash.couchbase.i.a.FEATURE_MENU, "feature-menu", "8_26", true);
        LINK_TO_ACCOUNT_CHANNEL = new DLRCouchBaseChannel("LINK_TO_ACCOUNT_CHANNEL", 19, com.disney.wdpro.dash.couchbase.i.a.LINK_TO_ACCOUNT_CHANNEL, "feature-link-account", "1_0", true);
        DASHBOARD = new DLRCouchBaseChannel("DASHBOARD", 20, com.disney.wdpro.dash.couchbase.i.a.DASHBOARD, "dashboard", "1_0", true);
        DASH_SECURE = new DLRCouchBaseChannel("DASH_SECURE", 21, com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE, "exp", "1_0", true);
        DASH_SECURE_COMMON = new DLRCouchBaseChannel("DASH_SECURE_COMMON", 22, com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE_COMMON, "expcommon", "1_0", false);
        HUB = new DLRCouchBaseChannel("HUB", 23, com.disney.wdpro.dash.couchbase.i.a.HUB, "hub", "1_0", true);
        EXPERIENCE = new DLRCouchBaseChannel("EXPERIENCE", 24, com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE, "experience", "1_0", true);
        FOOD_AND_BEVERAGE = new DLRCouchBaseChannel("FOOD_AND_BEVERAGE", 25, com.disney.wdpro.dash.couchbase.i.a.FOOD_AND_BEVERAGE, "food-and-beverage", "1_0", true);
        MY_PLANS = new DLRCouchBaseChannel("MY_PLANS", 26, com.disney.wdpro.dash.couchbase.i.a.MY_PLANS, "itinerary", "1_0", true);
        RESORT_UI = new DLRCouchBaseChannel("RESORT_UI", 27, null, "e-services", "1_0", true);
        COMMERCE = new DLRCouchBaseChannel("COMMERCE", 28, com.disney.wdpro.dash.couchbase.i.a.COMMERCE, "commerce", "1_0", true);
        MAGIC_ACCESS = new DLRCouchBaseChannel("MAGIC_ACCESS", 29, com.disney.wdpro.dash.couchbase.i.a.MAGIC_ACCESS, "mobile-magic-access", "1_0", true);
        PHOTOPASS = new DLRCouchBaseChannel("PHOTOPASS", 30, com.disney.wdpro.dash.couchbase.i.a.PHOTOPASS, "photopass", "1_0", true);
        GLUETEXT = new DLRCouchBaseChannel("GLUETEXT", 31, com.disney.wdpro.dash.couchbase.i.a.GLUETEXT, "gluetext", "1_0", true);
        MERLIN = new DLRCouchBaseChannel("MERLIN", 32, com.disney.wdpro.dash.couchbase.i.a.MERLIN, "merlin", "1_0", true);
        FORECASTED_WAIT_TIME = new DLRCouchBaseChannel("FORECASTED_WAIT_TIME", 33, com.disney.wdpro.dash.couchbase.i.a.FORECASTED_WAIT_TIME, "forecastedwaittimes", "1_0", true);
        EXTENDED_CATEGORIES = new DLRCouchBaseChannel("EXTENDED_CATEGORIES", 34, com.disney.wdpro.dash.couchbase.i.a.EXTENDED_CATEGORIES, "extended-categories", "1_0", true);
        ANALYTICS_WATCHER_SURVEY = new DLRCouchBaseChannel("ANALYTICS_WATCHER_SURVEY", 35, com.disney.wdpro.dash.couchbase.i.a.ANALYTICS, "analytics", "1_0", true);
        PERMISSIONS = new DLRCouchBaseChannel("PERMISSIONS", 36, com.disney.wdpro.dash.couchbase.i.a.PERMISSIONS, "permissions", "2_0", true);
        NOTIFICATION_CENTER = new DLRCouchBaseChannel("NOTIFICATION_CENTER", 37, com.disney.wdpro.dash.couchbase.i.a.NOTIFICATION_CENTER, "notification-center", "1_0", true);
        CONFIGURATIONS = new DLRCouchBaseChannel("CONFIGURATIONS", 38, com.disney.wdpro.dash.couchbase.i.a.CONFIGURATIONS, "configurations", "1_0", false);
        CONTENT = new DLRCouchBaseChannel("CONTENT", 39, com.disney.wdpro.dash.couchbase.i.a.CONTENT, "content", "1_0", true);
        GLOBAL_NAV = new DLRCouchBaseChannel("GLOBAL_NAV", 40, com.disney.wdpro.dash.couchbase.i.a.GLOBAL_NAV, "global-nav", "1_0", true);
        TRIPS = new DLRCouchBaseChannel("TRIPS", 41, com.disney.wdpro.dash.couchbase.i.a.TRIPS, "trips", "1_0", false);
        $VALUES = $values();
    }

    private DLRCouchBaseChannel(String str, int i, com.disney.wdpro.dash.couchbase.i.a aVar, String str2, String str3, boolean z) {
        super(str, i);
        this.simplifiedName = str2;
        String str4 = String.format("%s.%s", DESTINATION, str2);
        this.name = str4;
        this.completeName = String.format("%s.%s", str4, str3);
        this.isMultiLanguage = z;
        this.baseName = aVar;
    }

    public static DLRCouchBaseChannel valueOf(String str) {
        return (DLRCouchBaseChannel) Enum.valueOf(DLRCouchBaseChannel.class, str);
    }

    public static DLRCouchBaseChannel[] values() {
        return (DLRCouchBaseChannel[]) $VALUES.clone();
    }

    public com.disney.wdpro.dash.couchbase.i.a getBaseName() {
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
