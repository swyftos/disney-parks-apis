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
public class e {
    public Context a;

    public e(Context context) {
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
                if ("UCPA".equalsIgnoreCase(str)) {
                    String strB = b();
                    OTLogger.a(4, "OneTrust", "Gpp - UCPA (Utah) String : " + strB);
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.a).edit().putString(OTGppKeys.IAB_GPP_USUT_STRING, strB).apply();
                }
            }
        } catch (Exception e) {
            OTLogger.a(6, "OneTrust", "computeUtahString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x01b1  */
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
        String strOptString = jSONObject2.optString("salePI");
        String strOptString2 = jSONObject2.optString("targetedAd");
        int iA11 = dVar2.a(strOptString, strOptString2);
        boolean zB = dVar2.b(jSONObject2.optString("salePI"));
        boolean zB2 = dVar2.b(jSONObject2.optString("targetedAd"));
        int iA12 = dVar2.a(strOptString);
        int iA13 = dVar2.a(strOptString2);
        int iA14 = dVar2.a(jSONObject2.optString("knownChildSell"));
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            iA2 = dVar2.a(jSONObject2.optString("race"));
            iA4 = dVar2.a(jSONObject2.optString("religion"));
            iA5 = dVar2.a(jSONObject2.optString("sexualOrientation"));
            iA6 = dVar2.a(jSONObject2.optString("immigration"));
            iA7 = dVar2.a(jSONObject2.optString("health"));
            iA3 = dVar2.a(jSONObject2.optString("genetic"));
            iA = dVar2.a(jSONObject2.optString("biometric"));
            iA8 = dVar2.a(jSONObject2.optString("geolocation"));
        } else {
            iA = 0;
            iA2 = 0;
            iA3 = 0;
            iA4 = 0;
            iA5 = 0;
            iA6 = 0;
            iA7 = 0;
            iA8 = 0;
        }
        HashMap map = new HashMap();
        map.put("sdp1", Integer.valueOf(iA2));
        map.put("sdp2", Integer.valueOf(iA4));
        map.put("sdp3", Integer.valueOf(iA5));
        map.put("sdp4", Integer.valueOf(iA6));
        map.put("sdp5", Integer.valueOf(iA7));
        map.put("sdp6", Integer.valueOf(iA3));
        map.put("sdp7", Integer.valueOf(iA));
        map.put("sdp8", Integer.valueOf(iA8));
        StringBuilder sbA = com.onetrust.otpublishers.headless.gpp.d.a(map, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8"});
        boolean zContains = sbA.toString().contains("1");
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA15 = dVar2.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString3 = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                iA9 = 0;
                iA10 = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString3);
                iA10 = dVar2.a(zEquals);
                iA9 = dVar2.a(!zEquals);
            }
        } else {
            iA9 = 0;
            iA10 = 0;
        }
        HashMap map2 = new HashMap();
        map2.put(ArmoredOutputStream.VERSION_HDR, com.onetrust.otpublishers.headless.gpp.f.a(1, 6));
        map2.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.f.a(iA11, 2));
        map2.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB ? 1 : 0, 2));
        map2.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB2 ? 1 : 0, 2));
        map2.put("sensitiveDataProcessingNotice", com.onetrust.otpublishers.headless.gpp.f.a(zContains ? 1 : 0, 2));
        map2.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA12, 2));
        map2.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA13, 2));
        map2.put("knownChildApplicable", com.onetrust.otpublishers.headless.gpp.f.a(iA14, 2));
        map2.put("sensitiveDataOptOut", sbA.toString());
        map2.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.f.a(iA15, 2));
        map2.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.f.a(iA10, 2));
        map2.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.f.a(iA9, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.e.a(map2, new String[]{ArmoredOutputStream.VERSION_HDR, "sharingNotice", "saleOptOutNotice", "targetingAdNotice", "sensitiveDataProcessingNotice", "saleOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
