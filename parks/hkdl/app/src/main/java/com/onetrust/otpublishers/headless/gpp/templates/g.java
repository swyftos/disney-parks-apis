package com.onetrust.otpublishers.headless.gpp.templates;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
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
        return com.onetrust.otpublishers.headless.gpp.e.c(map, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8"});
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006a A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00b3, B:28:0x00c2, B:30:0x00d6, B:41:0x012e, B:47:0x013f, B:49:0x0148, B:56:0x0157, B:60:0x0165, B:67:0x0174, B:70:0x017f, B:73:0x0186, B:75:0x01a0, B:33:0x00f4, B:35:0x00f8, B:37:0x0106, B:39:0x011a, B:36:0x00ff, B:27:0x00bb, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:17:0x006e A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00b3, B:28:0x00c2, B:30:0x00d6, B:41:0x012e, B:47:0x013f, B:49:0x0148, B:56:0x0157, B:60:0x0165, B:67:0x0174, B:70:0x017f, B:73:0x0186, B:75:0x01a0, B:33:0x00f4, B:35:0x00f8, B:37:0x0106, B:39:0x011a, B:36:0x00ff, B:27:0x00bb, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00b3, B:28:0x00c2, B:30:0x00d6, B:41:0x012e, B:47:0x013f, B:49:0x0148, B:56:0x0157, B:60:0x0165, B:67:0x0174, B:70:0x017f, B:73:0x0186, B:75:0x01a0, B:33:0x00f4, B:35:0x00f8, B:37:0x0106, B:39:0x011a, B:36:0x00ff, B:27:0x00bb, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00b3, B:28:0x00c2, B:30:0x00d6, B:41:0x012e, B:47:0x013f, B:49:0x0148, B:56:0x0157, B:60:0x0165, B:67:0x0174, B:70:0x017f, B:73:0x0186, B:75:0x01a0, B:33:0x00f4, B:35:0x00f8, B:37:0x0106, B:39:0x011a, B:36:0x00ff, B:27:0x00bb, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00b3, B:28:0x00c2, B:30:0x00d6, B:41:0x012e, B:47:0x013f, B:49:0x0148, B:56:0x0157, B:60:0x0165, B:67:0x0174, B:70:0x017f, B:73:0x0186, B:75:0x01a0, B:33:0x00f4, B:35:0x00f8, B:37:0x0106, B:39:0x011a, B:36:0x00ff, B:27:0x00bb, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:64:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0170  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0185  */
    /* JADX WARN: Code duplicated, block: B:73:0x0186 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00b3, B:28:0x00c2, B:30:0x00d6, B:41:0x012e, B:47:0x013f, B:49:0x0148, B:56:0x0157, B:60:0x0165, B:67:0x0174, B:70:0x017f, B:73:0x0186, B:75:0x01a0, B:33:0x00f4, B:35:0x00f8, B:37:0x0106, B:39:0x011a, B:36:0x00ff, B:27:0x00bb, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a0 A[Catch: Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00b3, B:28:0x00c2, B:30:0x00d6, B:41:0x012e, B:47:0x013f, B:49:0x0148, B:56:0x0157, B:60:0x0165, B:67:0x0174, B:70:0x017f, B:73:0x0186, B:75:0x01a0, B:33:0x00f4, B:35:0x00f8, B:37:0x0106, B:39:0x011a, B:36:0x00ff, B:27:0x00bb, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0186, please report this as an issue */
    public final void b() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        SharedPreferences sharedPreferences;
        String string;
        SharedPreferences sharedPreferences2;
        String strC;
        try {
            Context context = this.a;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            h hVar2 = null;
            String str = "";
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string2);
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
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
            boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z4) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string3 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string3);
                }
                z2 = true;
                new com.onetrust.otpublishers.headless.gpp.c(context);
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences4 = aVar2;
                } else if (z2) {
                    sharedPreferences4 = hVar2;
                }
                if (sharedPreferences4.getBoolean("OT_GPP_IS_ENABLED", false)) {
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    } else {
                        sharedPreferences = sharedPreferences3;
                    }
                    string = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        str = string;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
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
                        strC = c();
                        OTLogger.a("OneTrust", 4, "Gpp - CDPA (Virginia) String : " + strC);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strC)) {
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).d(OTGppKeys.IAB_GPP_USVA_STRING, strC);
                    }
                    return;
                }
            }
            aVar = aVar;
            if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                hVar2 = new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
                z2 = false;
            }
            new com.onetrust.otpublishers.headless.gpp.c(context);
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z2) {
                    sharedPreferences4 = hVar2;
                }
            } else if (z2) {
                sharedPreferences4 = hVar2;
            }
            if (sharedPreferences4.getBoolean("OT_GPP_IS_ENABLED", false)) {
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    str = string;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                strC = c();
                OTLogger.a("OneTrust", 4, "Gpp - CDPA (Virginia) String : " + strC);
                if (com.onetrust.otpublishers.headless.Internal.d.v(strC)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).d(OTGppKeys.IAB_GPP_USVA_STRING, strC);
                }
            }
        } catch (Exception e) {
            OTLogger.a("OneTrust", 6, "computeVirginiaString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0057  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0061  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:55:0x0157  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String c() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        Object[] objArr;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        int i;
        Context context = this.a;
        int iB = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        h hVar = null;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    objArr = false;
                    aVar = null;
                }
            }
            objArr = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                objArr = true;
            } else {
                objArr = false;
                aVar = null;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.h.a && objArr == true) {
            sharedPreferences = aVar;
        } else if (objArr != false) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_GPP_SERVER_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (JSONException e) {
                g0.a("GPPStringHandlergetGppData failed :", e, 6, "OneTrust");
                jSONObject = new JSONObject();
            }
        }
        if (!jSONObject.has("categoryIds")) {
            return "";
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("categoryIds");
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has(OTVendorListMode.GENERAL) && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject.getJSONObject(OTVendorListMode.GENERAL))) {
            jSONObject3 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
        }
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
            return "";
        }
        com.onetrust.otpublishers.headless.gpp.e eVar2 = new com.onetrust.otpublishers.headless.gpp.e(this.a);
        String strOptString = jSONObject2.optString("salePI");
        String strOptString2 = jSONObject2.optString("targetedAd");
        int i2 = (eVar2.d(strOptString) || eVar2.d(strOptString2)) ? 1 : 0;
        boolean zD = eVar2.d(jSONObject2.optString("salePI"));
        boolean zD2 = eVar2.d(jSONObject2.optString("targetedAd"));
        int iA = eVar2.a(strOptString);
        int iA2 = eVar2.a(strOptString2);
        int iA3 = eVar2.a(jSONObject2.optString("knownChildSell"));
        StringBuilder sbA = a(jSONObject3, jSONObject2, eVar2);
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iB2 = com.onetrust.otpublishers.headless.gpp.e.b(zOptBoolean);
        if (zOptBoolean) {
            String strOptString3 = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                i = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString3);
                int iB3 = com.onetrust.otpublishers.headless.gpp.e.b(zEquals);
                iB = com.onetrust.otpublishers.headless.gpp.e.b(!zEquals);
                i = iB3;
            }
        } else {
            i = 0;
        }
        HashMap map = new HashMap();
        map.put("Version", com.onetrust.otpublishers.headless.gpp.g.a(1, 6));
        map.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.g.a(i2, 2));
        map.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD ? 1 : 0, 2));
        map.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD2 ? 1 : 0, 2));
        map.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA, 2));
        map.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA2, 2));
        map.put("knownChildApplicable", com.onetrust.otpublishers.headless.gpp.g.a(iA3, 2));
        map.put("sensitiveDataOptOut", sbA.toString());
        map.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.g.a(iB2, 2));
        map.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.g.a(i, 2));
        map.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.g.a(iB, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.f.a(map, new String[]{"Version", "sharingNotice", "saleOptOutNotice", "targetingAdNotice", "saleOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
