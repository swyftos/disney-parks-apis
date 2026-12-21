package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class NetworkConnectionUtil {
    static final String HTTP_HEADER_CONTENT_TYPE_WWW_FORM_URLENCODED = "application/x-www-form-urlencoded";
    static final String HTTP_HEADER_KEY_CONTENT_TYPE = "Content-Type";
    static ArrayList<Integer> recoverableNetworkErrorCodes = new ArrayList<>(Arrays.asList(408, 504, 503));

    private NetworkConnectionUtil() {
    }

    static Map<String, String> getHeaders(boolean z) {
        return getHeaders(z, null);
    }

    static Map<String, String> getHeaders(boolean z, String str) {
        HashMap map = new HashMap();
        if (!z) {
            map.put("connection", "close");
        }
        if (StringUtils.isNullOrEmpty(str)) {
            str = "application/x-www-form-urlencoded";
        }
        map.put("Content-Type", str);
        return map;
    }
}
