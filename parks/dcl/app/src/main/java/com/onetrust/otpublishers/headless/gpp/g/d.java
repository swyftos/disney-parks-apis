package com.onetrust.otpublishers.headless.gpp.g;

import android.content.Context;
import android.preference.PreferenceManager;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashMap;
import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    public Context a;

    public d(Context context) {
        this.a = context;
    }

    public void a() {
        String str = "";
        try {
            Context context = this.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
            com.onetrust.otpublishers.headless.Internal.Preferences.d dVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
            new com.onetrust.otpublishers.headless.gpp.b(context);
            if (dVar2.a().getBoolean("OT_GPP_IS_ENABLED", false)) {
                String string = dVar.a().getString("OT_TEMPLATE_TYPE", "");
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                    str = string;
                }
                if (dVar.a().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    str = "USNATIONAL";
                }
                if ("USNATIONAL".equalsIgnoreCase(str)) {
                    String strB = b();
                    OTLogger.a(4, "OneTrust", "Gpp - US NATIONAL String : " + strB);
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.a).edit().putString(OTGppKeys.IAB_GPP_US_NAT_STRING, strB).apply();
                }
            }
        } catch (Exception e) {
            OTLogger.a(6, "OneTrust", "computeUSNationalString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0298  */
    public final String b() {
        JSONObject jSONObject;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int i;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        int iA13;
        int iA14;
        int iA15;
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
        boolean zB3 = dVar2.b(jSONObject2.optString("targetedAd"));
        int iA16 = dVar2.a(jSONObject2.optString("salePI"));
        int iA17 = dVar2.a(jSONObject2.optString("sharePI"));
        int iA18 = dVar2.a(jSONObject2.optString("targetedAd"));
        int iA19 = dVar2.a(jSONObject2.optString("personalData"));
        if (jSONObject3.optBoolean("knownChildApplicable")) {
            iA = dVar2.a(jSONObject2.optString("personalDataConsentAboveAge"));
            iA2 = dVar2.a(jSONObject2.optString("personalDataConsentBelowAge"));
        } else {
            iA = 0;
            iA2 = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iA));
        map.put("knownChildShare", Integer.valueOf(iA2));
        StringBuilder sb = new StringBuilder();
        String[] strArr = {"knownChildSell", "knownChildShare"};
        int i2 = 0;
        while (i2 < 2) {
            Integer num = (Integer) map.get(strArr[i2]);
            if (num != null) {
                sb.append(com.onetrust.otpublishers.headless.gpp.f.a(num.intValue(), 2));
            }
            i2++;
            map = map;
        }
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            int iA20 = dVar2.a(jSONObject2.optString("race"));
            iA4 = dVar2.a(jSONObject2.optString("religion"));
            iA5 = dVar2.a(jSONObject2.optString("health"));
            i = iA20;
            iA6 = dVar2.a(jSONObject2.optString("sexualOrientation"));
            iA7 = dVar2.a(jSONObject2.optString("immigration"));
            iA8 = dVar2.a(jSONObject2.optString("genetic"));
            iA9 = dVar2.a(jSONObject2.optString("biometric"));
            iA10 = dVar2.a(jSONObject2.optString("geolocation"));
            iA11 = dVar2.a(jSONObject2.optString("sensitivePI"));
            iA12 = dVar2.a(jSONObject2.optString("sensitiveSI"));
            iA3 = dVar2.a(jSONObject2.optString("unionMembership"));
            iA13 = dVar2.a(jSONObject2.optString("communication"));
        } else {
            iA3 = 0;
            iA4 = 0;
            iA5 = 0;
            i = 0;
            iA6 = 0;
            iA7 = 0;
            iA8 = 0;
            iA9 = 0;
            iA10 = 0;
            iA11 = 0;
            iA12 = 0;
            iA13 = 0;
        }
        HashMap map2 = new HashMap();
        map2.put("sdp1", Integer.valueOf(i));
        map2.put("sdp2", Integer.valueOf(iA4));
        map2.put("sdp3", Integer.valueOf(iA5));
        map2.put("sdp4", Integer.valueOf(iA6));
        map2.put("sdp5", Integer.valueOf(iA7));
        map2.put("sdp6", Integer.valueOf(iA8));
        map2.put("sdp7", Integer.valueOf(iA9));
        map2.put("sdp8", Integer.valueOf(iA10));
        map2.put("sdp9", Integer.valueOf(iA11));
        map2.put("sdp10", Integer.valueOf(iA12));
        map2.put("sdp11", Integer.valueOf(iA3));
        map2.put("sdp12", Integer.valueOf(iA13));
        StringBuilder sbA = com.onetrust.otpublishers.headless.gpp.d.a(map2, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8", "sdp9", "sdp10", "sdp11", "sdp12"});
        boolean zContains = sbA.toString().contains("1");
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA21 = dVar2.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                iA14 = 0;
                iA15 = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString);
                iA15 = dVar2.a(zEquals);
                iA14 = dVar2.a(!zEquals);
            }
        } else {
            iA14 = 0;
            iA15 = 0;
        }
        HashMap map3 = new HashMap();
        map3.put(ArmoredOutputStream.VERSION_HDR, com.onetrust.otpublishers.headless.gpp.f.a(1, 6));
        map3.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB ? 1 : 0, 2));
        map3.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB2 ? 1 : 0, 2));
        map3.put("sharingOptOutNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB ? 1 : 0, 2));
        map3.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB3 ? 1 : 0, 2));
        map3.put("sensitiveDataProcessingNotice", com.onetrust.otpublishers.headless.gpp.f.a(zContains ? 1 : 0, 2));
        map3.put("sensitiveDataLimitNotice", com.onetrust.otpublishers.headless.gpp.f.a(zContains ? 1 : 0, 2));
        map3.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA16, 2));
        map3.put("sharingOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA17, 2));
        map3.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA18, 2));
        map3.put("personalData", com.onetrust.otpublishers.headless.gpp.f.a(iA19, 2));
        map3.put("knownChildApplicable", sb.toString());
        map3.put("sensitiveDataOptOut", sbA.toString());
        map3.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.f.a(iA21, 2));
        map3.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.f.a(iA15, 2));
        map3.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.f.a(iA14, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.e.a(map3, new String[]{ArmoredOutputStream.VERSION_HDR, "sharingNotice", "saleOptOutNotice", "sharingOptOutNotice", "targetingAdNotice", "sensitiveDataProcessingNotice", "sensitiveDataLimitNotice", "saleOptOut", "sharingOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "personalData", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
