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
public final class e {
    public final Context a;

    public e(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0066 A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00ad, B:26:0x00bc, B:28:0x00d0, B:39:0x0129, B:45:0x013a, B:47:0x0143, B:54:0x0151, B:58:0x015f, B:65:0x016d, B:69:0x0179, B:72:0x0180, B:74:0x019b, B:30:0x00ed, B:32:0x00f1, B:34:0x00ff, B:36:0x0113, B:33:0x00f8, B:25:0x00b5, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:14:0x006a A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00ad, B:26:0x00bc, B:28:0x00d0, B:39:0x0129, B:45:0x013a, B:47:0x0143, B:54:0x0151, B:58:0x015f, B:65:0x016d, B:69:0x0179, B:72:0x0180, B:74:0x019b, B:30:0x00ed, B:32:0x00f1, B:34:0x00ff, B:36:0x0113, B:33:0x00f8, B:25:0x00b5, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0071 A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00ad, B:26:0x00bc, B:28:0x00d0, B:39:0x0129, B:45:0x013a, B:47:0x0143, B:54:0x0151, B:58:0x015f, B:65:0x016d, B:69:0x0179, B:72:0x0180, B:74:0x019b, B:30:0x00ed, B:32:0x00f1, B:34:0x00ff, B:36:0x0113, B:33:0x00f8, B:25:0x00b5, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x008b A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00ad, B:26:0x00bc, B:28:0x00d0, B:39:0x0129, B:45:0x013a, B:47:0x0143, B:54:0x0151, B:58:0x015f, B:65:0x016d, B:69:0x0179, B:72:0x0180, B:74:0x019b, B:30:0x00ed, B:32:0x00f1, B:34:0x00ff, B:36:0x0113, B:33:0x00f8, B:25:0x00b5, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0138  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143 A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00ad, B:26:0x00bc, B:28:0x00d0, B:39:0x0129, B:45:0x013a, B:47:0x0143, B:54:0x0151, B:58:0x015f, B:65:0x016d, B:69:0x0179, B:72:0x0180, B:74:0x019b, B:30:0x00ed, B:32:0x00f1, B:34:0x00ff, B:36:0x0113, B:33:0x00f8, B:25:0x00b5, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:53:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:57:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0169  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0180 A[Catch: Exception -> 0x01a8, TryCatch #0 {Exception -> 0x01a8, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00ad, B:26:0x00bc, B:28:0x00d0, B:39:0x0129, B:45:0x013a, B:47:0x0143, B:54:0x0151, B:58:0x015f, B:65:0x016d, B:69:0x0179, B:72:0x0180, B:74:0x019b, B:30:0x00ed, B:32:0x00f1, B:34:0x00ff, B:36:0x0113, B:33:0x00f8, B:25:0x00b5, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019b A[Catch: Exception -> 0x01a8, TRY_LEAVE, TryCatch #0 {Exception -> 0x01a8, blocks: (B:3:0x000a, B:7:0x002a, B:9:0x0035, B:11:0x0049, B:21:0x009e, B:24:0x00ad, B:26:0x00bc, B:28:0x00d0, B:39:0x0129, B:45:0x013a, B:47:0x0143, B:54:0x0151, B:58:0x015f, B:65:0x016d, B:69:0x0179, B:72:0x0180, B:74:0x019b, B:30:0x00ed, B:32:0x00f1, B:34:0x00ff, B:36:0x0113, B:33:0x00f8, B:25:0x00b5, B:8:0x0030, B:12:0x0066, B:14:0x006a, B:16:0x0077, B:18:0x008b, B:15:0x0071), top: B:79:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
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
                    if ("USNATIONAL".equalsIgnoreCase(str)) {
                        strB = b();
                        OTLogger.a("OneTrust", 4, "Gpp - US NATIONAL String : " + strB);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_US_NAT_STRING, strB);
                    }
                    return;
                }
            }
            sharedPreferences3 = sharedPreferences3;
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
                if ("USNATIONAL".equalsIgnoreCase(str)) {
                    return;
                }
                strB = b();
                OTLogger.a("OneTrust", 4, "Gpp - US NATIONAL String : " + strB);
                if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_US_NAT_STRING, strB);
                }
            }
        } catch (Exception e) {
            OTLogger.a("OneTrust", 6, "computeUSNationalString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:63:0x031b  */
    public final String b() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        int iA;
        int iA2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iA3;
        int iA4;
        Context context = this.a;
        int iA5 = 0;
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
        boolean zB = eVar2.b(jSONObject2.optString("sharePI"));
        boolean zB2 = eVar2.b(jSONObject2.optString("salePI"));
        boolean zB3 = eVar2.b(jSONObject2.optString("targetedAd"));
        int iA6 = eVar2.a(jSONObject2.optString("salePI"));
        int iA7 = eVar2.a(jSONObject2.optString("sharePI"));
        int iA8 = eVar2.a(jSONObject2.optString("targetedAd"));
        int iA9 = eVar2.a(jSONObject2.optString("personalData"));
        if (jSONObject3.optBoolean("knownChildApplicable")) {
            iA5 = eVar2.a(jSONObject2.optString("personalDataConsentAboveAge"));
            iA = eVar2.a(jSONObject2.optString("personalDataConsentBelowAge"));
        } else {
            iA = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iA5));
        map.put("knownChildShare", Integer.valueOf(iA));
        StringBuilder sb = new StringBuilder();
        String[] strArr = {"knownChildSell", "knownChildShare"};
        int i12 = iA5;
        for (int i13 = 2; i12 < i13; i13 = 2) {
            Integer num = (Integer) map.get(strArr[i12]);
            if (num != null) {
                sb.append(com.onetrust.otpublishers.headless.gpp.g.a(num.intValue(), 2));
            }
            i12++;
            map = map;
        }
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            int iA10 = eVar2.a(jSONObject2.optString("race"));
            int iA11 = eVar2.a(jSONObject2.optString("religion"));
            int iA12 = eVar2.a(jSONObject2.optString("health"));
            int iA13 = eVar2.a(jSONObject2.optString("sexualOrientation"));
            int iA14 = eVar2.a(jSONObject2.optString("immigration"));
            int iA15 = eVar2.a(jSONObject2.optString("genetic"));
            int iA16 = eVar2.a(jSONObject2.optString("biometric"));
            int iA17 = eVar2.a(jSONObject2.optString("geolocation"));
            int iA18 = eVar2.a(jSONObject2.optString("sensitivePI"));
            int iA19 = eVar2.a(jSONObject2.optString("sensitiveSI"));
            int iA20 = eVar2.a(jSONObject2.optString("unionMembership"));
            iA2 = eVar2.a(jSONObject2.optString("communication"));
            i4 = iA10;
            i11 = iA13;
            i2 = iA18;
            i3 = iA20;
            i5 = iA12;
            i8 = iA14;
            i9 = iA15;
            i10 = iA17;
            i = iA11;
            i6 = iA16;
            i7 = iA19;
        } else {
            iA2 = iA5;
            i = iA2;
            i2 = i;
            i3 = i2;
            i4 = i3;
            i5 = i4;
            i6 = i5;
            i7 = i6;
            i8 = i7;
            i9 = i8;
            i10 = i9;
            i11 = i10;
        }
        HashMap map2 = new HashMap();
        a.a(i4, map2, "sdp1", i, "sdp2");
        a.a(i5, map2, "sdp3", i11, "sdp4");
        a.a(i8, map2, "sdp5", i9, "sdp6");
        a.a(i6, map2, "sdp7", i10, "sdp8");
        a.a(i2, map2, "sdp9", i7, "sdp10");
        a.a(i3, map2, "sdp11", iA2, "sdp12");
        StringBuilder sbA = com.onetrust.otpublishers.headless.gpp.e.a(map2, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8", "sdp9", "sdp10", "sdp11", "sdp12"});
        boolean zContains = sbA.toString().contains(AdobeNotificationTrackingHelper.ACTION_OPENED);
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA21 = com.onetrust.otpublishers.headless.gpp.e.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                iA3 = iA5;
                iA4 = iA3;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString);
                iA4 = com.onetrust.otpublishers.headless.gpp.e.a(zEquals);
                iA3 = com.onetrust.otpublishers.headless.gpp.e.a(!zEquals);
            }
        } else {
            iA3 = iA5;
            iA4 = iA3;
        }
        HashMap map3 = new HashMap();
        map3.put("Version", com.onetrust.otpublishers.headless.gpp.g.a(1, 6));
        map3.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB ? 1 : 0, 2));
        map3.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB2 ? 1 : 0, 2));
        map3.put("sharingOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB ? 1 : 0, 2));
        map3.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB3 ? 1 : 0, 2));
        map3.put("sensitiveDataProcessingNotice", com.onetrust.otpublishers.headless.gpp.g.a(zContains ? 1 : 0, 2));
        map3.put("sensitiveDataLimitNotice", com.onetrust.otpublishers.headless.gpp.g.a(zContains ? 1 : 0, 2));
        map3.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA6, 2));
        map3.put("sharingOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA7, 2));
        map3.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA8, 2));
        map3.put("personalData", com.onetrust.otpublishers.headless.gpp.g.a(iA9, 2));
        map3.put("knownChildApplicable", sb.toString());
        map3.put("sensitiveDataOptOut", sbA.toString());
        map3.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.g.a(iA21, 2));
        map3.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.g.a(iA4, 2));
        map3.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.g.a(iA3, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.f.a(map3, new String[]{"Version", "sharingNotice", "saleOptOutNotice", "sharingOptOutNotice", "targetingAdNotice", "sensitiveDataProcessingNotice", "sensitiveDataLimitNotice", "saleOptOut", "sharingOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "personalData", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
