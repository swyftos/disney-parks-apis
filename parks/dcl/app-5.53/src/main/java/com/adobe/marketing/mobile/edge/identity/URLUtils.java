package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class URLUtils {
    private static final String LOG_SOURCE = "URLUtils";

    URLUtils() {
    }

    static String generateURLVariablesPayload(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        try {
            String strAppendKVPToVisitorIdString = appendKVPToVisitorIdString(appendKVPToVisitorIdString(appendKVPToVisitorIdString(null, "TS", str), "MCMID", str2), "MCORGID", str3);
            sb.append("adobe_mc");
            sb.append("=");
            if (StringUtils.isNullOrEmpty(strAppendKVPToVisitorIdString)) {
                sb.append("null");
            } else {
                sb.append(URLEncoder.encode(strAppendKVPToVisitorIdString, Charset.forName("UTF-8").name()));
            }
        } catch (UnsupportedEncodingException | IllegalArgumentException e) {
            sb.append("null");
            Log.debug("EdgeIdentity", LOG_SOURCE, String.format("Failed to encode urlVariable string: %s", e), new Object[0]);
        }
        return sb.toString();
    }

    static String appendKVPToVisitorIdString(String str, String str2, String str3) {
        if (StringUtils.isNullOrEmpty(str2) || StringUtils.isNullOrEmpty(str3)) {
            return str;
        }
        String str4 = String.format("%s=%s", str2, str3);
        return StringUtils.isNullOrEmpty(str) ? str4 : String.format("%s|%s", str, str4);
    }
}
