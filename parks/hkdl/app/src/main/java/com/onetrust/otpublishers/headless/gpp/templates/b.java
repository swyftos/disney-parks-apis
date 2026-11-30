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
public final class b {
    public final Context a;

    public b(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0086 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x008c A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0093 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ad A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0155 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0159 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0160 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x017a A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:17:0x006e, B:30:0x00c0, B:37:0x00d3, B:40:0x00df, B:43:0x00ee, B:47:0x0102, B:51:0x010b, B:54:0x011c, B:56:0x0127, B:58:0x013b, B:67:0x018e, B:74:0x01a1, B:76:0x01a7, B:80:0x01b7, B:83:0x01c4, B:55:0x0122, B:59:0x0155, B:61:0x0159, B:63:0x0166, B:65:0x017a, B:62:0x0160, B:86:0x01cb, B:22:0x0086, B:24:0x008c, B:26:0x0099, B:28:0x00ad, B:25:0x0093), top: B:97:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x018a  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e7 A[Catch: Exception -> 0x01f6, TRY_LEAVE, TryCatch #2 {Exception -> 0x01f6, blocks: (B:88:0x01de, B:90:0x01e7), top: B:101:0x01de }] */
    public final void a() {
        String str;
        String str2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        String str3;
        String strB;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        try {
            Context context = this.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            boolean z3 = true;
            h hVar2 = null;
            String str4 = "";
            try {
                if (z2) {
                    if (z2) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        try {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        } catch (Exception e) {
                            e = e;
                            str2 = "OneTrust";
                            str = str2;
                            OTLogger.a(str, 6, "compute California/CPRA String failed:" + e);
                            return;
                        }
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        str2 = "OneTrust";
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        z = true;
                        hVar = null;
                    } else {
                        str2 = "OneTrust";
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z = true;
                            aVar = null;
                        } else {
                            hVar = null;
                            aVar = null;
                            z = false;
                        }
                    }
                } else {
                    str2 = "OneTrust";
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        hVar = null;
                        aVar = null;
                        z = false;
                    }
                }
                new com.onetrust.otpublishers.headless.gpp.c(context);
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                if (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
                    String string2 = eVar4.b().getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        string2 = "";
                    }
                    str3 = "USNATIONAL";
                    if (!"CPRA".equalsIgnoreCase(eVar4.b().getBoolean("OT_USE_GPP_USNATIONAL", false) ? str3 : string2)) {
                    }
                    strB = b();
                    str = str2;
                    try {
                        OTLogger.a(str, 4, "Gpp - California/CPRA String : " + strB);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).d(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, strB);
                    } catch (Exception e2) {
                        e = e2;
                        OTLogger.a(str, 6, "compute California/CPRA String failed:" + e);
                        return;
                    }
                }
                str3 = "USNATIONAL";
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z4) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                        } else {
                            aVar2 = null;
                            z3 = false;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        aVar2 = null;
                        z3 = false;
                    }
                }
                new com.onetrust.otpublishers.headless.gpp.c(context);
                if (com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                    sharedPreferences2 = aVar2;
                } else if (z3) {
                    sharedPreferences2 = hVar2;
                }
                if (sharedPreferences2.getBoolean("OT_GPP_IS_ENABLED", false)) {
                    String string4 = eVar4.b().getString("OT_TEMPLATE_TYPE", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
                        str4 = string4;
                    }
                    if (eVar4.b().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        str4 = str3;
                    }
                    if (!"CCPA".equalsIgnoreCase(str4)) {
                        return;
                    }
                    strB = b();
                    str = str2;
                    OTLogger.a(str, 4, "Gpp - California/CPRA String : " + strB);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).d(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, strB);
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            str = "OneTrust";
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0277  */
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
        int iB;
        int iB2;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        new com.onetrust.otpublishers.headless.gpp.c(context);
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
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
        boolean zD = eVar2.d(jSONObject2.optString("sharePI"));
        boolean zD2 = eVar2.d(jSONObject2.optString("salePI"));
        int iA3 = eVar2.a(jSONObject2.optString("salePI"));
        int iA4 = eVar2.a(jSONObject2.optString("sharePI"));
        int iA5 = eVar2.a(jSONObject2.optString("personalData"));
        if (jSONObject3.optBoolean("knownChildApplicable")) {
            iA = eVar2.a(jSONObject2.optString("knownChildSell"));
            iA2 = eVar2.a(jSONObject2.optString("knownChildSharePI"));
        } else {
            iA = 0;
            iA2 = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iA));
        map.put("knownChildShare", Integer.valueOf(iA2));
        StringBuilder sb = new StringBuilder();
        String[] strArr = {"knownChildSell", "knownChildShare"};
        for (int i10 = 0; i10 < 2; i10++) {
            Integer num = (Integer) map.get(strArr[i10]);
            if (num != null) {
                sb.append(com.onetrust.otpublishers.headless.gpp.g.a(num.intValue(), 2));
            }
        }
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            int iA6 = eVar2.a(jSONObject2.optString("sensitivePI"));
            int iA7 = eVar2.a(jSONObject2.optString("sensitiveSI"));
            int iA8 = eVar2.a(jSONObject2.optString("geolocation"));
            int iA9 = eVar2.a(jSONObject2.optString("rrepInfo"));
            int iA10 = eVar2.a(jSONObject2.optString("communication"));
            int iA11 = eVar2.a(jSONObject2.optString("genetic"));
            int iA12 = eVar2.a(jSONObject2.optString("biometric"));
            int iA13 = eVar2.a(jSONObject2.optString("health"));
            int iA14 = eVar2.a(jSONObject2.optString("sexualOrientation"));
            i2 = iA10;
            i3 = iA12;
            i9 = iA14;
            i = iA8;
            i7 = iA6;
            i4 = iA11;
            i6 = iA9;
            i8 = iA7;
            i5 = iA13;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        HashMap map2 = new HashMap();
        a.a(i7, map2, "sdp1", i8, "sdp2");
        a.a(i, map2, "sdp3", i6, "sdp4");
        a.a(i2, map2, "sdp5", i4, "sdp6");
        a.a(i3, map2, "sdp7", i5, "sdp8");
        map2.put("sdp9", Integer.valueOf(i9));
        StringBuilder sbC = com.onetrust.otpublishers.headless.gpp.e.c(map2, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8", "sdp9"});
        boolean zContains = sbC.toString().contains("1");
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iB3 = com.onetrust.otpublishers.headless.gpp.e.b(zOptBoolean);
        if (zOptBoolean) {
            String strOptString = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                iB = 0;
                iB2 = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString);
                iB2 = com.onetrust.otpublishers.headless.gpp.e.b(zEquals);
                iB = com.onetrust.otpublishers.headless.gpp.e.b(!zEquals);
            }
        } else {
            iB = 0;
            iB2 = 0;
        }
        HashMap map3 = new HashMap();
        map3.put("Version", com.onetrust.otpublishers.headless.gpp.g.a(1, 6));
        map3.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD2 ? 1 : 0, 2));
        map3.put("sharingOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD ? 1 : 0, 2));
        map3.put("sensitiveDataLimitNotice", com.onetrust.otpublishers.headless.gpp.g.a(zContains ? 1 : 0, 2));
        map3.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA3, 2));
        map3.put("sharingOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA4, 2));
        map3.put("sensitiveDataOptOut", sbC.toString());
        map3.put("knownChildApplicable", sb.toString());
        map3.put("personalData", com.onetrust.otpublishers.headless.gpp.g.a(iA5, 2));
        map3.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.g.a(iB3, 2));
        map3.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.g.a(iB2, 2));
        map3.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.g.a(iB, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.f.a(map3, new String[]{"Version", "saleOptOutNotice", "sharingOptOutNotice", "sensitiveDataLimitNotice", "saleOptOut", "sharingOptOut", "sensitiveDataOptOut", "knownChildApplicable", "personalData", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
