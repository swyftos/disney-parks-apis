package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import com.bumptech.glide.load.Key;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
                sb.append(NewRelicUtils.NULL_STRING);
            } else {
                sb.append(URLEncoder.encode(strAppendKVPToVisitorIdString, Charset.forName(Key.STRING_CHARSET_NAME).name()));
            }
        } catch (UnsupportedEncodingException | IllegalArgumentException e) {
            sb.append(NewRelicUtils.NULL_STRING);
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
