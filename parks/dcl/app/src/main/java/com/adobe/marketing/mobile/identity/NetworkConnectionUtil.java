package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.util.StringUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.twilio.voice.EventGroupType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class NetworkConnectionUtil {
    static final String HTTP_HEADER_CONTENT_TYPE_WWW_FORM_URLENCODED = "application/x-www-form-urlencoded";
    static final String HTTP_HEADER_KEY_CONTENT_TYPE = "Content-Type";
    static ArrayList<Integer> recoverableNetworkErrorCodes = new ArrayList<>(Arrays.asList(408, 504, Integer.valueOf(C4Constants.HttpError.SERVICE_UNAVAILABLE)));

    private NetworkConnectionUtil() {
    }

    static Map<String, String> getHeaders(boolean z) {
        return getHeaders(z, null);
    }

    static Map<String, String> getHeaders(boolean z, String str) {
        HashMap map = new HashMap();
        if (!z) {
            map.put(EventGroupType.CONNECTION_EVENT_GROUP, "close");
        }
        if (StringUtils.isNullOrEmpty(str)) {
            str = "application/x-www-form-urlencoded";
        }
        map.put("Content-Type", str);
        return map;
    }
}
