package com.onetrust.otpublishers.headless.gpp.templates;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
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
public final class f {
    public final Context a;

    public f(Context context) {
        this.a = context;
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
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        SharedPreferences sharedPreferences;
        String string;
        SharedPreferences sharedPreferences2;
        String strB;
        try {
            Context context = this.a;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            h hVar2 = null;
            String str = "";
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                    if ("UCPA".equalsIgnoreCase(str)) {
                        strB = b();
                        OTLogger.a("OneTrust", 4, "Gpp - UCPA (Utah) String : " + strB);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_USUT_STRING, strB);
                    }
                    return;
                }
            }
            aVar = aVar;
            if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                if ("UCPA".equalsIgnoreCase(str)) {
                    return;
                }
                strB = b();
                OTLogger.a("OneTrust", 4, "Gpp - UCPA (Utah) String : " + strB);
                if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_USUT_STRING, strB);
                }
            }
        } catch (Exception e) {
            OTLogger.a("OneTrust", 6, "computeUtahString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:59:0x0212  */
    public final String b() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        int i;
        int i2;
        int iA;
        int i3;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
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
        int i4 = (eVar2.b(strOptString) || eVar2.b(strOptString2)) ? 1 : 0;
        boolean zB = eVar2.b(jSONObject2.optString("salePI"));
        boolean zB2 = eVar2.b(jSONObject2.optString("targetedAd"));
        int iA10 = eVar2.a(strOptString);
        int iA11 = eVar2.a(strOptString2);
        int iA12 = eVar2.a(jSONObject2.optString("knownChildSell"));
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            iA5 = eVar2.a(jSONObject2.optString("race"));
            iA6 = eVar2.a(jSONObject2.optString("religion"));
            iA7 = eVar2.a(jSONObject2.optString("sexualOrientation"));
            i = 0;
            iA2 = eVar2.a(jSONObject2.optString("immigration"));
            iA3 = eVar2.a(jSONObject2.optString("health"));
            int iA13 = eVar2.a(jSONObject2.optString("genetic"));
            i2 = 1;
            iA4 = eVar2.a(jSONObject2.optString("biometric"));
            iA = eVar2.a(jSONObject2.optString("geolocation"));
            i3 = iA13;
        } else {
            i = 0;
            i2 = 1;
            iA = 0;
            i3 = 0;
            iA2 = 0;
            iA3 = 0;
            iA4 = 0;
            iA5 = 0;
            iA6 = 0;
            iA7 = 0;
        }
        HashMap map = new HashMap();
        a.a(iA5, map, "sdp1", iA6, "sdp2");
        a.a(iA7, map, "sdp3", iA2, "sdp4");
        a.a(iA3, map, "sdp5", i3, "sdp6");
        a.a(iA4, map, "sdp7", iA, "sdp8");
        String[] strArr = new String[8];
        strArr[i] = "sdp1";
        strArr[i2] = "sdp2";
        strArr[2] = "sdp3";
        strArr[r9] = "sdp4";
        strArr[4] = "sdp5";
        strArr[5] = "sdp6";
        strArr[r3] = "sdp7";
        strArr[7] = "sdp8";
        StringBuilder sbA = com.onetrust.otpublishers.headless.gpp.e.a(map, strArr);
        boolean zContains = sbA.toString().contains(AdobeNotificationTrackingHelper.ACTION_OPENED);
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA14 = com.onetrust.otpublishers.headless.gpp.e.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString3 = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                iA8 = i;
                iA9 = iA8;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString3);
                iA9 = com.onetrust.otpublishers.headless.gpp.e.a(zEquals);
                iA8 = com.onetrust.otpublishers.headless.gpp.e.a(!zEquals);
            }
        } else {
            iA8 = i;
            iA9 = iA8;
        }
        HashMap map2 = new HashMap();
        map2.put("Version", com.onetrust.otpublishers.headless.gpp.g.a(i2, 6));
        map2.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.g.a(i4, 2));
        map2.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB ? 1 : 0, 2));
        map2.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB2 ? 1 : 0, 2));
        map2.put("sensitiveDataProcessingNotice", com.onetrust.otpublishers.headless.gpp.g.a(zContains ? 1 : 0, 2));
        map2.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA10, 2));
        map2.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA11, 2));
        map2.put("knownChildApplicable", com.onetrust.otpublishers.headless.gpp.g.a(iA12, 2));
        map2.put("sensitiveDataOptOut", sbA.toString());
        map2.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.g.a(iA14, 2));
        map2.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.g.a(iA9, 2));
        map2.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.g.a(iA8, 2));
        String[] strArr2 = new String[12];
        strArr2[i] = "Version";
        strArr2[1] = "sharingNotice";
        strArr2[2] = "saleOptOutNotice";
        strArr2[3] = "targetingAdNotice";
        strArr2[4] = "sensitiveDataProcessingNotice";
        strArr2[5] = "saleOptOut";
        strArr2[6] = "targetOptOut";
        strArr2[7] = "sensitiveDataOptOut";
        strArr2[8] = "knownChildApplicable";
        strArr2[9] = "mspaCovered";
        strArr2[10] = "mspaOptOutMode";
        strArr2[11] = "mspaServiceProvMode";
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.f.a(map2, strArr2));
    }
}
