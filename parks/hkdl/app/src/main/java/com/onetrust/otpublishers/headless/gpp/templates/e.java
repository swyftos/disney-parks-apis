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
public final class e {
    public final Context a;

    public e(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006a A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00af, B:28:0x00be, B:30:0x00d2, B:41:0x012a, B:47:0x013b, B:49:0x0144, B:56:0x0152, B:60:0x0160, B:67:0x016e, B:71:0x017a, B:74:0x0181, B:76:0x019b, B:33:0x00f0, B:35:0x00f4, B:37:0x0102, B:39:0x0116, B:36:0x00fb, B:27:0x00b7, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:17:0x006e A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00af, B:28:0x00be, B:30:0x00d2, B:41:0x012a, B:47:0x013b, B:49:0x0144, B:56:0x0152, B:60:0x0160, B:67:0x016e, B:71:0x017a, B:74:0x0181, B:76:0x019b, B:33:0x00f0, B:35:0x00f4, B:37:0x0102, B:39:0x0116, B:36:0x00fb, B:27:0x00b7, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00af, B:28:0x00be, B:30:0x00d2, B:41:0x012a, B:47:0x013b, B:49:0x0144, B:56:0x0152, B:60:0x0160, B:67:0x016e, B:71:0x017a, B:74:0x0181, B:76:0x019b, B:33:0x00f0, B:35:0x00f4, B:37:0x0102, B:39:0x0116, B:36:0x00fb, B:27:0x00b7, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00af, B:28:0x00be, B:30:0x00d2, B:41:0x012a, B:47:0x013b, B:49:0x0144, B:56:0x0152, B:60:0x0160, B:67:0x016e, B:71:0x017a, B:74:0x0181, B:76:0x019b, B:33:0x00f0, B:35:0x00f4, B:37:0x0102, B:39:0x0116, B:36:0x00fb, B:27:0x00b7, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x0144 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00af, B:28:0x00be, B:30:0x00d2, B:41:0x012a, B:47:0x013b, B:49:0x0144, B:56:0x0152, B:60:0x0160, B:67:0x016e, B:71:0x017a, B:74:0x0181, B:76:0x019b, B:33:0x00f0, B:35:0x00f4, B:37:0x0102, B:39:0x0116, B:36:0x00fb, B:27:0x00b7, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x014e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0150  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0179  */
    /* JADX WARN: Code duplicated, block: B:73:0x0180  */
    /* JADX WARN: Code duplicated, block: B:74:0x0181 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00af, B:28:0x00be, B:30:0x00d2, B:41:0x012a, B:47:0x013b, B:49:0x0144, B:56:0x0152, B:60:0x0160, B:67:0x016e, B:71:0x017a, B:74:0x0181, B:76:0x019b, B:33:0x00f0, B:35:0x00f4, B:37:0x0102, B:39:0x0116, B:36:0x00fb, B:27:0x00b7, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x019b A[Catch: Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000a, B:7:0x002a, B:11:0x0038, B:13:0x004c, B:23:0x00a0, B:26:0x00af, B:28:0x00be, B:30:0x00d2, B:41:0x012a, B:47:0x013b, B:49:0x0144, B:56:0x0152, B:60:0x0160, B:67:0x016e, B:71:0x017a, B:74:0x0181, B:76:0x019b, B:33:0x00f0, B:35:0x00f4, B:37:0x0102, B:39:0x0116, B:36:0x00fb, B:27:0x00b7, B:10:0x0033, B:15:0x006a, B:17:0x006e, B:19:0x007b, B:21:0x008f, B:18:0x0075), top: B:80:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x0181, please report this as an issue */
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
                    if ("USNATIONAL".equalsIgnoreCase(str)) {
                        strB = b();
                        OTLogger.a("OneTrust", 4, "Gpp - US NATIONAL String : " + strB);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).d(OTGppKeys.IAB_GPP_US_NAT_STRING, strB);
                    }
                    return;
                }
            }
            sharedPreferences3 = sharedPreferences3;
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
                if ("USNATIONAL".equalsIgnoreCase(str)) {
                    return;
                }
                strB = b();
                OTLogger.a("OneTrust", 4, "Gpp - US NATIONAL String : " + strB);
                if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.b(this.a).d(OTGppKeys.IAB_GPP_US_NAT_STRING, strB);
                }
            }
        } catch (Exception e) {
            OTLogger.a("OneTrust", 6, "computeUSNationalString failed:" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    /* JADX WARN: Code duplicated, block: B:65:0x02ed  */
    public final String b() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObject;
        int iA;
        int iA2;
        StringBuilder sb;
        int iA3;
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
        int i12;
        int iB;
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
        boolean zD3 = eVar2.d(jSONObject2.optString("targetedAd"));
        int iA4 = eVar2.a(jSONObject2.optString("salePI"));
        int iA5 = eVar2.a(jSONObject2.optString("sharePI"));
        int iA6 = eVar2.a(jSONObject2.optString("targetedAd"));
        int iA7 = eVar2.a(jSONObject2.optString("personalData"));
        if (jSONObject3.optBoolean("knownChildApplicable")) {
            iA2 = eVar2.a(jSONObject2.optString("personalDataConsentAboveAge"));
            iA = eVar2.a(jSONObject2.optString("personalDataConsentBelowAge"));
        } else {
            iA = 0;
            iA2 = 0;
        }
        HashMap map = new HashMap();
        map.put("knownChildSell", Integer.valueOf(iA2));
        map.put("knownChildShare", Integer.valueOf(iA));
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = {"knownChildSell", "knownChildShare"};
        int i13 = 0;
        while (i13 < 2) {
            Integer num = (Integer) map.get(strArr[i13]);
            if (num != null) {
                sb2.append(com.onetrust.otpublishers.headless.gpp.g.a(num.intValue(), 2));
            }
            i13++;
            map = map;
        }
        if (jSONObject3.optBoolean("sensitiveDataProcessApplicable")) {
            int iA8 = eVar2.a(jSONObject2.optString("race"));
            int iA9 = eVar2.a(jSONObject2.optString("religion"));
            int iA10 = eVar2.a(jSONObject2.optString("health"));
            int iA11 = eVar2.a(jSONObject2.optString("sexualOrientation"));
            int iA12 = eVar2.a(jSONObject2.optString("immigration"));
            int iA13 = eVar2.a(jSONObject2.optString("genetic"));
            int iA14 = eVar2.a(jSONObject2.optString("biometric"));
            int iA15 = eVar2.a(jSONObject2.optString("geolocation"));
            int iA16 = eVar2.a(jSONObject2.optString("sensitivePI"));
            int iA17 = eVar2.a(jSONObject2.optString("sensitiveSI"));
            int iA18 = eVar2.a(jSONObject2.optString("unionMembership"));
            iA3 = eVar2.a(jSONObject2.optString("communication"));
            i4 = iA8;
            sb = sb2;
            i10 = iA11;
            i2 = iA16;
            i3 = iA18;
            i5 = iA10;
            i11 = iA12;
            i8 = iA13;
            i9 = iA15;
            i = iA9;
            i7 = iA14;
            i6 = iA17;
        } else {
            sb = sb2;
            iA3 = 0;
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
        }
        HashMap map2 = new HashMap();
        a.a(i4, map2, "sdp1", i, "sdp2");
        a.a(i5, map2, "sdp3", i10, "sdp4");
        a.a(i11, map2, "sdp5", i8, "sdp6");
        a.a(i7, map2, "sdp7", i9, "sdp8");
        a.a(i2, map2, "sdp9", i6, "sdp10");
        a.a(i3, map2, "sdp11", iA3, "sdp12");
        StringBuilder sbC = com.onetrust.otpublishers.headless.gpp.e.c(map2, new String[]{"sdp1", "sdp2", "sdp3", "sdp4", "sdp5", "sdp6", "sdp7", "sdp8", "sdp9", "sdp10", "sdp11", "sdp12"});
        boolean zContains = sbC.toString().contains("1");
        boolean zOptBoolean = jSONObject3.optBoolean("isMSPAEnabled");
        int iB2 = com.onetrust.otpublishers.headless.gpp.e.b(zOptBoolean);
        if (zOptBoolean) {
            String strOptString = jSONObject3.optString("mspaOptionMode");
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                i12 = 0;
                iB = 0;
            } else {
                boolean zEquals = "Opt-Out".equals(strOptString);
                int iB3 = com.onetrust.otpublishers.headless.gpp.e.b(zEquals);
                iB = com.onetrust.otpublishers.headless.gpp.e.b(!zEquals);
                i12 = iB3;
            }
        } else {
            i12 = 0;
            iB = 0;
        }
        HashMap map3 = new HashMap();
        map3.put("Version", com.onetrust.otpublishers.headless.gpp.g.a(1, 6));
        map3.put("sharingNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD ? 1 : 0, 2));
        map3.put("saleOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD2 ? 1 : 0, 2));
        map3.put("sharingOptOutNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD ? 1 : 0, 2));
        map3.put("targetingAdNotice", com.onetrust.otpublishers.headless.gpp.g.a(zD3 ? 1 : 0, 2));
        map3.put("sensitiveDataProcessingNotice", com.onetrust.otpublishers.headless.gpp.g.a(zContains ? 1 : 0, 2));
        map3.put("sensitiveDataLimitNotice", com.onetrust.otpublishers.headless.gpp.g.a(zContains ? 1 : 0, 2));
        map3.put("saleOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA4, 2));
        map3.put("sharingOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA5, 2));
        map3.put("targetOptOut", com.onetrust.otpublishers.headless.gpp.g.a(iA6, 2));
        map3.put("personalData", com.onetrust.otpublishers.headless.gpp.g.a(iA7, 2));
        map3.put("knownChildApplicable", sb.toString());
        map3.put("sensitiveDataOptOut", sbC.toString());
        map3.put("mspaCovered", com.onetrust.otpublishers.headless.gpp.g.a(iB2, 2));
        map3.put("mspaOptOutMode", com.onetrust.otpublishers.headless.gpp.g.a(i12, 2));
        map3.put("mspaServiceProvMode", com.onetrust.otpublishers.headless.gpp.g.a(iB, 2));
        return com.onetrust.otpublishers.headless.gpp.a.a(com.onetrust.otpublishers.headless.gpp.f.a(map3, new String[]{"Version", "sharingNotice", "saleOptOutNotice", "sharingOptOutNotice", "targetingAdNotice", "sensitiveDataProcessingNotice", "sensitiveDataLimitNotice", "saleOptOut", "sharingOptOut", "targetOptOut", "sensitiveDataOptOut", "knownChildApplicable", "personalData", "mspaCovered", "mspaOptOutMode", "mspaServiceProvMode"}));
    }
}
