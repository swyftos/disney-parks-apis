package com.go.disney.disneycruise.util;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkUtils {
    private NetworkUtils() {
    }

    public static String removeWifiSsidQuotationMarks(String str) {
        if (str != null) {
            return str.replaceAll("^\"(.*)\"$", "$1");
        }
        return null;
    }

    public static String getAuthorizationHeaderValue(String str) {
        return "BEARER " + str;
    }
}
