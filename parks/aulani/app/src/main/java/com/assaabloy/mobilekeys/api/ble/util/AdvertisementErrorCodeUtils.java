package com.assaabloy.mobilekeys.api.ble.util;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AdvertisementErrorCodeUtils {
    private AdvertisementErrorCodeUtils() {
    }

    public static String asString(int i) {
        if (i == 0) {
            return "success";
        }
        if (i == 1) {
            return "data too large (> 31 bytes)";
        }
        if (i == 2) {
            return "too many advertisers";
        }
        if (i == 3) {
            return "already started";
        }
        if (i != 4) {
            return i != 5 ? "Unknown" : "feature unsupported on platform";
        }
        return "internal error";
    }
}
