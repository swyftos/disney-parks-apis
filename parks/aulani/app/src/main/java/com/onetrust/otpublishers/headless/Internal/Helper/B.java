package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class B {
    /* JADX WARN: Code duplicated, block: B:100:0x0278 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:102:0x028f A[Catch: JSONException -> 0x032b, TRY_LEAVE, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02a0 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ba A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:115:0x02cf A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:142:0x034c  */
    /* JADX WARN: Code duplicated, block: B:145:0x035d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x035f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0365  */
    /* JADX WARN: Code duplicated, block: B:150:0x0376  */
    /* JADX WARN: Code duplicated, block: B:153:0x038b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0394  */
    /* JADX WARN: Code duplicated, block: B:156:0x0395 A[PHI: r4
  0x0395: PHI (r4v21 int) = (r4v20 int), (r4v34 int) binds: [B:144:0x035b, B:155:0x0394] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0399  */
    /* JADX WARN: Code duplicated, block: B:159:0x039f  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e4 A[Catch: JSONException -> 0x041a, TryCatch #4 {JSONException -> 0x041a, blocks: (B:168:0x03d1, B:170:0x03e4, B:172:0x03f0, B:174:0x0401, B:176:0x040d, B:175:0x0406, B:171:0x03e9), top: B:189:0x03d1 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03e9 A[Catch: JSONException -> 0x041a, TryCatch #4 {JSONException -> 0x041a, blocks: (B:168:0x03d1, B:170:0x03e4, B:172:0x03f0, B:174:0x0401, B:176:0x040d, B:175:0x0406, B:171:0x03e9), top: B:189:0x03d1 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0401 A[Catch: JSONException -> 0x041a, TryCatch #4 {JSONException -> 0x041a, blocks: (B:168:0x03d1, B:170:0x03e4, B:172:0x03f0, B:174:0x0401, B:176:0x040d, B:175:0x0406, B:171:0x03e9), top: B:189:0x03d1 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0406 A[Catch: JSONException -> 0x041a, TryCatch #4 {JSONException -> 0x041a, blocks: (B:168:0x03d1, B:170:0x03e4, B:172:0x03f0, B:174:0x0401, B:176:0x040d, B:175:0x0406, B:171:0x03e9), top: B:189:0x03d1 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:193:0x0295 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:56:0x0149  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150  */
    /* JADX WARN: Code duplicated, block: B:59:0x0153  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x017b  */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:69:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a9 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c4 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f7 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0211 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0221  */
    /* JADX WARN: Code duplicated, block: B:92:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0231 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0237 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0250 A[Catch: JSONException -> 0x032b, TryCatch #5 {JSONException -> 0x032b, blocks: (B:71:0x01a3, B:73:0x01b0, B:75:0x01c4, B:90:0x0227, B:93:0x0231, B:95:0x023c, B:97:0x0250, B:101:0x027c, B:117:0x02e5, B:123:0x02f2, B:126:0x02fb, B:100:0x0278, B:94:0x0237, B:102:0x028f, B:106:0x0298, B:110:0x02a6, B:112:0x02ba, B:116:0x02d3, B:115:0x02cf, B:109:0x02a0, B:77:0x01e6, B:81:0x01ef, B:85:0x01fd, B:87:0x0211, B:84:0x01f7, B:72:0x01a9), top: B:191:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0277  */
    public static void a(Context context, JSONObject jSONObject, boolean z) {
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
        int i;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        JSONObject jSONObject6;
        String string2;
        JSONObject jSONObject7;
        String string3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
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
        String strD3;
        String string4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strD4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        String str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z7) {
            if (C0158h.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string5);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
        boolean z8 = com.onetrust.otpublishers.headless.cmp.g.a;
        try {
            if (z8) {
                if (C0158h.a(Boolean.FALSE, (z8 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    hVar2 = hVar;
                    StringBuilder sbA = C0152b.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strD5 = dVar5.d(string6);
                    if (strD5 == null) {
                        strD5 = dVar5.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences6, t.a(sbA, strD5, context, 0));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = hVar2;
                } else {
                    sharedPreferences = sharedPreferences5;
                }
                string = sharedPreferences.getString("OTT_CULTURE_COMMON_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject2 = new JSONObject();
                } else {
                    try {
                        jSONObject2 = new JSONObject(string);
                    } catch (JSONException e) {
                        C0159i.a(e, new StringBuilder("error while returning common data, err: "), 6, "OneTrust");
                        jSONObject2 = new JSONObject();
                    }
                }
                if (z) {
                    str = "OPT_OUT";
                } else {
                    str = "CONFIRMED";
                }
                jSONObject3 = new JSONObject();
                jSONObject4 = new JSONObject();
                str2 = "consentPayload";
                str3 = "GoogleAdInfo";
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
                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                                        z6 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                                                strD4 = dVar4.d(string8);
                                                if (strD4 != null) {
                                                    strD4 = dVar4.d();
                                                }
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb.append(strD4).toString(), 0));
                                            } else {
                                                aVar3 = aVar2;
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                    strD3 = dVar3.d(string9);
                                                    if (strD3 != null) {
                                                        strD3 = dVar3.d();
                                                    }
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb2.append(strD3).toString(), 0));
                                                }
                                            }
                                        } else {
                                            aVar3 = aVar2;
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                try {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } catch (JSONException e2) {
                                                    e = e2;
                                                    jSONObject5 = jSONObject4;
                                                    str4 = "consentApi";
                                                    str6 = str2;
                                                    str2 = str6;
                                                    str3 = "GoogleAdInfo";
                                                    C0159i.a(e, new StringBuilder("Error in creating Google Ad CL payload :"), 6, str3);
                                                    i = 0;
                                                    sharedPreferences2 = context.getSharedPreferences(str8, 0);
                                                    z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                    if (z3) {
                                                        if (z3) {
                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                            String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            StringBuilder sbA2 = C0152b.a("activeprofileId = ", string10, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                            strD2 = dVar2.d(string10);
                                                            if (strD2 == null) {
                                                                strD2 = dVar2.d();
                                                            }
                                                            C0156f.a(sbA2, strD2, context, 0, sharedPreferences2);
                                                        } else {
                                                            i = 0;
                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                                            } else {
                                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                                            }
                                                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                                String string11 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                                strD = dVar.d(string11);
                                                                if (strD == null) {
                                                                    strD = dVar.d();
                                                                }
                                                                C0156f.a(sb3, strD, context, 0, sharedPreferences2);
                                                            }
                                                        }
                                                    } else {
                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                                        } else {
                                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                                        }
                                                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                            String string12 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                            strD = dVar.d(string12);
                                                            if (strD == null) {
                                                                strD = dVar.d();
                                                            }
                                                            C0156f.a(sb4, strD, context, 0, sharedPreferences2);
                                                        }
                                                    }
                                                    boolean z9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                    com.onetrust.otpublishers.headless.Internal.Network.c cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
                                                    String string13 = jSONObject5.getString(str4);
                                                    String str11 = str2;
                                                    jSONObject6 = jSONObject5.getJSONObject(str11);
                                                    if (jSONObject6 instanceof JSONObject) {
                                                        string2 = JSONObjectInstrumentation.toString(jSONObject6);
                                                    } else {
                                                        string2 = jSONObject6.toString();
                                                    }
                                                    cVar.a(string13, 3, string2);
                                                    StringBuilder sb5 = new StringBuilder("GoogleAd consent obj");
                                                    jSONObject7 = jSONObject5.getJSONObject(str11);
                                                    if (jSONObject7 instanceof JSONObject) {
                                                        string3 = JSONObjectInstrumentation.toString(jSONObject7);
                                                    } else {
                                                        string3 = jSONObject7.toString();
                                                    }
                                                    OTLogger.a(str3, 4, sb5.append(string3).toString());
                                                    return;
                                                }
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string14 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strD3 = dVar3.d(string14);
                                                if (strD3 != null) {
                                                    strD3 = dVar3.d();
                                                }
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb6.append(strD3).toString(), 0));
                                            }
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a && z5) {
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
                                        str4 = "consentApi";
                                        jSONObject5.put(str4, str9);
                                        str6 = str2;
                                        jSONObject5.put(str6, jSONObject3);
                                        str2 = str6;
                                        str3 = "GoogleAdInfo";
                                    } else {
                                        str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                    }
                                    jSONObject5.put(str6, jSONObject3);
                                    str2 = str6;
                                    str3 = "GoogleAdInfo";
                                } catch (JSONException e3) {
                                    e = e3;
                                    str2 = str6;
                                    str3 = "GoogleAdInfo";
                                    C0159i.a(e, new StringBuilder("Error in creating Google Ad CL payload :"), 6, str3);
                                }
                                jSONObject5.put(str4, str9);
                                str6 = str2;
                            } catch (JSONException e4) {
                                e = e4;
                                str6 = str2;
                                str2 = str6;
                                str3 = "GoogleAdInfo";
                                C0159i.a(e, new StringBuilder("Error in creating Google Ad CL payload :"), 6, str3);
                                i = 0;
                                sharedPreferences2 = context.getSharedPreferences(str8, 0);
                                z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z3) {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                    } else {
                                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string15 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strD = dVar.d(string15);
                                        if (strD == null) {
                                            strD = dVar.d();
                                        }
                                        C0156f.a(sb7, strD, context, 0, sharedPreferences2);
                                    }
                                } else {
                                    if (z3) {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string16 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sbA3 = C0152b.a("activeprofileId = ", string16, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strD2 = dVar2.d(string16);
                                        if (strD2 == null) {
                                            strD2 = dVar2.d();
                                        }
                                        C0156f.a(sbA3, strD2, context, 0, sharedPreferences2);
                                    } else {
                                        i = 0;
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                        } else {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string17 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strD = dVar.d(string17);
                                            if (strD == null) {
                                                strD = dVar.d();
                                            }
                                            C0156f.a(sb8, strD, context, 0, sharedPreferences2);
                                        }
                                    }
                                }
                                boolean z10 = com.onetrust.otpublishers.headless.cmp.g.a;
                                com.onetrust.otpublishers.headless.Internal.Network.c cVar2 = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
                                String string18 = jSONObject5.getString(str4);
                                String str12 = str2;
                                jSONObject6 = jSONObject5.getJSONObject(str12);
                                if (jSONObject6 instanceof JSONObject) {
                                    string2 = jSONObject6.toString();
                                } else {
                                    string2 = JSONObjectInstrumentation.toString(jSONObject6);
                                }
                                cVar2.a(string18, 3, string2);
                                StringBuilder sb9 = new StringBuilder("GoogleAd consent obj");
                                jSONObject7 = jSONObject5.getJSONObject(str12);
                                if (jSONObject7 instanceof JSONObject) {
                                    string3 = jSONObject7.toString();
                                } else {
                                    string3 = JSONObjectInstrumentation.toString(jSONObject7);
                                }
                                OTLogger.a(str3, 4, sb9.append(string3).toString());
                                return;
                            }
                            str7 = "identifier";
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                try {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } catch (JSONException e5) {
                                    e = e5;
                                    jSONObject5 = jSONObject4;
                                    str4 = "consentApi";
                                    str6 = str2;
                                    str2 = str6;
                                    str3 = "GoogleAdInfo";
                                    C0159i.a(e, new StringBuilder("Error in creating Google Ad CL payload :"), 6, str3);
                                    i = 0;
                                    sharedPreferences2 = context.getSharedPreferences(str8, 0);
                                    z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z3) {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                        } else {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string19 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strD = dVar.d(string19);
                                            if (strD == null) {
                                                strD = dVar.d();
                                            }
                                            C0156f.a(sb10, strD, context, 0, sharedPreferences2);
                                        }
                                    } else {
                                        if (z3) {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string110 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sbA4 = C0152b.a("activeprofileId = ", string110, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strD2 = dVar2.d(string110);
                                            if (strD2 == null) {
                                                strD2 = dVar2.d();
                                            }
                                            C0156f.a(sbA4, strD2, context, 0, sharedPreferences2);
                                        } else {
                                            i = 0;
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                                            } else {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string111 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb11 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strD = dVar.d(string111);
                                                if (strD == null) {
                                                    strD = dVar.d();
                                                }
                                                C0156f.a(sb11, strD, context, 0, sharedPreferences2);
                                            }
                                        }
                                    }
                                    boolean z11 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    com.onetrust.otpublishers.headless.Internal.Network.c cVar3 = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
                                    String string112 = jSONObject5.getString(str4);
                                    String str13 = str2;
                                    jSONObject6 = jSONObject5.getJSONObject(str13);
                                    if (jSONObject6 instanceof JSONObject) {
                                        string2 = jSONObject6.toString();
                                    } else {
                                        string2 = JSONObjectInstrumentation.toString(jSONObject6);
                                    }
                                    cVar3.a(string112, 3, string2);
                                    StringBuilder sb12 = new StringBuilder("GoogleAd consent obj");
                                    jSONObject7 = jSONObject5.getJSONObject(str13);
                                    if (jSONObject7 instanceof JSONObject) {
                                        string3 = jSONObject7.toString();
                                    } else {
                                        string3 = JSONObjectInstrumentation.toString(jSONObject7);
                                    }
                                    OTLogger.a(str3, 4, sb12.append(string3).toString());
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
                            z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z6) {
                                aVar3 = aVar2;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string113 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb13 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strD3 = dVar3.d(string113);
                                    if (strD3 != null) {
                                        strD3 = dVar3.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb13.append(strD3).toString(), 0));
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
                                    StringBuilder sb14 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strD4 = dVar4.d(string20);
                                    if (strD4 != null) {
                                        strD4 = dVar4.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb14.append(strD4).toString(), 0));
                                } else {
                                    aVar3 = aVar2;
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string114 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sb15 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strD3 = dVar3.d(string114);
                                        if (strD3 != null) {
                                            strD3 = dVar3.d();
                                        }
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb15.append(strD3).toString(), 0));
                                    }
                                }
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                            str4 = "consentApi";
                        } catch (JSONException e6) {
                            e = e6;
                        }
                    } catch (JSONException e7) {
                        e = e7;
                        str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                        str4 = "consentApi";
                        str6 = str2;
                        jSONObject5 = jSONObject4;
                    }
                } else {
                    str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                    str4 = "consentApi";
                    jSONObject5 = jSONObject4;
                }
                i = 0;
                sharedPreferences2 = context.getSharedPreferences(str8, 0);
                z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string115 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb16 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD = dVar.d(string115);
                        if (strD == null) {
                            strD = dVar.d();
                        }
                        C0156f.a(sb16, strD, context, 0, sharedPreferences2);
                    }
                } else {
                    if (z3) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string116 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA5 = C0152b.a("activeprofileId = ", string116, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD2 = dVar2.d(string116);
                        if (strD2 == null) {
                            strD2 = dVar2.d();
                        }
                        C0156f.a(sbA5, strD2, context, 0, sharedPreferences2);
                    } else {
                        i = 0;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string117 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb17 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD = dVar.d(string117);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            C0156f.a(sb17, strD, context, 0, sharedPreferences2);
                        }
                    }
                }
                boolean z12 = com.onetrust.otpublishers.headless.cmp.g.a;
                com.onetrust.otpublishers.headless.Internal.Network.c cVar4 = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
                String string118 = jSONObject5.getString(str4);
                String str14 = str2;
                jSONObject6 = jSONObject5.getJSONObject(str14);
                if (jSONObject6 instanceof JSONObject) {
                    string2 = jSONObject6.toString();
                } else {
                    string2 = JSONObjectInstrumentation.toString(jSONObject6);
                }
                cVar4.a(string118, 3, string2);
                StringBuilder sb18 = new StringBuilder("GoogleAd consent obj");
                jSONObject7 = jSONObject5.getJSONObject(str14);
                if (jSONObject7 instanceof JSONObject) {
                    string3 = jSONObject7.toString();
                } else {
                    string3 = JSONObjectInstrumentation.toString(jSONObject7);
                }
                OTLogger.a(str3, 4, sb18.append(string3).toString());
                return;
            }
            sharedPreferences5 = sharedPreferences5;
            aVar = aVar;
            com.onetrust.otpublishers.headless.Internal.Network.c cVar5 = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
            String string119 = jSONObject5.getString(str4);
            String str15 = str2;
            jSONObject6 = jSONObject5.getJSONObject(str15);
            if (jSONObject6 instanceof JSONObject) {
                string2 = jSONObject6.toString();
            } else {
                string2 = JSONObjectInstrumentation.toString(jSONObject6);
            }
            cVar5.a(string119, 3, string2);
            StringBuilder sb19 = new StringBuilder("GoogleAd consent obj");
            jSONObject7 = jSONObject5.getJSONObject(str15);
            if (jSONObject7 instanceof JSONObject) {
                string3 = jSONObject7.toString();
            } else {
                string3 = JSONObjectInstrumentation.toString(jSONObject7);
            }
            OTLogger.a(str3, 4, sb19.append(string3).toString());
            return;
        } catch (JSONException e8) {
            C0159i.a(e8, new StringBuilder("Error while logging consent for GoogleAd."), 6, str3);
            return;
        }
        hVar2 = hVar;
        if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string21 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb20 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strD6 = dVar6.d(string21);
            if (strD6 == null) {
                strD6 = dVar6.d();
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences6, t.a(sb20, strD6, context, 0));
        }
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            jSONObject2 = new JSONObject(string);
        } else {
            jSONObject2 = new JSONObject();
        }
        if (z) {
            str = "OPT_OUT";
        } else {
            str = "CONFIRMED";
        }
        jSONObject3 = new JSONObject();
        jSONObject4 = new JSONObject();
        str2 = "consentPayload";
        str3 = "GoogleAdInfo";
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
            String str16 = strOptString;
            String str17 = str5;
            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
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
                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z6) {
                    aVar3 = aVar2;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string1110 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb110 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD3 = dVar3.d(string1110);
                        if (strD3 != null) {
                            strD3 = dVar3.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb110.append(strD3).toString(), 0));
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
                        StringBuilder sb111 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD4 = dVar4.d(string23);
                        if (strD4 != null) {
                            strD4 = dVar4.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb111.append(strD4).toString(), 0));
                    } else {
                        aVar3 = aVar2;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string1111 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb112 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD3 = dVar3.d(string1111);
                            if (strD3 != null) {
                                strD3 = dVar3.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb112.append(strD3).toString(), 0));
                        }
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                jSONObject3.put("requestInformation", str17);
                jSONObject5 = jSONObject4;
                str4 = "consentApi";
                jSONObject5.put(str4, str16);
                str6 = str2;
                jSONObject5.put(str6, jSONObject3);
                str2 = str6;
                str3 = "GoogleAdInfo";
            } else {
                str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            }
            str7 = "identifier";
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
            z6 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z6) {
                aVar3 = aVar2;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string1112 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb113 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD3 = dVar3.d(string1112);
                    if (strD3 != null) {
                        strD3 = dVar3.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb113.append(strD3).toString(), 0));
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
                    StringBuilder sb114 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD4 = dVar4.d(string24);
                    if (strD4 != null) {
                        strD4 = dVar4.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb114.append(strD4).toString(), 0));
                } else {
                    aVar3 = aVar2;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string1113 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb115 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD3 = dVar3.d(string1113);
                        if (strD3 != null) {
                            strD3 = dVar3.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb115.append(strD3).toString(), 0));
                    }
                }
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
            jSONObject3.put("requestInformation", str17);
            jSONObject5 = jSONObject4;
            str4 = "consentApi";
            jSONObject5.put(str4, str16);
            str6 = str2;
            jSONObject5.put(str6, jSONObject3);
            str2 = str6;
            str3 = "GoogleAdInfo";
        } else {
            str8 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            str4 = "consentApi";
            jSONObject5 = jSONObject4;
        }
        i = 0;
        sharedPreferences2 = context.getSharedPreferences(str8, 0);
        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string1114 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb116 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strD = dVar.d(string1114);
                if (strD == null) {
                    strD = dVar.d();
                }
                C0156f.a(sb116, strD, context, 0, sharedPreferences2);
            }
        } else {
            if (z3) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string1115 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA6 = C0152b.a("activeprofileId = ", string1115, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strD2 = dVar2.d(string1115);
                if (strD2 == null) {
                    strD2 = dVar2.d();
                }
                C0156f.a(sbA6, strD2, context, 0, sharedPreferences2);
            } else {
                i = 0;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string1116 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb117 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD = dVar.d(string1116);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    C0156f.a(sb117, strD, context, 0, sharedPreferences2);
                }
            }
        }
        boolean z13 = com.onetrust.otpublishers.headless.cmp.g.a;
    }

    public final void b(final Context context, final JSONObject jSONObject) {
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Helper.B$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(context, jSONObject);
            }
        }).start();
    }

    public final void a(Context context, JSONObject jSONObject) {
        OTLogger.a("GoogleAdInfo", 4, "Getting AdvertisingIdClient info in BG thread");
        try {
            boolean zIsLimitAdTrackingEnabled = AdvertisingIdClient.getAdvertisingIdInfo(context).isLimitAdTrackingEnabled();
            if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).c(zIsLimitAdTrackingEnabled)) {
                a(context, jSONObject, zIsLimitAdTrackingEnabled);
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Error on saveAndConsentLogGooglePermissionState. Error = "), 6, "GoogleAdInfo");
        }
    }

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
                C0159i.a(e, new StringBuilder("Error on getting Google Ad purposeID. Error = "), 6, "GoogleAdInfo");
            }
        }
        return jSONArray;
    }
}
