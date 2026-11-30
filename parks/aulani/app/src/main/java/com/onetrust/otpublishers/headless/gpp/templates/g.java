package com.onetrust.otpublishers.headless.gpp.templates;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g {
    public final Context a;

    public g(Context context) {
        this.a = context;
    }

    public static StringBuilder a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.gpp.e eVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (jSONObject.optBoolean("sensitiveDataProcessApplicable")) {
            iA = eVar.a(jSONObject2.optString("race"));
            iA3 = eVar.a(jSONObject2.optString("religion"));
            iA4 = eVar.a(jSONObject2.optString("health"));
            iA5 = eVar.a(jSONObject2.optString("sexualOrientation"));
            iA6 = eVar.a(jSONObject2.optString("immigration"));
            iA7 = eVar.a(jSONObject2.optString("genetic"));
            iA8 = eVar.a(jSONObject2.optString("biometric"));
            iA2 = eVar.a(jSONObject2.optString("geolocation"));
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
        a.a(iA, map, "sdp1", iA3, "sdp2");
        a.a(iA4, map, "sdp3", iA5, "sdp4");
        a.a(iA6, map, "sdp5", iA7, "sdp6");
        a.a(iA8, map, "sdp7", iA2, "sdp8");
        return com.onetrust.otpublishers.headless.gpp.e.a(map, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8"});
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0057  */
    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0061  */
    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    /* JADX WARN: Code duplicated, block: B:55:0x0153  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String b() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        Object[] objArr;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        int iA;
        int iA2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.g.a;
        h hVar = null;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    objArr = false;
                    aVar = null;
                }
            }
            objArr = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                objArr = true;
            } else {
                objArr = false;
                aVar = null;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.g.a && objArr == true) {
            sharedPreferences = aVar;
        } else if (objArr != false) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_GPP_SERVER_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (JSONException e) {
                C0164n.a("GPPStringHandlergetGppData failed :", e, 6, "OneTrust");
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
        com.onetrust.otpublishers.headless.gpp.e eVar2 = new com.onetrust.otpublishers.headless.gpp.e(this.a);
        String strOptString = jSONObject2.optString("salePI");
        String strOptString2 = jSONObject2.optString("targetedAd");
        int i = (eVar2.b(strOptString) || eVar2.b(strOptString2)) ? 1 : 0;
        boolean zB = eVar2.b(jSONObject2.optString("salePI"));
        boolean zB2 = eVar2.b(jSONObject2.optString("targetedAd"));
        int iA3 = eVar2.a(strOptString);
        int iA4 = eVar2.a(strOptString2);
        int iA5 = eVar2.a(jSONObject2.optString("knownChildSell"));
        StringBuilder sbA = a(jSONObject3, jSONObject2, eVar2);
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA6 = com.onetrust.otpublishers.headless.gpp.e.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString3 = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                iA = 0;
                iA2 = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString3);
                iA2 = com.onetrust.otpublishers.headless.gpp.e.a(zEquals);
                iA = com.onetrust.otpublishers.headless.gpp.e.a(!zEquals);
            }
        } else {
            iA = 0;
            iA2 = 0;
        }
        HashMap map = new HashMap();
        map.put("Version", com.onetrust.otpublishers.headless.gpp.g.a(1, 6));
        map.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.g.a(i, 2));
        map.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB ? 1 : 0, 2));
        map.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB2 ? 1 : 0, 2));
        map.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA3, 2));
        map.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA4, 2));
        map.put("knownChildApplicable", com.onetrust.otpublishers.headless.gpp.g.a(iA5, 2));
        map.put("sensitiveDataOptOut", sbA.toString());
        map.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.g.a(iA6, 2));
        map.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.g.a(iA2, 2));
        map.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.g.a(iA, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.f.a(map, new String[]{"Version", "sharingNotice", "saleOptOutNotice", "targetingAdNotice", "saleOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0066 A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00b1, B:26:0x00c0, B:28:0x00d4, B:39:0x012d, B:45:0x013e, B:47:0x0147, B:54:0x0156, B:58:0x0164, B:65:0x0173, B:68:0x017e, B:71:0x0185, B:73:0x01a0, B:30:0x00f1, B:32:0x00f5, B:34:0x0103, B:36:0x0117, B:33:0x00fc, B:25:0x00b9, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:78:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:14:0x006a A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00b1, B:26:0x00c0, B:28:0x00d4, B:39:0x012d, B:45:0x013e, B:47:0x0147, B:54:0x0156, B:58:0x0164, B:65:0x0173, B:68:0x017e, B:71:0x0185, B:73:0x01a0, B:30:0x00f1, B:32:0x00f5, B:34:0x0103, B:36:0x0117, B:33:0x00fc, B:25:0x00b9, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:78:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0071 A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00b1, B:26:0x00c0, B:28:0x00d4, B:39:0x012d, B:45:0x013e, B:47:0x0147, B:54:0x0156, B:58:0x0164, B:65:0x0173, B:68:0x017e, B:71:0x0185, B:73:0x01a0, B:30:0x00f1, B:32:0x00f5, B:34:0x0103, B:36:0x0117, B:33:0x00fc, B:25:0x00b9, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:78:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x008b A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00b1, B:26:0x00c0, B:28:0x00d4, B:39:0x012d, B:45:0x013e, B:47:0x0147, B:54:0x0156, B:58:0x0164, B:65:0x0173, B:68:0x017e, B:71:0x0185, B:73:0x01a0, B:30:0x00f1, B:32:0x00f5, B:34:0x0103, B:36:0x0117, B:33:0x00fc, B:25:0x00b9, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:78:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x013c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0147 A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00b1, B:26:0x00c0, B:28:0x00d4, B:39:0x012d, B:45:0x013e, B:47:0x0147, B:54:0x0156, B:58:0x0164, B:65:0x0173, B:68:0x017e, B:71:0x0185, B:73:0x01a0, B:30:0x00f1, B:32:0x00f5, B:34:0x0103, B:36:0x0117, B:33:0x00fc, B:25:0x00b9, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:78:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:53:0x0154  */
    /* JADX WARN: Code duplicated, block: B:56:0x0162  */
    /* JADX WARN: Code duplicated, block: B:57:0x0163  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x016f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:67:0x017c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:71:0x0185 A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00b1, B:26:0x00c0, B:28:0x00d4, B:39:0x012d, B:45:0x013e, B:47:0x0147, B:54:0x0156, B:58:0x0164, B:65:0x0173, B:68:0x017e, B:71:0x0185, B:73:0x01a0, B:30:0x00f1, B:32:0x00f5, B:34:0x0103, B:36:0x0117, B:33:0x00fc, B:25:0x00b9, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:78:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a0 A[Catch: Exception -> 0x01ad, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ad, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00b1, B:26:0x00c0, B:28:0x00d4, B:39:0x012d, B:45:0x013e, B:47:0x0147, B:54:0x0156, B:58:0x0164, B:65:0x0173, B:68:0x017e, B:71:0x0185, B:73:0x01a0, B:30:0x00f1, B:32:0x00f5, B:34:0x0103, B:36:0x0117, B:33:0x00fc, B:25:0x00b9, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:78:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public final void a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        SharedPreferences sharedPreferences;
        String string;
        SharedPreferences sharedPreferences2;
        String strB;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        try {
            Context context = this.a;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            h hVar2 = null;
            String str = "";
            if (z3) {
                if (z3) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string2);
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                    z = false;
                }
            }
            SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z4) {
                if (z4) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string3 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string3);
                }
                z2 = true;
                new com.onetrust.otpublishers.headless.gpp.c(context);
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences4 = aVar2;
                } else if (z2) {
                    sharedPreferences4 = hVar2;
                }
                if (sharedPreferences4.getBoolean("OT_GPP_IS_ENABLED", false)) {
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    } else {
                        sharedPreferences = sharedPreferences3;
                    }
                    string = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        str = string;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                        sharedPreferences2 = aVar;
                    } else if (z) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                    if (sharedPreferences2.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        str = "USNATIONAL";
                    }
                    if ("CDPA".equalsIgnoreCase(str)) {
                        strB = b();
                        OTLogger.a("OneTrust", 4, "Gpp - CDPA (Virginia) String : " + strB);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_USVA_STRING, strB);
                    }
                    return;
                }
            }
            aVar = aVar;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                hVar2 = new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
                z2 = false;
            }
            new com.onetrust.otpublishers.headless.gpp.c(context);
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z2) {
                    sharedPreferences4 = hVar2;
                }
            } else if (z2) {
                sharedPreferences4 = hVar2;
            }
            if (sharedPreferences4.getBoolean("OT_GPP_IS_ENABLED", false)) {
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z) {
                        sharedPreferences = hVar;
                    } else {
                        sharedPreferences = sharedPreferences3;
                    }
                } else if (z) {
                    sharedPreferences = hVar;
                } else {
                    sharedPreferences = sharedPreferences3;
                }
                string = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    str = string;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                } else if (z) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                if (sharedPreferences2.getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                    str = "USNATIONAL";
                }
                if ("CDPA".equalsIgnoreCase(str)) {
                    return;
                }
                strB = b();
                OTLogger.a("OneTrust", 4, "Gpp - CDPA (Virginia) String : " + strB);
                if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_USVA_STRING, strB);
                }
            }
        } catch (Exception e) {
            OTLogger.a("OneTrust", 6, "computeVirginiaString failed:" + e);
        }
    }
}
