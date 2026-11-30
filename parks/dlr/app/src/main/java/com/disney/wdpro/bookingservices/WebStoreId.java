package com.disney.wdpro.bookingservices;

import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public enum WebStoreId {
    WDW_MOBILE("wdw_mobile", "us"),
    DLR_MOBILE("dlr_mobile", "us"),
    SHDR_MOBILE("shdr_mobile", "cn");

    private static final Map<String, WebStoreId> LOOKUP = q1.t();
    private static final String REQUEST_KEY = "storeId";
    private final String region;
    private final String webStoreId;

    static {
        for (WebStoreId webStoreId : EnumSet.allOf(WebStoreId.class)) {
            s.z(LOOKUP.put(webStoreId.getId(), webStoreId) == null, "webstore id needs to be unique");
        }
    }

    WebStoreId(String str, String str2) {
        this.webStoreId = str;
        this.region = str2;
    }

    public static WebStoreId findById(String str) {
        WebStoreId webStoreId = LOOKUP.get(str);
        if (webStoreId == null) {
            return null;
        }
        return webStoreId;
    }

    public static String getRequestKey() {
        return REQUEST_KEY;
    }

    public static boolean isDLR(WebStoreId webStoreId) {
        return webStoreId == DLR_MOBILE;
    }

    public static boolean isSHDR(WebStoreId webStoreId) {
        return webStoreId == SHDR_MOBILE;
    }

    public static boolean isWDW(WebStoreId webStoreId) {
        return webStoreId == WDW_MOBILE;
    }

    public String getId() {
        return this.webStoreId;
    }

    public String getRegion() {
        return this.region;
    }
}
