package com.twilio.voice;

import android.util.Base64;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class AccessTokenParser {
    private static final Logger logger = Logger.getLogger(AccessTokenParser.class);
    final String twilioVoiceHomeRegionSpecifier = "twr";
    final int numberOfSegmentsInAccessToken = 3;
    final int numberOfSegmentsInridgeToken = 5;
    String rawToken = null;
    String homeRegion = null;

    AccessTokenParser(String str) throws AccessTokenParseException {
        parse(str);
    }

    String getHomeRegion() {
        return this.homeRegion;
    }

    void parse(String str) throws AccessTokenParseException {
        this.rawToken = str;
        if (str != null) {
            String[] strArrSplit = str.trim().split("\\.");
            if (strArrSplit.length != 3 && strArrSplit.length != 5) {
                throw new AccessTokenParseException("Access token must have 3 or 5 segments");
            }
            for (int i = 0; i < strArrSplit.length; i++) {
                strArrSplit[i] = new String(Base64.decode(strArrSplit[i].getBytes(), 8));
            }
            extractHeader(strArrSplit[0]);
        }
    }

    void extractHeader(String str) {
        logger.i("JWT token HEADER: " + str);
        String[] strArrSplit = str.replace("{", "").replace("}", "").split(",");
        HashMap map = new HashMap();
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].split(":");
            map.put(strArrSplit2[0].replace("\"", ""), strArrSplit2[1].replace("\"", ""));
        }
        String str2 = (String) map.get("twr");
        this.homeRegion = str2;
        if (str2 == null || !str2.equalsIgnoreCase(SafeJsonPrimitive.NULL_STRING)) {
            return;
        }
        this.homeRegion = null;
    }
}
