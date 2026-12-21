package com.adobe.marketing.mobile.util;

import android.net.Uri;
import com.adobe.marketing.mobile.internal.util.UrlEncoder;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class UrlUtils {
    private UrlUtils() {
    }

    public static boolean isValidUrl(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return false;
        }
        try {
            new URL(str);
            return true;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static String urlEncode(String str) {
        return UrlEncoder.urlEncode(str);
    }

    public static Map<String, String> extractQueryParameters(String str) {
        try {
            HashMap map = new HashMap();
            Uri uri = Uri.parse(str);
            for (String str2 : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(str2);
                if (!StringUtils.isNullOrEmpty(str2) && !StringUtils.isNullOrEmpty(queryParameter)) {
                    map.put(str2, queryParameter);
                }
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }
}
