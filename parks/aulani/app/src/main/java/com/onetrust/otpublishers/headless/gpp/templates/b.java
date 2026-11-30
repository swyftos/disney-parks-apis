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
public final class b {
    public final Context a;

    public b(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007f A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0085 A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008c A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a6 A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x014e A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0152 A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0159 A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0173 A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:15:0x006b, B:26:0x00b9, B:32:0x00ca, B:35:0x00d7, B:38:0x00e6, B:42:0x00fa, B:46:0x0103, B:49:0x0114, B:51:0x011f, B:53:0x0133, B:62:0x0187, B:68:0x0198, B:70:0x019f, B:74:0x01af, B:77:0x01bc, B:50:0x011a, B:54:0x014e, B:56:0x0152, B:58:0x015f, B:60:0x0173, B:57:0x0159, B:80:0x01c3, B:18:0x007f, B:20:0x0085, B:22:0x0092, B:24:0x00a6, B:21:0x008c), top: B:91:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0183  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e0 A[Catch: Exception -> 0x01f3, TRY_LEAVE, TryCatch #2 {Exception -> 0x01f3, blocks: (B:3:0x000c, B:7:0x0036, B:82:0x01d7, B:84:0x01e0), top: B:95:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final void a() {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        String str2;
        String strB;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String str3 = "OneTrust";
        try {
            Context context = this.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                        }
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        str = "OneTrust";
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        z = true;
                        hVar = null;
                    } else {
                        str = "OneTrust";
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    str = "OneTrust";
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                if (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
                    String string2 = eVar4.b().getString("OT_TEMPLATE_TYPE", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        string2 = "";
                    }
                    str2 = "USNATIONAL";
                    if (!"CPRA".equalsIgnoreCase(eVar4.b().getBoolean("OT_USE_GPP_USNATIONAL", false) ? str2 : string2)) {
                    }
                    strB = b();
                    str3 = str;
                    OTLogger.a(str3, 4, "Gpp - California/CPRA String : " + strB);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                        return;
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, strB);
                    return;
                    OTLogger.a(str3, 6, "compute California/CPRA String failed:" + e);
                }
                str2 = "USNATIONAL";
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z4) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                    sharedPreferences2 = aVar2;
                } else if (z3) {
                    sharedPreferences2 = hVar2;
                }
                if (sharedPreferences2.getBoolean("OT_GPP_IS_ENABLED", false)) {
                    String string4 = eVar4.b().getString("OT_TEMPLATE_TYPE", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                        str4 = string4;
                    }
                    if (eVar4.b().getBoolean("OT_USE_GPP_USNATIONAL", false)) {
                        str4 = str2;
                    }
                    if (!"CCPA".equalsIgnoreCase(str4)) {
                        return;
                    }
                    strB = b();
                    str3 = str;
                    OTLogger.a(str3, 4, "Gpp - California/CPRA String : " + strB);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).a(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, strB);
                        return;
                    }
                    return;
                    OTLogger.a(str3, 6, "compute California/CPRA String failed:" + e);
                }
            } catch (Exception e2) {
                e = e2;
                str3 = str;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:62:0x0295  */
    public final String b() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        int iA;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iA2;
        int iA3;
        Context context = this.a;
        int iA4 = 0;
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
        int iA5 = eVar2.a(jSONObject2.optString("salePI"));
        int iA6 = eVar2.a(jSONObject2.optString("sharePI"));
        int iA7 = eVar2.a(jSONObject2.optString("personalData"));
        if (jSONObject3.optBoolean("knownChildApplicable")) {
            iA = eVar2.a(jSONObject2.optString("knownChildSell"));
            iA4 = eVar2.a(jSONObject2.optString("knownChildSharePI"));
        } else {
            iA = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iA));
        map.put("knownChildShare", Integer.valueOf(iA4));
        StringBuilder sb = new StringBuilder();
        String[] strArr = {"knownChildSell", "knownChildShare"};
        for (int i10 = iA4; i10 < 2; i10++) {
            Integer num = (Integer) map.get(strArr[i10]);
            if (num != null) {
                sb.append(com.onetrust.otpublishers.headless.gpp.g.a(num.intValue(), 2));
            }
        }
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            int iA8 = eVar2.a(jSONObject2.optString("sensitivePI"));
            int iA9 = eVar2.a(jSONObject2.optString("sensitiveSI"));
            int iA10 = eVar2.a(jSONObject2.optString("geolocation"));
            int iA11 = eVar2.a(jSONObject2.optString("rrepInfo"));
            int iA12 = eVar2.a(jSONObject2.optString("communication"));
            int iA13 = eVar2.a(jSONObject2.optString("genetic"));
            int iA14 = eVar2.a(jSONObject2.optString("biometric"));
            int iA15 = eVar2.a(jSONObject2.optString("health"));
            int iA16 = eVar2.a(jSONObject2.optString("sexualOrientation"));
            i2 = iA12;
            i3 = iA14;
            i9 = iA16;
            i = iA10;
            i7 = iA8;
            i5 = iA13;
            i4 = iA11;
            i8 = iA9;
            i6 = iA15;
        } else {
            i = iA4;
            i2 = i;
            i3 = i2;
            i4 = i3;
            i5 = i4;
            i6 = i5;
            i7 = i6;
            i8 = i7;
            i9 = i8;
        }
        HashMap map2 = new HashMap();
        a.a(i7, map2, "sdp1", i8, "sdp2");
        a.a(i, map2, "sdp3", i4, "sdp4");
        a.a(i2, map2, "sdp5", i5, "sdp6");
        a.a(i3, map2, "sdp7", i6, "sdp8");
        map2.put("sdp9", Integer.valueOf(i9));
        StringBuilder sbA = com.onetrust.otpublishers.headless.gpp.e.a(map2, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8", "sdp9"});
        boolean zContains = sbA.toString().contains(AdobeNotificationTrackingHelper.ACTION_OPENED);
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iA17 = com.onetrust.otpublishers.headless.gpp.e.a(zOptBoolean);
        if (zOptBoolean) {
            String strOptString = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                iA2 = iA4;
                iA3 = iA2;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString);
                iA3 = com.onetrust.otpublishers.headless.gpp.e.a(zEquals);
                iA2 = com.onetrust.otpublishers.headless.gpp.e.a(!zEquals);
            }
        } else {
            iA2 = iA4;
            iA3 = iA2;
        }
        HashMap map3 = new HashMap();
        map3.put("Version", com.onetrust.otpublishers.headless.gpp.g.a(1, 6));
        map3.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB2 ? 1 : 0, 2));
        map3.put("sharingOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zB ? 1 : 0, 2));
        map3.put("sensitiveDataLimitNotice", com.onetrust.otpublishers.headless.gpp.g.a(zContains ? 1 : 0, 2));
        map3.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA5, 2));
        map3.put("sharingOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA6, 2));
        map3.put("sensitiveDataOptOut", sbA.toString());
        map3.put("knownChildApplicable", sb.toString());
        map3.put("personalData", com.onetrust.otpublishers.headless.gpp.g.a(iA7, 2));
        map3.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.g.a(iA17, 2));
        map3.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.g.a(iA3, 2));
        map3.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.g.a(iA2, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.f.a(map3, new String[]{"Version", "saleOptOutNotice", "sharingOptOutNotice", "sensitiveDataLimitNotice", "saleOptOut", "sharingOptOut", "sensitiveDataOptOut", "knownChildApplicable", "personalData", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
