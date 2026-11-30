package com.disney.wdpro.profile_ui;

import com.google.common.collect.Maps;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AnalyticsConstants {
    public static final String DASHBOARD_LINK_CATEGORY = "Dashboard";
    public static final String DETAIL_REFURB = "refurb";
    public static final String ENTITY_TYPE = "entity.type";
    public static final String FINDER_LINK_CATEGORY = "Finder";
    public static final String FINDER_VIEW_TYPE = "view.type";
    public static final String LINK_CATEGORY = "link.category";
    public static final String LOCATION = "location";
    public static final String MAP_ZOOM_LEVEL = "zoom.level";
    public static final String ONE_SOURCE_ID = "oneSourceId";
    public static final String PAGE_DETAIL_NAME = "page.detailName";
    public static final String SIGN_IN_LINK_CATEGORY = "SignIn";
    public static final Map.Entry<String, String> FINDER_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry("link.category", "Finder");
    public static final String ABOUT_LINK_CATEGORY = "About";
    public static final Map.Entry<String, String> ABOUT_LINK_CATEGORY_CONTEXT_ENTRY = Maps.immutableEntry("link.category", ABOUT_LINK_CATEGORY);

    private AnalyticsConstants() {
    }

    public static String getBooleanAsString(boolean z) {
        return z ? "1" : "0";
    }
}
