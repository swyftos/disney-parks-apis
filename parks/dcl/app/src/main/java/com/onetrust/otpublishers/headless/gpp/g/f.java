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
public class f {
    public Context a;

    public f(Context context) {
        this.a = context;
    }

    public static StringBuilder a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.gpp.d dVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (jSONObject.optBoolean("sensitiveDataProcessApplicable")) {
            iA = dVar.a(jSONObject2.optString("race"));
            iA3 = dVar.a(jSONObject2.optString("religion"));
            iA4 = dVar.a(jSONObject2.optString("health"));
            iA5 = dVar.a(jSONObject2.optString("sexualOrientation"));
            iA6 = dVar.a(jSONObject2.optString("immigration"));
            iA7 = dVar.a(jSONObject2.optString("genetic"));
            iA8 = dVar.a(jSONObject2.optString("biometric"));
            iA2 = dVar.a(jSONObject2.optString("geolocation"));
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
        map.put("sdp1", Integer.valueOf(iA));
        map.put("sdp2", Integer.valueOf(iA3));
        map.put("sdp3", Integer.valueOf(iA4));
        map.put("sdp4", Integer.valueOf(iA5));
        map.put("sdp5", Integer.valueOf(iA6));
        map.put("sdp6", Integer.valueOf(iA7));
        map.put("sdp7", Integer.valueOf(iA8));
        map.put("sdp8", Integer.valueOf(iA2));
        return com.onetrust.otpublishers.headless.gpp.d.a(map, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8"});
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
                if ("CDPA".equalsIgnoreCase(str)) {
                    String strB = b();
                    OTLogger.a(4, "OneTrust", "Gpp - CDPA (Virginia) String : " + strB);
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.a).edit().putString(OTGppKeys.IAB_GPP_USVA_STRING, strB).apply();
                }
            }
        } catch (Exception e) {
            OTLogger.a(6, "OneTrust", "computeVirginiaString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00db  */
    public final String b() {
        JSONObject jSONObject;
        int iA;
        int iA2;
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
        int iA3 = dVar2.a(strOptString, strOptString2);
        boolean zB = dVar2.b(jSONObject2.optString("salePI"));
        boolean zB2 = dVar2.b(jSONObject2.optString("targetedAd"));
        int iA4 = dVar2.a(strOptString);
        int iA5 = dVar2.a(strOptString2);
        int iA6 = dVar2.a(jSONObject2.optString("knownChildSell"));
        StringBuilder sbA = a(jSONObject3, jSONObject2, dVar2);
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA7 = dVar2.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString3 = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                iA = 0;
                iA2 = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString3);
                iA = dVar2.a(zEquals);
                iA2 = dVar2.a(!zEquals);
            }
        } else {
            iA = 0;
            iA2 = 0;
        }
        HashMap map = new HashMap();
        map.put(ArmoredOutputStream.VERSION_HDR, com.onetrust.otpublishers.headless.gpp.f.a(1, 6));
        map.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.f.a(iA3, 2));
        map.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB ? 1 : 0, 2));
        map.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB2 ? 1 : 0, 2));
        map.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA4, 2));
        map.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA5, 2));
        map.put("knownChildApplicable", com.onetrust.otpublishers.headless.gpp.f.a(iA6, 2));
        map.put("sensitiveDataOptOut", sbA.toString());
        map.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.f.a(iA7, 2));
        map.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.f.a(iA, 2));
        map.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.f.a(iA2, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.e.a(map, new String[]{ArmoredOutputStream.VERSION_HDR, "sharingNotice", "saleOptOutNotice", "targetingAdNotice", "saleOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
