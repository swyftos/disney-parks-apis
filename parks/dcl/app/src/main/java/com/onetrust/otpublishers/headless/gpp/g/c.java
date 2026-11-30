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
public class c {
    public Context a;

    public c(Context context) {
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
                if ("CTDPA".equalsIgnoreCase(str)) {
                    String strB = b();
                    OTLogger.a(4, "OneTrust", "Gpp - CTDPA (Connecticut) String : " + strB);
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strB)) {
                        return;
                    }
                    PreferenceManager.getDefaultSharedPreferences(this.a).edit().putString(OTGppKeys.IAB_GPP_USCT_STRING, strB).apply();
                }
            }
        } catch (Exception e) {
            OTLogger.a(6, "OneTrust", "computeConnecticutString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0109  */
    public final String b() {
        JSONObject jSONObject;
        int i;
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
        int iA = dVar2.a(strOptString, strOptString2);
        boolean zB = dVar2.b(jSONObject2.optString("salePI"));
        boolean zB2 = dVar2.b(jSONObject2.optString("targetedAd"));
        int iA2 = dVar2.a(strOptString);
        int iA3 = dVar2.a(strOptString2);
        Map<String, Integer> mapA = a.a(jSONObject3, jSONObject2, dVar2);
        int iA4 = 0;
        ((HashMap) mapA).put("KNOWN_CHILD_PROCESS", Integer.valueOf(jSONObject3.optBoolean("knownChildApplicable") ? dVar2.a(jSONObject2.optString("KNOWN_CHILD_PROCESS")) : 0));
        StringBuilder sb = new StringBuilder();
        a.a(mapA, sb, new String[]{"KNOWN_CHILD_PROCESS", "knownChildSell", "knownChildShare"});
        StringBuilder sbA = f.a(jSONObject3, jSONObject2, dVar2);
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA5 = dVar2.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString3 = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                i = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString3);
                int iA6 = dVar2.a(zEquals);
                iA4 = dVar2.a(!zEquals);
                i = iA6;
            }
        } else {
            i = 0;
        }
        HashMap map = new HashMap();
        map.put(ArmoredOutputStream.VERSION_HDR, com.onetrust.otpublishers.headless.gpp.f.a(1, 6));
        map.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.f.a(iA, 2));
        map.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB ? 1 : 0, 2));
        map.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.f.a(zB2 ? 1 : 0, 2));
        map.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA2, 2));
        map.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.f.a(iA3, 2));
        map.put("sensitiveDataOptOut", sbA.toString());
        map.put("knownChildApplicable", sb.toString());
        map.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.f.a(iA5, 2));
        map.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.f.a(i, 2));
        map.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.f.a(iA4, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.e.a(map, new String[]{ArmoredOutputStream.VERSION_HDR, "sharingNotice", "saleOptOutNotice", "targetingAdNotice", "saleOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
