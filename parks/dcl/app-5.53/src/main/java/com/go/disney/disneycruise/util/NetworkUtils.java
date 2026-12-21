package com.go.disney.disneycruise.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
