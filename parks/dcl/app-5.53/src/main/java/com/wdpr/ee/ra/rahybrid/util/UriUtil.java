package com.wdpr.ee.ra.rahybrid.util;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UriUtil {
    public static Uri replaceTokensFromUrl(String str, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return Uri.parse(str);
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str = str.replaceAll("\\{" + entry.getKey() + "\\}", entry.getValue());
        }
        return Uri.parse(str);
    }
}
