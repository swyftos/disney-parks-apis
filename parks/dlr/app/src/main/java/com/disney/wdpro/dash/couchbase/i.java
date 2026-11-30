package com.disney.wdpro.dash.couchbase;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface i {

    public enum a {
        ACTIONSHEET,
        FACILITY_STATUS,
        CHARACTERS_APPEARANCES,
        BLOCKOUT_DATES,
        TODAY,
        CALENDAR,
        CLOSED_RESTAURANTS,
        FEATURED_HAPPENINGS,
        FACILITIES,
        SEARCH_SUGGESTIONS,
        CATEGORIES,
        CATEGORY_LIST,
        CATEGORY_FILTERS,
        VIRTUAL_QUEUE,
        MOBILE_NETWORK,
        FEATURE_MENU,
        LINK_TO_ACCOUNT_CHANNEL,
        DASHBOARD,
        DASH_SECURE,
        DASH_SECURE_COMMON,
        HUB,
        EXPERIENCE,
        FOOD_AND_BEVERAGE,
        MAGIC_ACCESS,
        MERLIN,
        MY_PLANS,
        PHOTOPASS,
        COMMERCE,
        FORECASTED_WAIT_TIME,
        PERMISSIONS,
        GLUETEXT,
        EXTENDED_CATEGORIES,
        CHECKLIST,
        USERDATA,
        ANALYTICS,
        NOTIFICATION_CENTER,
        CONFIGURATIONS,
        CONTENT,
        GLOBAL_NAV,
        TRIPS
    }

    default a getBaseName() {
        return null;
    }

    String getCompleteName();

    String getName();

    default String getSimplifiedName() {
        return getName();
    }

    default boolean isChannelNameEqualsTo(String str) {
        return getName().equalsIgnoreCase(str);
    }

    boolean isMultiLanguage();
}
