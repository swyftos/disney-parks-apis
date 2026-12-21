package com.disney.wdpro.dash.couchbase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface CouchBaseChannel {

    public enum BaseChannelName {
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
        CONFIGURATIONS
    }

    default BaseChannelName getBaseName() {
        return null;
    }

    String getCompleteName();

    boolean isMultiLanguage();
}
