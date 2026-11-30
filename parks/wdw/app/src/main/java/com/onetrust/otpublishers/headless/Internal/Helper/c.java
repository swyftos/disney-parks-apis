package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class c {
    public static JSONArray a(String str, JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("purposeID")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("id", jSONObject.getString("purposeID"));
                jSONObject2.put("TransactionType", str);
                jSONArray.put(jSONObject2);
                return jSONArray;
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on getting Google Ad purposeID. Error = "), 6, "GoogleAdInfo");
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025e A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0284  */
    /* JADX WARN: Code duplicated, block: B:104:0x0285 A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x029b A[Catch: JSONException -> 0x01ad, TRY_LEAVE, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02ac A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02c6 A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02da  */
    /* JADX WARN: Code duplicated, block: B:119:0x02db A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:11:0x0052  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x02f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:129:0x0305  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:144:0x0354  */
    /* JADX WARN: Code duplicated, block: B:147:0x0367 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0369  */
    /* JADX WARN: Code duplicated, block: B:149:0x036f  */
    /* JADX WARN: Code duplicated, block: B:14:0x005c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0380  */
    /* JADX WARN: Code duplicated, block: B:155:0x0396  */
    /* JADX WARN: Code duplicated, block: B:157:0x039f  */
    /* JADX WARN: Code duplicated, block: B:158:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:161:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:165:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:168:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ee A[Catch: JSONException -> 0x03f4, TryCatch #1 {JSONException -> 0x03f4, blocks: (B:171:0x03dd, B:173:0x03ee, B:178:0x03fb, B:180:0x0409, B:182:0x0412, B:181:0x040e, B:177:0x03f6), top: B:188:0x03dd }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03f6 A[Catch: JSONException -> 0x03f4, TryCatch #1 {JSONException -> 0x03f4, blocks: (B:171:0x03dd, B:173:0x03ee, B:178:0x03fb, B:180:0x0409, B:182:0x0412, B:181:0x040e, B:177:0x03f6), top: B:188:0x03dd }] */
    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0409 A[Catch: JSONException -> 0x03f4, TryCatch #1 {JSONException -> 0x03f4, blocks: (B:171:0x03dd, B:173:0x03ee, B:178:0x03fb, B:180:0x0409, B:182:0x0412, B:181:0x040e, B:177:0x03f6), top: B:188:0x03dd }] */
    /* JADX WARN: Code duplicated, block: B:181:0x040e A[Catch: JSONException -> 0x03f4, TryCatch #1 {JSONException -> 0x03f4, blocks: (B:171:0x03dd, B:173:0x03ee, B:178:0x03fb, B:180:0x0409, B:182:0x0412, B:181:0x040e, B:177:0x03f6), top: B:188:0x03dd }] */
    /* JADX WARN: Code duplicated, block: B:186:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    /* JADX WARN: Code duplicated, block: B:194:0x02a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:57:0x014c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0153  */
    /* JADX WARN: Code duplicated, block: B:60:0x0156  */
    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:65:0x017e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6 A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01d1 A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206 A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0220 A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0230  */
    /* JADX WARN: Code duplicated, block: B:96:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x023f A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0245 A[Catch: JSONException -> 0x01ad, TryCatch #6 {JSONException -> 0x01ad, blocks: (B:72:0x01a7, B:76:0x01bd, B:78:0x01d1, B:94:0x0235, B:97:0x023f, B:99:0x024a, B:101:0x025e, B:105:0x0289, B:121:0x02f0, B:127:0x02fd, B:130:0x0306, B:104:0x0285, B:98:0x0245, B:106:0x029b, B:110:0x02a4, B:114:0x02b2, B:116:0x02c6, B:120:0x02df, B:119:0x02db, B:113:0x02ac, B:82:0x01f8, B:86:0x01ff, B:90:0x020c, B:92:0x0220, B:89:0x0206, B:75:0x01b6), top: B:198:0x01a1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x025e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01d1, please report this as an issue */
    public static void c(Context context, JSONObject jSONObject, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        String string;
        JSONObject jSONObject2;
        String str;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject5;
        SharedPreferences sharedPreferences2;
        boolean z3;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        JSONObject jSONObject6;
        String string2;
        JSONObject jSONObject7;
        String string3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String str5;
        String str6;
        SharedPreferences sharedPreferences3;
        boolean z4;
        String str7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        int i2;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences4;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strP3;
        String string4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strP4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        String str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z7 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z7) {
            if (a0.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string5);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    hVar = null;
                }
            }
            z2 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z2 = true;
            } else {
                z2 = false;
                aVar = null;
                hVar = null;
            }
        }
        SharedPreferences sharedPreferences6 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z8 = com.onetrust.otpublishers.headless.cmp.h.a;
        try {
            if (z8) {
                if (a0.a(Boolean.FALSE, (z8 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    hVar2 = hVar;
                    StringBuilder sbA = u.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strP5 = dVar5.p(string6);
                    if (strP5 == null) {
                        strP5 = dVar5.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences6, n0.a(sbA, strP5, context, 0));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = hVar2;
                } else {
                    sharedPreferences = sharedPreferences5;
                }
                string = sharedPreferences.getString("OTT_CULTURE_COMMON_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject2 = new JSONObject();
                } else {
                    try {
                        jSONObject2 = new JSONObject(string);
                    } catch (JSONException e) {
                        b0.a(e, new StringBuilder("error while returning common data, err: "), 6, "OneTrust");
                        jSONObject2 = new JSONObject();
                    }
                }
                if (z) {
                    str = "OPT_OUT";
                } else {
                    str = ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY;
                }
                jSONObject3 = new JSONObject();
                jSONObject4 = new JSONObject();
                if (jSONObject2.has("ConsentIntegration")) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("ConsentIntegration");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("RequestInformation");
                        strOptString = jSONObjectOptJSONObject.optString("ConsentApi");
                        str5 = strOptString2;
                    } else {
                        strOptString = null;
                        str5 = null;
                    }
                    try {
                        String str9 = strOptString;
                        String str10 = str5;
                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                        try {
                            try {
                                try {
                                    if (z4) {
                                        if (z4) {
                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            str7 = "identifier";
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string7);
                                            i2 = 0;
                                            z5 = true;
                                        }
                                        hVar3 = null;
                                        sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
                                        z6 = com.onetrust.otpublishers.headless.cmp.h.a;
                                        if (z6) {
                                            if (z6) {
                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
                                            } else {
                                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string8 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                aVar3 = aVar2;
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strP4 = dVar4.p(string8);
                                                if (strP4 != null) {
                                                    strP4 = dVar4.o();
                                                }
                                                sb.append(strP4);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb.toString(), 0));
                                            } else {
                                                aVar3 = aVar2;
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                    strP3 = dVar3.p(string9);
                                                    if (strP3 != null) {
                                                        strP3 = dVar3.o();
                                                    }
                                                    sb2.append(strP3);
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb2.toString(), 0));
                                                }
                                            }
                                        } else {
                                            aVar3 = aVar2;
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                try {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } catch (JSONException e2) {
                                                    e = e2;
                                                    jSONObject5 = jSONObject4;
                                                    str6 = "consentPayload";
                                                    str3 = "consentApi";
                                                    str2 = str6;
                                                    str4 = "GoogleAdInfo";
                                                    b0.a(e, new StringBuilder("Error in creating Google Ad CL payload :"), 6, str4);
                                                    sharedPreferences2 = context.getSharedPreferences(str8, 0);
                                                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                                                    if (z3) {
                                                        if (z3) {
                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                            String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            StringBuilder sbA2 = u.a("activeprofileId = ", string10, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                            strP2 = dVar2.p(string10);
                                                            if (strP2 == null) {
                                                                strP2 = dVar2.o();
                                                            }
                                                            y.a(sbA2, strP2, context, 0, sharedPreferences2);
                                                        } else {
                                                            i = 0;
                                                        }
                                                        com.onetrust.otpublishers.headless.Internal.Network.h hVar4 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                                                        String string11 = jSONObject5.getString(str3);
                                                        String str11 = str2;
                                                        jSONObject6 = jSONObject5.getJSONObject(str11);
                                                        if (jSONObject6 == null) {
                                                            string2 = jSONObject6.toString();
                                                        } else {
                                                            string2 = JSONObjectInstrumentation.toString(jSONObject6);
                                                        }
                                                        hVar4.f(string11, 3, string2);
                                                        StringBuilder sb3 = new StringBuilder("GoogleAd consent obj");
                                                        jSONObject7 = jSONObject5.getJSONObject(str11);
                                                        if (jSONObject7 == null) {
                                                            string3 = jSONObject7.toString();
                                                        } else {
                                                            string3 = JSONObjectInstrumentation.toString(jSONObject7);
                                                        }
                                                        sb3.append(string3);
                                                        OTLogger.a(str4, 4, sb3.toString());
                                                        return;
                                                    }
                                                    i = 0;
                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                                    } else {
                                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                                    }
                                                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        String string12 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                        StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                        strP = dVar.p(string12);
                                                        if (strP == null) {
                                                            strP = dVar.o();
                                                        }
                                                        y.a(sb4, strP, context, 0, sharedPreferences2);
                                                    }
                                                    com.onetrust.otpublishers.headless.Internal.Network.h hVar5 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                                                    String string13 = jSONObject5.getString(str3);
                                                    String str12 = str2;
                                                    jSONObject6 = jSONObject5.getJSONObject(str12);
                                                    if (jSONObject6 == null) {
                                                        string2 = jSONObject6.toString();
                                                    } else {
                                                        string2 = JSONObjectInstrumentation.toString(jSONObject6);
                                                    }
                                                    hVar5.f(string13, 3, string2);
                                                    StringBuilder sb5 = new StringBuilder("GoogleAd consent obj");
                                                    jSONObject7 = jSONObject5.getJSONObject(str12);
                                                    if (jSONObject7 == null) {
                                                        string3 = jSONObject7.toString();
                                                    } else {
                                                        string3 = JSONObjectInstrumentation.toString(jSONObject7);
                                                    }
                                                    sb5.append(string3);
                                                    OTLogger.a(str4, 4, sb5.toString());
                                                    return;
                                                }
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string14 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strP3 = dVar3.p(string14);
                                                if (strP3 != null) {
                                                    strP3 = dVar3.o();
                                                }
                                                sb6.append(strP3);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb6.toString(), 0));
                                            }
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z5) {
                                            sharedPreferences3 = aVar3;
                                        } else if (z5) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        string4 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                        if (string4 == null) {
                                            string4 = "";
                                        }
                                        jSONObject3.put(str7, string4);
                                        jSONObject3.put("purposes", a(str, jSONObject));
                                        jSONObject3.put("requestInformation", str10);
                                        jSONObject5 = jSONObject4;
                                        str3 = "consentApi";
                                        jSONObject5.put(str3, str9);
                                        str6 = "consentPayload";
                                        jSONObject5.put(str6, jSONObject3);
                                        str2 = str6;
                                        str4 = "GoogleAdInfo";
                                    } else {
                                        str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                    }
                                    jSONObject5.put(str6, jSONObject3);
                                    str2 = str6;
                                    str4 = "GoogleAdInfo";
                                } catch (JSONException e3) {
                                    e = e3;
                                    str2 = str6;
                                    str4 = "GoogleAdInfo";
                                    b0.a(e, new StringBuilder("Error in creating Google Ad CL payload :"), 6, str4);
                                }
                                jSONObject5.put(str3, str9);
                                str6 = "consentPayload";
                            } catch (JSONException e4) {
                                e = e4;
                                str6 = "consentPayload";
                            }
                            str7 = "identifier";
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                try {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } catch (JSONException e5) {
                                    e = e5;
                                    jSONObject5 = jSONObject4;
                                    str6 = "consentPayload";
                                    str3 = "consentApi";
                                    str2 = str6;
                                    str4 = "GoogleAdInfo";
                                    b0.a(e, new StringBuilder("Error in creating Google Ad CL payload :"), 6, str4);
                                    sharedPreferences2 = context.getSharedPreferences(str8, 0);
                                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                                    if (z3) {
                                        if (z3) {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string15 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sbA3 = u.a("activeprofileId = ", string15, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strP2 = dVar2.p(string15);
                                            if (strP2 == null) {
                                                strP2 = dVar2.o();
                                            }
                                            y.a(sbA3, strP2, context, 0, sharedPreferences2);
                                        } else {
                                            i = 0;
                                        }
                                        com.onetrust.otpublishers.headless.Internal.Network.h hVar6 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                                        String string16 = jSONObject5.getString(str3);
                                        String str13 = str2;
                                        jSONObject6 = jSONObject5.getJSONObject(str13);
                                        if (jSONObject6 == null) {
                                            string2 = jSONObject6.toString();
                                        } else {
                                            string2 = JSONObjectInstrumentation.toString(jSONObject6);
                                        }
                                        hVar6.f(string16, 3, string2);
                                        StringBuilder sb7 = new StringBuilder("GoogleAd consent obj");
                                        jSONObject7 = jSONObject5.getJSONObject(str13);
                                        if (jSONObject7 == null) {
                                            string3 = jSONObject7.toString();
                                        } else {
                                            string3 = JSONObjectInstrumentation.toString(jSONObject7);
                                        }
                                        sb7.append(string3);
                                        OTLogger.a(str4, 4, sb7.toString());
                                        return;
                                    }
                                    i = 0;
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                    } else {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string17 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strP = dVar.p(string17);
                                        if (strP == null) {
                                            strP = dVar.o();
                                        }
                                        y.a(sb8, strP, context, 0, sharedPreferences2);
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Network.h hVar7 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                                    String string18 = jSONObject5.getString(str3);
                                    String str14 = str2;
                                    jSONObject6 = jSONObject5.getJSONObject(str14);
                                    if (jSONObject6 == null) {
                                        string2 = jSONObject6.toString();
                                    } else {
                                        string2 = JSONObjectInstrumentation.toString(jSONObject6);
                                    }
                                    hVar7.f(string18, 3, string2);
                                    StringBuilder sb9 = new StringBuilder("GoogleAd consent obj");
                                    jSONObject7 = jSONObject5.getJSONObject(str14);
                                    if (jSONObject7 == null) {
                                        string3 = jSONObject7.toString();
                                    } else {
                                        string3 = JSONObjectInstrumentation.toString(jSONObject7);
                                    }
                                    sb9.append(string3);
                                    OTLogger.a(str4, 4, sb9.toString());
                                    return;
                                }
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                i2 = 0;
                                z5 = true;
                            } else {
                                aVar2 = null;
                                i2 = 0;
                                z5 = false;
                                hVar3 = null;
                            }
                            sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
                            z6 = com.onetrust.otpublishers.headless.cmp.h.a;
                            if (z6) {
                                aVar3 = aVar2;
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string19 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strP3 = dVar3.p(string19);
                                    if (strP3 != null) {
                                        strP3 = dVar3.o();
                                    }
                                    sb10.append(strP3);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb10.toString(), 0));
                                }
                            } else {
                                if (z6) {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
                                } else {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string20 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    aVar3 = aVar2;
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string20);
                                    StringBuilder sb11 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strP4 = dVar4.p(string20);
                                    if (strP4 != null) {
                                        strP4 = dVar4.o();
                                    }
                                    sb11.append(strP4);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb11.toString(), 0));
                                } else {
                                    aVar3 = aVar2;
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string110 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb12 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strP3 = dVar3.p(string110);
                                        if (strP3 != null) {
                                            strP3 = dVar3.o();
                                        }
                                        sb12.append(strP3);
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb12.toString(), 0));
                                    }
                                }
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                if (z5) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z5) {
                                sharedPreferences3 = hVar3;
                            }
                            string4 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            if (string4 == null) {
                                string4 = "";
                            }
                            jSONObject3.put(str7, string4);
                            jSONObject3.put("purposes", a(str, jSONObject));
                            jSONObject3.put("requestInformation", str10);
                            jSONObject5 = jSONObject4;
                            str3 = "consentApi";
                        } catch (JSONException e6) {
                            e = e6;
                        }
                    } catch (JSONException e7) {
                        e = e7;
                        str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                        str6 = "consentPayload";
                        str3 = "consentApi";
                        jSONObject5 = jSONObject4;
                    }
                } else {
                    str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                    str2 = "consentPayload";
                    str3 = "consentApi";
                    str4 = "GoogleAdInfo";
                    jSONObject5 = jSONObject4;
                }
                sharedPreferences2 = context.getSharedPreferences(str8, 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (z3) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string111 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA4 = u.a("activeprofileId = ", string111, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP2 = dVar2.p(string111);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        y.a(sbA4, strP2, context, 0, sharedPreferences2);
                    } else {
                        i = 0;
                    }
                    com.onetrust.otpublishers.headless.Internal.Network.h hVar8 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                    String string112 = jSONObject5.getString(str3);
                    String str15 = str2;
                    jSONObject6 = jSONObject5.getJSONObject(str15);
                    if (jSONObject6 == null) {
                        string2 = jSONObject6.toString();
                    } else {
                        string2 = JSONObjectInstrumentation.toString(jSONObject6);
                    }
                    hVar8.f(string112, 3, string2);
                    StringBuilder sb13 = new StringBuilder("GoogleAd consent obj");
                    jSONObject7 = jSONObject5.getJSONObject(str15);
                    if (jSONObject7 == null) {
                        string3 = jSONObject7.toString();
                    } else {
                        string3 = JSONObjectInstrumentation.toString(jSONObject7);
                    }
                    sb13.append(string3);
                    OTLogger.a(str4, 4, sb13.toString());
                    return;
                }
                i = 0;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string113 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb14 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP = dVar.p(string113);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    y.a(sb14, strP, context, 0, sharedPreferences2);
                }
                com.onetrust.otpublishers.headless.Internal.Network.h hVar9 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                String string114 = jSONObject5.getString(str3);
                String str16 = str2;
                jSONObject6 = jSONObject5.getJSONObject(str16);
                if (jSONObject6 == null) {
                    string2 = jSONObject6.toString();
                } else {
                    string2 = JSONObjectInstrumentation.toString(jSONObject6);
                }
                hVar9.f(string114, 3, string2);
                StringBuilder sb15 = new StringBuilder("GoogleAd consent obj");
                jSONObject7 = jSONObject5.getJSONObject(str16);
                if (jSONObject7 == null) {
                    string3 = jSONObject7.toString();
                } else {
                    string3 = JSONObjectInstrumentation.toString(jSONObject7);
                }
                sb15.append(string3);
                OTLogger.a(str4, 4, sb15.toString());
                return;
            }
            sharedPreferences5 = sharedPreferences5;
            aVar = aVar;
            if (z3) {
                if (z3) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string115 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA5 = u.a("activeprofileId = ", string115, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP2 = dVar2.p(string115);
                    if (strP2 == null) {
                        strP2 = dVar2.o();
                    }
                    y.a(sbA5, strP2, context, 0, sharedPreferences2);
                } else {
                    i = 0;
                }
                com.onetrust.otpublishers.headless.Internal.Network.h hVar10 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                String string116 = jSONObject5.getString(str3);
                String str17 = str2;
                jSONObject6 = jSONObject5.getJSONObject(str17);
                if (jSONObject6 == null) {
                    string2 = jSONObject6.toString();
                } else {
                    string2 = JSONObjectInstrumentation.toString(jSONObject6);
                }
                hVar10.f(string116, 3, string2);
                StringBuilder sb16 = new StringBuilder("GoogleAd consent obj");
                jSONObject7 = jSONObject5.getJSONObject(str17);
                if (jSONObject7 == null) {
                    string3 = jSONObject7.toString();
                } else {
                    string3 = JSONObjectInstrumentation.toString(jSONObject7);
                }
                sb16.append(string3);
                OTLogger.a(str4, 4, sb16.toString());
                return;
            }
            i = 0;
            com.onetrust.otpublishers.headless.Internal.Network.h hVar11 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
            String string117 = jSONObject5.getString(str3);
            String str18 = str2;
            jSONObject6 = jSONObject5.getJSONObject(str18);
            if (jSONObject6 == null) {
                string2 = jSONObject6.toString();
            } else {
                string2 = JSONObjectInstrumentation.toString(jSONObject6);
            }
            hVar11.f(string117, 3, string2);
            StringBuilder sb17 = new StringBuilder("GoogleAd consent obj");
            jSONObject7 = jSONObject5.getJSONObject(str18);
            if (jSONObject7 == null) {
                string3 = jSONObject7.toString();
            } else {
                string3 = JSONObjectInstrumentation.toString(jSONObject7);
            }
            sb17.append(string3);
            OTLogger.a(str4, 4, sb17.toString());
            return;
        } catch (JSONException e8) {
            b0.a(e8, new StringBuilder("Error while logging consent for GoogleAd."), 6, str4);
            return;
        }
        hVar2 = hVar;
        if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string21 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb18 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strP6 = dVar6.p(string21);
            if (strP6 == null) {
                strP6 = dVar6.o();
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences6, n0.a(sb18, strP6, context, 0));
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (z2) {
                sharedPreferences = hVar2;
            } else {
                sharedPreferences = sharedPreferences5;
            }
        } else if (z2) {
            sharedPreferences = hVar2;
        } else {
            sharedPreferences = sharedPreferences5;
        }
        string = sharedPreferences.getString("OTT_CULTURE_COMMON_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            jSONObject2 = new JSONObject(string);
        } else {
            jSONObject2 = new JSONObject();
        }
        if (z) {
            str = "OPT_OUT";
        } else {
            str = ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY;
        }
        jSONObject3 = new JSONObject();
        jSONObject4 = new JSONObject();
        if (jSONObject2.has("ConsentIntegration")) {
            jSONObjectOptJSONObject = jSONObject2.optJSONObject("ConsentIntegration");
            if (jSONObjectOptJSONObject != null) {
                String strOptString3 = jSONObjectOptJSONObject.optString("RequestInformation");
                strOptString = jSONObjectOptJSONObject.optString("ConsentApi");
                str5 = strOptString3;
            } else {
                strOptString = null;
                str5 = null;
            }
            String str19 = strOptString;
            String str110 = str5;
            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            z4 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z4) {
                if (z4) {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string22 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    str7 = "identifier";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string22);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string22);
                    i2 = 0;
                    z5 = true;
                }
                hVar3 = null;
                sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
                z6 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z6) {
                    aVar3 = aVar2;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string118 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb19 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP3 = dVar3.p(string118);
                        if (strP3 != null) {
                            strP3 = dVar3.o();
                        }
                        sb19.append(strP3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb19.toString(), 0));
                    }
                } else {
                    if (z6) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string23 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        aVar3 = aVar2;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string23);
                        StringBuilder sb110 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP4 = dVar4.p(string23);
                        if (strP4 != null) {
                            strP4 = dVar4.o();
                        }
                        sb110.append(strP4);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb110.toString(), 0));
                    } else {
                        aVar3 = aVar2;
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string119 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb111 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strP3 = dVar3.p(string119);
                            if (strP3 != null) {
                                strP3 = dVar3.o();
                            }
                            sb111.append(strP3);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb111.toString(), 0));
                        }
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z5) {
                        sharedPreferences3 = hVar3;
                    }
                } else if (z5) {
                    sharedPreferences3 = hVar3;
                }
                string4 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string4 == null) {
                    string4 = "";
                }
                jSONObject3.put(str7, string4);
                jSONObject3.put("purposes", a(str, jSONObject));
                jSONObject3.put("requestInformation", str110);
                jSONObject5 = jSONObject4;
                str3 = "consentApi";
                jSONObject5.put(str3, str19);
                str6 = "consentPayload";
                jSONObject5.put(str6, jSONObject3);
                str2 = str6;
                str4 = "GoogleAdInfo";
            } else {
                str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            }
            str7 = "identifier";
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                i2 = 0;
                z5 = true;
            } else {
                aVar2 = null;
                i2 = 0;
                z5 = false;
                hVar3 = null;
            }
            sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
            z6 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z6) {
                aVar3 = aVar2;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string1110 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb112 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP3 = dVar3.p(string1110);
                    if (strP3 != null) {
                        strP3 = dVar3.o();
                    }
                    sb112.append(strP3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb112.toString(), 0));
                }
            } else {
                if (z6) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i2);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string24 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    aVar3 = aVar2;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string24);
                    StringBuilder sb113 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP4 = dVar4.p(string24);
                    if (strP4 != null) {
                        strP4 = dVar4.o();
                    }
                    sb113.append(strP4);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb113.toString(), 0));
                } else {
                    aVar3 = aVar2;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string1111 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb114 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP3 = dVar3.p(string1111);
                        if (strP3 != null) {
                            strP3 = dVar3.o();
                        }
                        sb114.append(strP3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb114.toString(), 0));
                    }
                }
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z5) {
                    sharedPreferences3 = hVar3;
                }
            } else if (z5) {
                sharedPreferences3 = hVar3;
            }
            string4 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
            if (string4 == null) {
                string4 = "";
            }
            jSONObject3.put(str7, string4);
            jSONObject3.put("purposes", a(str, jSONObject));
            jSONObject3.put("requestInformation", str110);
            jSONObject5 = jSONObject4;
            str3 = "consentApi";
            jSONObject5.put(str3, str19);
            str6 = "consentPayload";
            jSONObject5.put(str6, jSONObject3);
            str2 = str6;
            str4 = "GoogleAdInfo";
        } else {
            str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            str2 = "consentPayload";
            str3 = "consentApi";
            str4 = "GoogleAdInfo";
            jSONObject5 = jSONObject4;
        }
        sharedPreferences2 = context.getSharedPreferences(str8, 0);
        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
        } else {
            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
        }
        if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string1112 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb115 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            strP = dVar.p(string1112);
            if (strP == null) {
                strP = dVar.o();
            }
            y.a(sb115, strP, context, 0, sharedPreferences2);
        }
    }

    public final void b(Context context, JSONObject jSONObject) {
        OTLogger.a("GoogleAdInfo", 4, "Getting AdvertisingIdClient info in BG thread");
        try {
            boolean zIsLimitAdTrackingEnabled = AdvertisingIdClient.getAdvertisingIdInfo(context).isLimitAdTrackingEnabled();
            if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).o(zIsLimitAdTrackingEnabled)) {
                c(context, jSONObject, zIsLimitAdTrackingEnabled);
            }
        } catch (Exception e) {
            c0.a(e, new StringBuilder("Error on saveAndConsentLogGooglePermissionState. Error = "), 6, "GoogleAdInfo");
        }
    }

    public final void d(final Context context, final JSONObject jSONObject) {
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Helper.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(context, jSONObject);
            }
        }).start();
    }
}
