package com.onetrust.otpublishers.headless.gpp.g;

import android.content.Context;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public Context a;

    public a(Context context) {
        this.a = context;
    }

    public static Map<String, Integer> a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.gpp.d dVar) {
        int iA;
        int iA2;
        if (jSONObject.optBoolean("knownChildApplicable")) {
            iA = dVar.a(jSONObject2.optString("knownChildSell"));
            iA2 = dVar.a(jSONObject2.optString("knownChildSharePI"));
        } else {
            iA = 0;
            iA2 = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iA));
        map.put("knownChildShare", Integer.valueOf(iA2));
        return map;
    }

    public static void a(Map<String, Integer> map, StringBuilder sb, String[] strArr) {
        for (String str : strArr) {
            Integer num = map.get(str);
            if (num != null) {
                sb.append(com.onetrust.otpublishers.headless.gpp.f.a(num.intValue(), 2));
            }
        }
    }

    public void a() {
        try {
            com.onetrust.otpublishers.headless.gpp.d dVar = new com.onetrust.otpublishers.headless.gpp.d(this.a);
            if (dVar.c("CPRA") && dVar.c("CCPA")) {
                return;
            }
            String strB = b();
            OTLogger.a(4, "OneTrust", "Gpp - California/CPRA String : " + strB);
            if (com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                return;
            }
            PreferenceManager.getDefaultSharedPreferences(this.a).edit().putString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, strB).apply();
        } catch (Exception e) {
            OTLogger.a(6, "OneTrust", "compute California/CPRA String failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x01dd  */
    public final String b() {
        JSONObject jSONObject;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.gpp.b(context);
        String string = dVar.a().getString("OT_GPP_SERVER_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "GPPStringHandlergetGppData failed :" + e);
                jSONObject = new JSONObject();
            }
        }
        if (!jSONObject.has("categoryIds")) {
            return "";
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("categoryIds");
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has(OTVendorListMode.GENERAL) && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.getJSONObject(OTVendorListMode.GENERAL))) {
            jSONObject3 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
            return "";
        }
        com.onetrust.otpublishers.headless.gpp.d dVar2 = new com.onetrust.otpublishers.headless.gpp.d(this.a);
        boolean zB = dVar2.b(jSONObject2.optString("sharePI"));
        boolean zB2 = dVar2.b(jSONObject2.optString("salePI"));
        int iA12 = dVar2.a(jSONObject2.optString("salePI"));
        int iA13 = dVar2.a(jSONObject2.optString("sharePI"));
        int iA14 = dVar2.a(jSONObject2.optString("personalData"));
        Map<String, Integer> mapA = a(jSONObject3, jSONObject2, dVar2);
        StringBuilder sb = new StringBuilder();
        a(mapA, sb, new String[]{"knownChildSell", "knownChildShare"});
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            iA2 = dVar2.a(jSONObject2.optString("sensitivePI"));
            iA4 = dVar2.a(jSONObject2.optString("sensitiveSI"));
            iA5 = dVar2.a(jSONObject2.optString("geolocation"));
            iA6 = dVar2.a(jSONObject2.optString("rrepInfo"));
            iA3 = dVar2.a(jSONObject2.optString("communication"));
            iA7 = dVar2.a(jSONObject2.optString("genetic"));
            iA8 = dVar2.a(jSONObject2.optString("biometric"));
            iA = dVar2.a(jSONObject2.optString("health"));
            iA9 = dVar2.a(jSONObject2.optString("sexualOrientation"));
        } else {
            iA = 0;
            iA2 = 0;
            iA3 = 0;
            iA4 = 0;
            iA5 = 0;
            iA6 = 0;
            iA7 = 0;
            iA8 = 0;
            iA9 = 0;
        }
        HashMap map = new HashMap();
        map.put("sdp1", Integer.valueOf(iA2));
        map.put("sdp2", Integer.valueOf(iA4));
        map.put("sdp3", Integer.valueOf(iA5));
        map.put("sdp4", Integer.valueOf(iA6));
        map.put("sdp5", Integer.valueOf(iA3));
        map.put("sdp6", Integer.valueOf(iA7));
        map.put("sdp7", Integer.valueOf(iA8));
        map.put("sdp8", Integer.valueOf(iA));
        map.put("sdp9", Integer.valueOf(iA9));
        StringBuilder sbA = com.onetrust.otpublishers.headless.gpp.d.a(map, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8", "sdp9"});
        boolean zContains = sbA.toString().contains("1");
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA15 = dVar2.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                iA10 = 0;
                iA11 = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString);
                iA11 = dVar2.a(zEquals);
                iA10 = dVar2.a(!zEquals);
            }
        } else {
            iA10 = 0;
            iA11 = 0;
        }
        HashMap map2 = new HashMap();
        map2.put(ArmoredOutputStream.VERSION_HDR, com.onetrust.otpublishers.headless.gpp.f.a(1, 6));
        map2.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB2 ? 1 : 0, 2));
        map2.put("sharingOptOutNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB ? 1 : 0, 2));
        map2.put("sensitiveDataLimitNotice", com.onetrust.otpublishers.headless.gpp.f.a(zContains ? 1 : 0, 2));
        map2.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA12, 2));
        map2.put("sharingOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA13, 2));
        map2.put("sensitiveDataOptOut", sbA.toString());
        map2.put("knownChildApplicable", sb.toString());
        map2.put("personalData", com.onetrust.otpublishers.headless.gpp.f.a(iA14, 2));
        map2.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.f.a(iA15, 2));
        map2.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.f.a(iA11, 2));
        map2.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.f.a(iA10, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.e.a(map2, new String[]{ArmoredOutputStream.VERSION_HDR, "saleOptOutNotice", "sharingOptOutNotice", "sensitiveDataLimitNotice", "saleOptOut", "sharingOptOut", "sensitiveDataOptOut", "knownChildApplicable", "personalData", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
