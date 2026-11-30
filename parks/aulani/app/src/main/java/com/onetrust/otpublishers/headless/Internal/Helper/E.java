package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class E {
    public final Context a;

    public E(Context context) {
        this.a = context;
    }

    public static String b(String str) {
        try {
            return str.contains("_") ? str.split("_")[1] : "";
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while getting the iab group id "), 6, "IABHelper");
            return "";
        }
    }

    public final int a(String str, String str2, String str3, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, boolean z, JSONObject jSONObject) {
        boolean zA;
        String string = eVar.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        try {
            zA = new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).a(jSONObject);
        } catch (JSONException e) {
            C0164n.a("error on checking reconsent for IAB status, ", e, 3, "IABHelper");
            zA = false;
        }
        boolean zEqualsIgnoreCase = "active".equalsIgnoreCase(str3);
        try {
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return zEqualsIgnoreCase ? 1 : 0;
            }
            JSONObject jSONObject2 = new JSONObject(string);
            if (jSONObject2.getJSONObject(str2).has(str)) {
                return !zA ? jSONObject2.getJSONObject(str2).getInt(str) : zEqualsIgnoreCase ? 1 : 0;
            }
            if (z) {
                return zEqualsIgnoreCase ? 1 : 0;
            }
            return -1;
        } catch (JSONException e2) {
            C0164n.a("unable to get iab consent status", e2, 3, "IABHelper");
            return zEqualsIgnoreCase ? 1 : 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    public final String c(String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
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
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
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
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OT_IAB_PURPOSE_TYPES", ""));
            if (jSONObject.has(str)) {
                OTLogger.a("IABHelper", 3, "IAB type of " + str + ": " + jSONObject.getString(str));
                return jSONObject.getString(str);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while getting IAB type of updated group : "), 6, "IABHelper");
        }
        return "";
    }

    public final boolean e(String str) {
        boolean z = false;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c(str)) && (c(str).equals("purposes") || c(str).equals("special_feature_opt_ins"))) {
            z = true;
        }
        OTLogger.a("IABHelper", 3, "IAB group " + str + " : " + z);
        return z;
    }

    public static String d(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (!jSONObject.has("Language") || jSONObject.isNull("Language")) {
            return "en";
        }
        try {
            jSONObject2 = jSONObject.getJSONObject("Language");
        } catch (JSONException e) {
            C0161k.a(e, new StringBuilder("Error while getting lang, err"), 6, "IABHelper");
        }
        String strOptString = com.onetrust.otpublishers.headless.Internal.d.d(jSONObject2.optString("Culture")) ? "en" : jSONObject2.optString("Culture");
        return (strOptString.length() <= 2 || !strOptString.contains("-")) ? strOptString : strOptString.split("-")[0].toLowerCase(Locale.ENGLISH);
    }

    public static JSONArray b(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.length(); i++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i).toString()));
                }
            } catch (Exception e) {
                C0160j.a(e, new StringBuilder("error in getting legInt ids : "), 6, "IABHelper");
            }
        }
        OTLogger.a("IABHelper", 3, "legInt consent " + (!(jSONArray instanceof JSONArray) ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray)));
        return jSONArray;
    }

    public static JSONArray c(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.length(); i++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i).toString()));
                }
            } catch (Exception e) {
                C0160j.a(e, new StringBuilder("error in getting specialFeatureOptIns ids : "), 6, "IABHelper");
            }
        }
        OTLogger.a("IABHelper", 3, "specialFeatureOptIns consent " + (!(jSONArray instanceof JSONArray) ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray)));
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0392 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:107:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:108:0x03b0 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x03c5 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x03d1 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x03db A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:119:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:123:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:124:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:127:0x040b A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0417  */
    /* JADX WARN: Code duplicated, block: B:130:0x041c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x041e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x0431 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0433 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0439 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0452 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x046d A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0471 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0478 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0492 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:151:0x04ae A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x04b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:157:0x04bf A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x04cc A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x050b  */
    /* JADX WARN: Code duplicated, block: B:162:0x050c A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x051c A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0532 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x01c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0135 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x013d A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0158 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0175  */
    /* JADX WARN: Code duplicated, block: B:37:0x017d A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0184 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x019e A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0202 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0244  */
    /* JADX WARN: Code duplicated, block: B:73:0x0264 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x027a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0282 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0294 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x02c0 A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02cc A[Catch: Exception -> 0x0549, TryCatch #1 {Exception -> 0x0549, blocks: (B:11:0x009a, B:13:0x00ad, B:15:0x00c1, B:26:0x0124, B:29:0x0135, B:31:0x0144, B:33:0x0158, B:42:0x01a7, B:49:0x01b7, B:51:0x01c3, B:61:0x01ef, B:62:0x01f7, B:68:0x0220, B:70:0x0248, B:66:0x0202, B:71:0x0250, B:73:0x0264, B:75:0x026a, B:77:0x027c, B:79:0x0282, B:81:0x028d, B:83:0x02a7, B:85:0x02c0, B:87:0x02cc, B:88:0x02d0, B:82:0x0294, B:60:0x01ea, B:56:0x01e1, B:35:0x0177, B:37:0x017d, B:39:0x018a, B:41:0x019e, B:38:0x0184, B:30:0x013d, B:17:0x00e7, B:19:0x00ed, B:21:0x00fa, B:23:0x010e, B:20:0x00f4, B:12:0x00a3), top: B:179:0x0094, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x033a A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x033f A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0374 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0376 A[Catch: Exception -> 0x0547, TryCatch #2 {Exception -> 0x0547, blocks: (B:90:0x02f8, B:92:0x033a, B:94:0x0346, B:102:0x0392, B:105:0x03a7, B:121:0x03ee, B:125:0x03ff, B:127:0x040b, B:132:0x0420, B:135:0x0433, B:137:0x043e, B:139:0x0452, B:149:0x04a5, B:155:0x04b6, B:157:0x04bf, B:159:0x04d8, B:166:0x0532, B:167:0x0536, B:162:0x050c, B:164:0x051c, B:158:0x04cc, B:136:0x0439, B:140:0x046d, B:142:0x0471, B:144:0x047e, B:146:0x0492, B:143:0x0478, B:108:0x03b0, B:110:0x03c5, B:112:0x03d1, B:113:0x03d5, B:115:0x03db, B:97:0x0376, B:100:0x038a, B:93:0x033f), top: B:181:0x02f8 }] */
    public final void a(Context context, String str) {
        String str2;
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        boolean z2;
        SharedPreferences sharedPreferences;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences2;
        String string;
        JSONObject jSONObject2;
        boolean zOptBoolean;
        int i;
        String string2;
        String str3;
        String str4;
        boolean z4;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str5;
        String str6;
        String string3;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        F f;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        boolean z5;
        boolean z6;
        boolean z7;
        SharedPreferences defaultSharedPreferences;
        SharedPreferences sharedPreferences3;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z9;
        String string4;
        String string5;
        String strH;
        JSONObject jSONObject5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        String string6;
        JSONObject jSONObject6;
        JSONObject jSONObjectK;
        JSONObject jSONObject7;
        JSONObject jSONObject8;
        boolean z10;
        JSONObject jSONObject9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        String str7 = "publisher";
        String str8 = "LegIntSettings";
        OTLogger.a("IABHelper", 3, "parsing vendor list");
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        try {
            JSONObject jSONObject10 = new JSONObject(str);
            int iOptInt = jSONObject10.optInt("tcfPolicyVersion", 1);
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
            Q.a(context, eVar8, gVar2.g());
            JSONObject jSONObject11 = new JSONObject();
            JSONObject jSONObject12 = jSONObject10.getJSONObject("vendors");
            int i2 = eVar8.b().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
            JSONObject jSONObject13 = new JSONObject();
            String str9 = "iab2GVLVersion";
            if (gVar2.n()) {
                str9 = "iab2V2GVLVersion";
            }
            String str10 = str9;
            SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z11 = com.onetrust.otpublishers.headless.cmp.g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3 = null;
            try {
                try {
                    if (z11) {
                        if (z11) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string7 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            jSONObject = jSONObject13;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string7);
                            hVar = null;
                        }
                        z = true;
                        z2 = z;
                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z3) {
                            if (z3) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                hVar2 = hVar;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string8);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                                sharedPreferences2 = aVar;
                            } else if (z2) {
                                sharedPreferences2 = hVar2;
                            } else {
                                sharedPreferences2 = sharedPreferences4;
                            }
                            string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                try {
                                    jSONObject2 = new JSONObject(string);
                                } catch (JSONException e) {
                                    try {
                                        OTLogger.a("OneTrust", 6, "error while returning culture domain data, err: " + e.getMessage());
                                        jSONObject2 = new JSONObject();
                                    } catch (Exception e2) {
                                        e = e2;
                                        str2 = "IABHelper";
                                        C0160j.a(e, new StringBuilder("error while parsing Global vendor list : "), 6, str2);
                                        return;
                                    }
                                }
                                zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                                i = 0;
                                while (i < jSONObject12.length()) {
                                    if (zOptBoolean) {
                                        z10 = zOptBoolean;
                                        if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                                            jSONObject9 = jSONObject;
                                        }
                                        jSONObject = jSONObject9;
                                        i++;
                                        zOptBoolean = z10;
                                    } else {
                                        z10 = zOptBoolean;
                                    }
                                    String string9 = jSONObject12.names().get(i).toString();
                                    JSONObject jSONObject14 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                                    jSONObject9 = jSONObject;
                                    jSONObject9.put(string9, jSONObject14);
                                    jSONObject = jSONObject9;
                                    i++;
                                    zOptBoolean = z10;
                                }
                                JSONObject jSONObject15 = jSONObject;
                                string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                                str3 = str8;
                                if (jSONObject2.has(str3) || jSONObject2.isNull(str3)) {
                                    str4 = "OTT_DEFAULT_USER";
                                    z4 = false;
                                } else {
                                    z4 = jSONObject2.getJSONObject(str3).getBoolean("PAllowLI");
                                    str4 = "OTT_DEFAULT_USER";
                                }
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string2) && !new OTPublishersHeadlessSDK(context).shouldShowBanner()) {
                                    jSONObject3 = new JSONObject(string2);
                                } else {
                                    eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                                    jSONObject3 = jSONObject11;
                                }
                                JSONObject jSONObject16 = jSONObject2.getJSONObject("OverriddenVendors");
                                String strOptString = jSONObject2.optString("VendorConsentModel", "");
                                jSONObject4 = new JSONObject();
                                str5 = str7;
                                if (jSONObject2.has(str5)) {
                                    jSONObject8 = jSONObject2.getJSONObject(str5);
                                    if (jSONObject8.has("restrictions")) {
                                        jSONObject4 = jSONObject8.getJSONObject("restrictions");
                                    }
                                }
                                str6 = str4;
                                str2 = "IABHelper";
                                OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject15.length() + " " + jSONObject15);
                                a(jSONObject4, jSONObject15);
                                OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject15.length() + " " + jSONObject15);
                                a(eVar8, z4, jSONObject3, jSONObject15, jSONObject16, strOptString);
                                SharedPreferences.Editor editorEdit = eVar8.b().edit();
                                if (jSONObject10 instanceof JSONObject) {
                                    string3 = JSONObjectInstrumentation.toString(jSONObject10);
                                } else {
                                    string3 = jSONObject10.toString();
                                }
                                editorEdit.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                                eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                                f = new F(context);
                                if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                    string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        string6 = "";
                                    }
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        jSONObject6 = new JSONObject();
                                        jSONObjectK = f.c.k();
                                        eVar3 = eVar8;
                                        if (jSONObjectK.has("fetch")) {
                                            jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                            if (jSONObject7.has("syncGroups")) {
                                                jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                            }
                                        }
                                        boolean zHas = jSONObject6.has(string6) ? jSONObject6.getJSONObject(string6).has("tcStringV2Decoded") : false;
                                        z5 = zHas;
                                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                        } else {
                                            z7 = false;
                                        }
                                        if ((!z5 && !z7) || z6) {
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string10 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string10);
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar2 = null;
                                                    } else {
                                                        aVar2 = null;
                                                        z9 = false;
                                                    }
                                                }
                                                z9 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                    z9 = true;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a && z9) {
                                                sharedPreferences3 = aVar2;
                                            } else if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                            } else {
                                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                            }
                                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                            f.a(string4, string5);
                                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                                jSONObject5 = new JSONObject(strH);
                                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                                }
                                            }
                                            if (z6) {
                                                gVar.b(3);
                                            }
                                        }
                                        a(gVar, gVar.j());
                                        a(I.a(context));
                                        return;
                                    }
                                    eVar3 = eVar8;
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string11 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string12 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string12);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string13 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string13);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string13);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string14 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string14);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            jSONObject2 = new JSONObject();
                            zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                            i = 0;
                            while (i < jSONObject12.length()) {
                                if (zOptBoolean) {
                                    z10 = zOptBoolean;
                                } else {
                                    z10 = zOptBoolean;
                                    if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                                        jSONObject9 = jSONObject;
                                    }
                                    jSONObject = jSONObject9;
                                    i++;
                                    zOptBoolean = z10;
                                }
                                String string15 = jSONObject12.names().get(i).toString();
                                JSONObject jSONObject17 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                                jSONObject9 = jSONObject;
                                jSONObject9.put(string15, jSONObject17);
                                jSONObject = jSONObject9;
                                i++;
                                zOptBoolean = z10;
                            }
                            JSONObject jSONObject18 = jSONObject;
                            string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                            str3 = str8;
                            if (jSONObject2.has(str3)) {
                                str4 = "OTT_DEFAULT_USER";
                                z4 = false;
                            } else {
                                str4 = "OTT_DEFAULT_USER";
                                z4 = false;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                                jSONObject3 = jSONObject11;
                            } else {
                                eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                                jSONObject3 = jSONObject11;
                            }
                            JSONObject jSONObject19 = jSONObject2.getJSONObject("OverriddenVendors");
                            String strOptString2 = jSONObject2.optString("VendorConsentModel", "");
                            jSONObject4 = new JSONObject();
                            str5 = str7;
                            if (jSONObject2.has(str5)) {
                                jSONObject8 = jSONObject2.getJSONObject(str5);
                                if (jSONObject8.has("restrictions")) {
                                    jSONObject4 = jSONObject8.getJSONObject("restrictions");
                                }
                            }
                            str6 = str4;
                            str2 = "IABHelper";
                            OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject18.length() + " " + jSONObject18);
                            a(jSONObject4, jSONObject18);
                            OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject18.length() + " " + jSONObject18);
                            a(eVar8, z4, jSONObject3, jSONObject18, jSONObject19, strOptString2);
                            SharedPreferences.Editor editorEdit2 = eVar8.b().edit();
                            if (jSONObject10 instanceof JSONObject) {
                                string3 = jSONObject10.toString();
                            } else {
                                string3 = JSONObjectInstrumentation.toString(jSONObject10);
                            }
                            editorEdit2.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                            eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                            f = new F(context);
                            if (C0167q.a(gVar.l())) {
                                if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                    string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        string6 = "";
                                    }
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        jSONObject6 = new JSONObject();
                                        jSONObjectK = f.c.k();
                                        eVar3 = eVar8;
                                        if (jSONObjectK.has("fetch")) {
                                            jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                            if (jSONObject7.has("syncGroups")) {
                                                jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                            }
                                        }
                                        if (jSONObject6.has(string6)) {
                                        }
                                        if (zHas) {
                                        }
                                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                        } else {
                                            z7 = false;
                                        }
                                        if (!z5) {
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string16 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string16);
                                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string16);
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar2 = null;
                                                    } else {
                                                        aVar2 = null;
                                                        z9 = false;
                                                    }
                                                }
                                                z9 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                    z9 = true;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z9) {
                                                    sharedPreferences3 = hVar3;
                                                }
                                            } else if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                            } else {
                                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                            }
                                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                            f.a(string4, string5);
                                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                                jSONObject5 = new JSONObject(strH);
                                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                                }
                                            }
                                            if (z6) {
                                                gVar.b(3);
                                            }
                                        } else {
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string17 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string17);
                                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string17);
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar2 = null;
                                                    } else {
                                                        aVar2 = null;
                                                        z9 = false;
                                                    }
                                                }
                                                z9 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                    z9 = true;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z9) {
                                                    sharedPreferences3 = hVar3;
                                                }
                                            } else if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                            } else {
                                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                            }
                                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                            f.a(string4, string5);
                                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                                jSONObject5 = new JSONObject(strH);
                                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                                }
                                            }
                                            if (z6) {
                                                gVar.b(3);
                                            }
                                        }
                                        a(gVar, gVar.j());
                                        a(I.a(context));
                                        return;
                                    }
                                    eVar3 = eVar8;
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string18 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string18);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string18);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string19 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string19);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string19);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string110);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string110);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string111);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    string6 = "";
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    jSONObject6 = new JSONObject();
                                    jSONObjectK = f.c.k();
                                    eVar3 = eVar8;
                                    if (jSONObjectK.has("fetch")) {
                                        jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                        if (jSONObject7.has("syncGroups")) {
                                            jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                        }
                                    }
                                    if (jSONObject6.has(string6)) {
                                    }
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string112);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string112);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string113);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string113);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string114);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string114);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string115);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string115);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string116);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string116);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string117);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string117);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        aVar = aVar;
                        hVar2 = hVar;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z2) {
                                sharedPreferences2 = hVar2;
                            } else {
                                sharedPreferences2 = sharedPreferences4;
                            }
                        } else if (z2) {
                            sharedPreferences2 = hVar2;
                        } else {
                            sharedPreferences2 = sharedPreferences4;
                        }
                        string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                            jSONObject2 = new JSONObject(string);
                            zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                            i = 0;
                            while (i < jSONObject12.length()) {
                                if (zOptBoolean) {
                                    z10 = zOptBoolean;
                                } else {
                                    z10 = zOptBoolean;
                                    if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                                        jSONObject9 = jSONObject;
                                    }
                                    jSONObject = jSONObject9;
                                    i++;
                                    zOptBoolean = z10;
                                }
                                String string118 = jSONObject12.names().get(i).toString();
                                JSONObject jSONObject110 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                                jSONObject9 = jSONObject;
                                jSONObject9.put(string118, jSONObject110);
                                jSONObject = jSONObject9;
                                i++;
                                zOptBoolean = z10;
                            }
                            JSONObject jSONObject111 = jSONObject;
                            string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                            str3 = str8;
                            if (jSONObject2.has(str3)) {
                                str4 = "OTT_DEFAULT_USER";
                                z4 = false;
                            } else {
                                str4 = "OTT_DEFAULT_USER";
                                z4 = false;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                                jSONObject3 = jSONObject11;
                            } else {
                                eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                                jSONObject3 = jSONObject11;
                            }
                            JSONObject jSONObject112 = jSONObject2.getJSONObject("OverriddenVendors");
                            String strOptString3 = jSONObject2.optString("VendorConsentModel", "");
                            jSONObject4 = new JSONObject();
                            str5 = str7;
                            if (jSONObject2.has(str5)) {
                                jSONObject8 = jSONObject2.getJSONObject(str5);
                                if (jSONObject8.has("restrictions")) {
                                    jSONObject4 = jSONObject8.getJSONObject("restrictions");
                                }
                            }
                            str6 = str4;
                            str2 = "IABHelper";
                            OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject111.length() + " " + jSONObject111);
                            a(jSONObject4, jSONObject111);
                            OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject111.length() + " " + jSONObject111);
                            a(eVar8, z4, jSONObject3, jSONObject111, jSONObject112, strOptString3);
                            SharedPreferences.Editor editorEdit3 = eVar8.b().edit();
                            if (jSONObject10 instanceof JSONObject) {
                                string3 = jSONObject10.toString();
                            } else {
                                string3 = JSONObjectInstrumentation.toString(jSONObject10);
                            }
                            editorEdit3.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                            eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                            f = new F(context);
                            if (C0167q.a(gVar.l())) {
                                if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                    string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        string6 = "";
                                    }
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        jSONObject6 = new JSONObject();
                                        jSONObjectK = f.c.k();
                                        eVar3 = eVar8;
                                        if (jSONObjectK.has("fetch")) {
                                            jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                            if (jSONObject7.has("syncGroups")) {
                                                jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                            }
                                        }
                                        if (jSONObject6.has(string6)) {
                                        }
                                        if (zHas) {
                                        }
                                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                        } else {
                                            z7 = false;
                                        }
                                        if (!z5) {
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string119);
                                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string119);
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar2 = null;
                                                    } else {
                                                        aVar2 = null;
                                                        z9 = false;
                                                    }
                                                }
                                                z9 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                    z9 = true;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z9) {
                                                    sharedPreferences3 = hVar3;
                                                }
                                            } else if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                            } else {
                                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                            }
                                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                            f.a(string4, string5);
                                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                                jSONObject5 = new JSONObject(strH);
                                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                                }
                                            }
                                            if (z6) {
                                                gVar.b(3);
                                            }
                                        } else {
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string1110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string1110);
                                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1110);
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar2 = null;
                                                    } else {
                                                        aVar2 = null;
                                                        z9 = false;
                                                    }
                                                }
                                                z9 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                    z9 = true;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z9) {
                                                    sharedPreferences3 = hVar3;
                                                }
                                            } else if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                            } else {
                                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                            }
                                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                            f.a(string4, string5);
                                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                                jSONObject5 = new JSONObject(strH);
                                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                                }
                                            }
                                            if (z6) {
                                                gVar.b(3);
                                            }
                                        }
                                        a(gVar, gVar.j());
                                        a(I.a(context));
                                        return;
                                    }
                                    eVar3 = eVar8;
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string1111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string1112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1112);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1112);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1113);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1113);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1114);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1114);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    string6 = "";
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    jSONObject6 = new JSONObject();
                                    jSONObjectK = f.c.k();
                                    eVar3 = eVar8;
                                    if (jSONObjectK.has("fetch")) {
                                        jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                        if (jSONObject7.has("syncGroups")) {
                                            jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                        }
                                    }
                                    if (jSONObject6.has(string6)) {
                                    }
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string1115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1115);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1115);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string1116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1116);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1116);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1117);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1117);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1118 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1118);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1118);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1119);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1119);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string11110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11110);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11110);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        jSONObject2 = new JSONObject();
                        zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                        i = 0;
                        while (i < jSONObject12.length()) {
                            if (zOptBoolean) {
                                z10 = zOptBoolean;
                            } else {
                                z10 = zOptBoolean;
                                if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                                    jSONObject9 = jSONObject;
                                }
                                jSONObject = jSONObject9;
                                i++;
                                zOptBoolean = z10;
                            }
                            String string1120 = jSONObject12.names().get(i).toString();
                            JSONObject jSONObject113 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                            jSONObject9 = jSONObject;
                            jSONObject9.put(string1120, jSONObject113);
                            jSONObject = jSONObject9;
                            i++;
                            zOptBoolean = z10;
                        }
                        JSONObject jSONObject114 = jSONObject;
                        string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                        str3 = str8;
                        if (jSONObject2.has(str3)) {
                            str4 = "OTT_DEFAULT_USER";
                            z4 = false;
                        } else {
                            str4 = "OTT_DEFAULT_USER";
                            z4 = false;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                            jSONObject3 = jSONObject11;
                        } else {
                            eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                            jSONObject3 = jSONObject11;
                        }
                        JSONObject jSONObject115 = jSONObject2.getJSONObject("OverriddenVendors");
                        String strOptString4 = jSONObject2.optString("VendorConsentModel", "");
                        jSONObject4 = new JSONObject();
                        str5 = str7;
                        if (jSONObject2.has(str5)) {
                            jSONObject8 = jSONObject2.getJSONObject(str5);
                            if (jSONObject8.has("restrictions")) {
                                jSONObject4 = jSONObject8.getJSONObject("restrictions");
                            }
                        }
                        str6 = str4;
                        str2 = "IABHelper";
                        OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject114.length() + " " + jSONObject114);
                        a(jSONObject4, jSONObject114);
                        OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject114.length() + " " + jSONObject114);
                        a(eVar8, z4, jSONObject3, jSONObject114, jSONObject115, strOptString4);
                        SharedPreferences.Editor editorEdit4 = eVar8.b().edit();
                        if (jSONObject10 instanceof JSONObject) {
                            string3 = jSONObject10.toString();
                        } else {
                            string3 = JSONObjectInstrumentation.toString(jSONObject10);
                        }
                        editorEdit4.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                        eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                        f = new F(context);
                        if (C0167q.a(gVar.l())) {
                            if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    string6 = "";
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    jSONObject6 = new JSONObject();
                                    jSONObjectK = f.c.k();
                                    eVar3 = eVar8;
                                    if (jSONObjectK.has("fetch")) {
                                        jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                        if (jSONObject7.has("syncGroups")) {
                                            jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                        }
                                    }
                                    if (jSONObject6.has(string6)) {
                                    }
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string11111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string11112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11112);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11112);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string11113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11113);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11113);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string11114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11114);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11114);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string11115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11115);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11115);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string11116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11116);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11116);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                            string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                string6 = "";
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                jSONObject6 = new JSONObject();
                                jSONObjectK = f.c.k();
                                eVar3 = eVar8;
                                if (jSONObjectK.has("fetch")) {
                                    jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                    if (jSONObject7.has("syncGroups")) {
                                        jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                    }
                                }
                                if (jSONObject6.has(string6)) {
                                }
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string11117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11117);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11117);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string11118 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11118);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11118);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (zHas) {
                            }
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string11119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11119);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11119);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string111110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111110);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111110);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        eVar3 = eVar8;
                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z7 = false;
                        }
                        if (!z5) {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string111111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        } else {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string111112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111112);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111112);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        }
                        a(gVar, gVar.j());
                        a(I.a(context));
                        return;
                    }
                    str7 = "publisher";
                    str8 = "LegIntSettings";
                    if (z3) {
                        if (z3) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string20 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            hVar2 = hVar;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string20);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string20);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z2) {
                                sharedPreferences2 = hVar2;
                            } else {
                                sharedPreferences2 = sharedPreferences4;
                            }
                        } else if (z2) {
                            sharedPreferences2 = hVar2;
                        } else {
                            sharedPreferences2 = sharedPreferences4;
                        }
                        string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                            jSONObject2 = new JSONObject(string);
                            zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                            i = 0;
                            while (i < jSONObject12.length()) {
                                if (zOptBoolean) {
                                    z10 = zOptBoolean;
                                } else {
                                    z10 = zOptBoolean;
                                    if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                                        jSONObject9 = jSONObject;
                                    }
                                    jSONObject = jSONObject9;
                                    i++;
                                    zOptBoolean = z10;
                                }
                                String string1121 = jSONObject12.names().get(i).toString();
                                JSONObject jSONObject116 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                                jSONObject9 = jSONObject;
                                jSONObject9.put(string1121, jSONObject116);
                                jSONObject = jSONObject9;
                                i++;
                                zOptBoolean = z10;
                            }
                            JSONObject jSONObject117 = jSONObject;
                            string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                            str3 = str8;
                            if (jSONObject2.has(str3)) {
                                str4 = "OTT_DEFAULT_USER";
                                z4 = false;
                            } else {
                                str4 = "OTT_DEFAULT_USER";
                                z4 = false;
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                                jSONObject3 = jSONObject11;
                            } else {
                                eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                                jSONObject3 = jSONObject11;
                            }
                            JSONObject jSONObject118 = jSONObject2.getJSONObject("OverriddenVendors");
                            String strOptString5 = jSONObject2.optString("VendorConsentModel", "");
                            jSONObject4 = new JSONObject();
                            str5 = str7;
                            if (jSONObject2.has(str5)) {
                                jSONObject8 = jSONObject2.getJSONObject(str5);
                                if (jSONObject8.has("restrictions")) {
                                    jSONObject4 = jSONObject8.getJSONObject("restrictions");
                                }
                            }
                            str6 = str4;
                            str2 = "IABHelper";
                            OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject117.length() + " " + jSONObject117);
                            a(jSONObject4, jSONObject117);
                            OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject117.length() + " " + jSONObject117);
                            a(eVar8, z4, jSONObject3, jSONObject117, jSONObject118, strOptString5);
                            SharedPreferences.Editor editorEdit5 = eVar8.b().edit();
                            if (jSONObject10 instanceof JSONObject) {
                                string3 = jSONObject10.toString();
                            } else {
                                string3 = JSONObjectInstrumentation.toString(jSONObject10);
                            }
                            editorEdit5.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                            eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                            f = new F(context);
                            if (C0167q.a(gVar.l())) {
                                if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                    string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        string6 = "";
                                    }
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                        jSONObject6 = new JSONObject();
                                        jSONObjectK = f.c.k();
                                        eVar3 = eVar8;
                                        if (jSONObjectK.has("fetch")) {
                                            jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                            if (jSONObject7.has("syncGroups")) {
                                                jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                            }
                                        }
                                        if (jSONObject6.has(string6)) {
                                        }
                                        if (zHas) {
                                        }
                                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                        } else {
                                            z7 = false;
                                        }
                                        if (!z5) {
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string111113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111113);
                                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111113);
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar2 = null;
                                                    } else {
                                                        aVar2 = null;
                                                        z9 = false;
                                                    }
                                                }
                                                z9 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                    z9 = true;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z9) {
                                                    sharedPreferences3 = hVar3;
                                                }
                                            } else if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                            } else {
                                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                            }
                                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                            f.a(string4, string5);
                                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                                jSONObject5 = new JSONObject(strH);
                                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                                }
                                            }
                                            if (z6) {
                                                gVar.b(3);
                                            }
                                        } else {
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string111114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111114);
                                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111114);
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar2 = null;
                                                    } else {
                                                        aVar2 = null;
                                                        z9 = false;
                                                    }
                                                }
                                                z9 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                    z9 = true;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (z9) {
                                                    sharedPreferences3 = hVar3;
                                                }
                                            } else if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                            } else {
                                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                            }
                                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                            f.a(string4, string5);
                                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                                jSONObject5 = new JSONObject(strH);
                                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                                }
                                            }
                                            if (z6) {
                                                gVar.b(3);
                                            }
                                        }
                                        a(gVar, gVar.j());
                                        a(I.a(context));
                                        return;
                                    }
                                    eVar3 = eVar8;
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string111115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string111115);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111115);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string111116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string111116);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111116);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string111117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string111117);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111117);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string111118 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string111118);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111118);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    string6 = "";
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    jSONObject6 = new JSONObject();
                                    jSONObjectK = f.c.k();
                                    eVar3 = eVar8;
                                    if (jSONObjectK.has("fetch")) {
                                        jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                        if (jSONObject7.has("syncGroups")) {
                                            jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                        }
                                    }
                                    if (jSONObject6.has(string6)) {
                                    }
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string111119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string111119);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111119);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string1111110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111110);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111110);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1111111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1111112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111112);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111112);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1111113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111113);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111113);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1111114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111114);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111114);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        jSONObject2 = new JSONObject();
                        zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                        i = 0;
                        while (i < jSONObject12.length()) {
                            if (zOptBoolean) {
                                z10 = zOptBoolean;
                            } else {
                                z10 = zOptBoolean;
                                if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                                    jSONObject9 = jSONObject;
                                }
                                jSONObject = jSONObject9;
                                i++;
                                zOptBoolean = z10;
                            }
                            String string1122 = jSONObject12.names().get(i).toString();
                            JSONObject jSONObject119 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                            jSONObject9 = jSONObject;
                            jSONObject9.put(string1122, jSONObject119);
                            jSONObject = jSONObject9;
                            i++;
                            zOptBoolean = z10;
                        }
                        JSONObject jSONObject1110 = jSONObject;
                        string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                        str3 = str8;
                        if (jSONObject2.has(str3)) {
                            str4 = "OTT_DEFAULT_USER";
                            z4 = false;
                        } else {
                            str4 = "OTT_DEFAULT_USER";
                            z4 = false;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                            jSONObject3 = jSONObject11;
                        } else {
                            eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                            jSONObject3 = jSONObject11;
                        }
                        JSONObject jSONObject1111 = jSONObject2.getJSONObject("OverriddenVendors");
                        String strOptString6 = jSONObject2.optString("VendorConsentModel", "");
                        jSONObject4 = new JSONObject();
                        str5 = str7;
                        if (jSONObject2.has(str5)) {
                            jSONObject8 = jSONObject2.getJSONObject(str5);
                            if (jSONObject8.has("restrictions")) {
                                jSONObject4 = jSONObject8.getJSONObject("restrictions");
                            }
                        }
                        str6 = str4;
                        str2 = "IABHelper";
                        OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject1110.length() + " " + jSONObject1110);
                        a(jSONObject4, jSONObject1110);
                        OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject1110.length() + " " + jSONObject1110);
                        a(eVar8, z4, jSONObject3, jSONObject1110, jSONObject1111, strOptString6);
                        SharedPreferences.Editor editorEdit6 = eVar8.b().edit();
                        if (jSONObject10 instanceof JSONObject) {
                            string3 = jSONObject10.toString();
                        } else {
                            string3 = JSONObjectInstrumentation.toString(jSONObject10);
                        }
                        editorEdit6.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                        eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                        f = new F(context);
                        if (C0167q.a(gVar.l())) {
                            if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    string6 = "";
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    jSONObject6 = new JSONObject();
                                    jSONObjectK = f.c.k();
                                    eVar3 = eVar8;
                                    if (jSONObjectK.has("fetch")) {
                                        jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                        if (jSONObject7.has("syncGroups")) {
                                            jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                        }
                                    }
                                    if (jSONObject6.has(string6)) {
                                    }
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string1111115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111115);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111115);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string1111116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111116);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111116);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1111117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111117);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111117);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1111118 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111118);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111118);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1111119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111119);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111119);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string11111110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111110);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111110);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                            string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                string6 = "";
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                jSONObject6 = new JSONObject();
                                jSONObjectK = f.c.k();
                                eVar3 = eVar8;
                                if (jSONObjectK.has("fetch")) {
                                    jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                    if (jSONObject7.has("syncGroups")) {
                                        jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                    }
                                }
                                if (jSONObject6.has(string6)) {
                                }
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string11111111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111111);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111111);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string11111112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111112);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111112);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (zHas) {
                            }
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string11111113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111113);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111113);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string11111114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111114);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111114);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        eVar3 = eVar8;
                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z7 = false;
                        }
                        if (!z5) {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string11111115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111115);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111115);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        } else {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string11111116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111116);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111116);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        }
                        a(gVar, gVar.j());
                        a(I.a(context));
                        return;
                    }
                    aVar = aVar;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        jSONObject2 = new JSONObject(string);
                        zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                        i = 0;
                        while (i < jSONObject12.length()) {
                            if (zOptBoolean) {
                                z10 = zOptBoolean;
                            } else {
                                z10 = zOptBoolean;
                                if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                                    jSONObject9 = jSONObject;
                                }
                                jSONObject = jSONObject9;
                                i++;
                                zOptBoolean = z10;
                            }
                            String string1123 = jSONObject12.names().get(i).toString();
                            JSONObject jSONObject1112 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                            jSONObject9 = jSONObject;
                            jSONObject9.put(string1123, jSONObject1112);
                            jSONObject = jSONObject9;
                            i++;
                            zOptBoolean = z10;
                        }
                        JSONObject jSONObject1113 = jSONObject;
                        string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                        str3 = str8;
                        if (jSONObject2.has(str3)) {
                            str4 = "OTT_DEFAULT_USER";
                            z4 = false;
                        } else {
                            str4 = "OTT_DEFAULT_USER";
                            z4 = false;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                            jSONObject3 = jSONObject11;
                        } else {
                            eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                            jSONObject3 = jSONObject11;
                        }
                        JSONObject jSONObject1114 = jSONObject2.getJSONObject("OverriddenVendors");
                        String strOptString7 = jSONObject2.optString("VendorConsentModel", "");
                        jSONObject4 = new JSONObject();
                        str5 = str7;
                        if (jSONObject2.has(str5)) {
                            jSONObject8 = jSONObject2.getJSONObject(str5);
                            if (jSONObject8.has("restrictions")) {
                                jSONObject4 = jSONObject8.getJSONObject("restrictions");
                            }
                        }
                        str6 = str4;
                        str2 = "IABHelper";
                        OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject1113.length() + " " + jSONObject1113);
                        a(jSONObject4, jSONObject1113);
                        OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject1113.length() + " " + jSONObject1113);
                        a(eVar8, z4, jSONObject3, jSONObject1113, jSONObject1114, strOptString7);
                        SharedPreferences.Editor editorEdit7 = eVar8.b().edit();
                        if (jSONObject10 instanceof JSONObject) {
                            string3 = jSONObject10.toString();
                        } else {
                            string3 = JSONObjectInstrumentation.toString(jSONObject10);
                        }
                        editorEdit7.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                        eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                        f = new F(context);
                        if (C0167q.a(gVar.l())) {
                            if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                                string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    string6 = "";
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    jSONObject6 = new JSONObject();
                                    jSONObjectK = f.c.k();
                                    eVar3 = eVar8;
                                    if (jSONObjectK.has("fetch")) {
                                        jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                        if (jSONObject7.has("syncGroups")) {
                                            jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                        }
                                    }
                                    if (jSONObject6.has(string6)) {
                                    }
                                    if (zHas) {
                                    }
                                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5) {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string11111117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111117);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111117);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    } else {
                                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z8) {
                                            if (z8) {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string11111118 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111118);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111118);
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = null;
                                                    z9 = false;
                                                }
                                            }
                                            z9 = true;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                                z9 = true;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar3;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                        } else {
                                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                        }
                                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                        f.a(string4, string5);
                                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                            jSONObject5 = new JSONObject(strH);
                                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                            }
                                        }
                                        if (z6) {
                                            gVar.b(3);
                                        }
                                    }
                                    a(gVar, gVar.j());
                                    a(I.a(context));
                                    return;
                                }
                                eVar3 = eVar8;
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string11111119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111119);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111119);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string111111110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111110);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111110);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string111111111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111111);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111111);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string111111112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111112);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111112);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                            string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                string6 = "";
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                jSONObject6 = new JSONObject();
                                jSONObjectK = f.c.k();
                                eVar3 = eVar8;
                                if (jSONObjectK.has("fetch")) {
                                    jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                    if (jSONObject7.has("syncGroups")) {
                                        jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                    }
                                }
                                if (jSONObject6.has(string6)) {
                                }
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string111111113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111113);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111113);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string111111114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111114);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111114);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (zHas) {
                            }
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string111111115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111115);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111115);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string111111116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111116);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111116);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        eVar3 = eVar8;
                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z7 = false;
                        }
                        if (!z5) {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string111111117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111117);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111117);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        } else {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string111111118 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111118);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111118);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        }
                        a(gVar, gVar.j());
                        a(I.a(context));
                        return;
                    }
                    OTLogger.a(str2, 4, "IAB TCF Active Vendor list : " + jSONObject1113.length() + " " + jSONObject1113);
                    a(jSONObject4, jSONObject1113);
                    OTLogger.a(str2, 4, "IAB TCF Active Vendor list,  applied publisher restriction : " + jSONObject1113.length() + " " + jSONObject1113);
                    a(eVar8, z4, jSONObject3, jSONObject1113, jSONObject1114, strOptString7);
                    SharedPreferences.Editor editorEdit8 = eVar8.b().edit();
                    if (jSONObject10 instanceof JSONObject) {
                        string3 = jSONObject10.toString();
                    } else {
                        string3 = JSONObjectInstrumentation.toString(jSONObject10);
                    }
                    editorEdit8.putString("OT_IAB_GLOBAL_VENDORLIST", string3).apply();
                    eVar8.b().edit().putInt("OT_IAB_TCFPOLICY_VERSION", iOptInt).apply();
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar8);
                    f = new F(context);
                    if (C0167q.a(gVar.l())) {
                        if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                            string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                string6 = "";
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                jSONObject6 = new JSONObject();
                                jSONObjectK = f.c.k();
                                eVar3 = eVar8;
                                if (jSONObjectK.has("fetch")) {
                                    jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                    if (jSONObject7.has("syncGroups")) {
                                        jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                    }
                                }
                                if (jSONObject6.has(string6)) {
                                }
                                if (zHas) {
                                }
                                if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                    z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                                } else {
                                    z7 = false;
                                }
                                if (!z5) {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string111111119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string111111119);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string111111119);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                } else {
                                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                    sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                    z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                    if (z8) {
                                        if (z8) {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string1111111110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111110);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111110);
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar2 = null;
                                            } else {
                                                aVar2 = null;
                                                z9 = false;
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z9 = true;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar3;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                    if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                        string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                    } else {
                                        string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                        string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                    }
                                    OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                    f.a(string4, string5);
                                    strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                        jSONObject5 = new JSONObject(strH);
                                        if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                            new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                        }
                                    }
                                    if (z6) {
                                        gVar.b(3);
                                    }
                                }
                                a(gVar, gVar.j());
                                a(I.a(context));
                                return;
                            }
                            eVar3 = eVar8;
                            if (zHas) {
                            }
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1111111111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111111);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111111);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1111111112 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111112);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111112);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        eVar3 = eVar8;
                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z7 = false;
                        }
                        if (!z5) {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string1111111113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111113);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111113);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        } else {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string1111111114 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111114);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111114);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        }
                        a(gVar, gVar.j());
                        a(I.a(context));
                        return;
                    }
                    if ((C0167q.a(gVar.l()) && f.c.a.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) ? f.c.o() : false) {
                        string6 = f.c.a.b().getString("OT_SYNC_GROUP_ID", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                            string6 = "";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                            jSONObject6 = new JSONObject();
                            jSONObjectK = f.c.k();
                            eVar3 = eVar8;
                            if (jSONObjectK.has("fetch")) {
                                jSONObject7 = jSONObjectK.getJSONObject("fetch");
                                if (jSONObject7.has("syncGroups")) {
                                    jSONObject6 = jSONObject7.getJSONObject("syncGroups");
                                }
                            }
                            if (jSONObject6.has(string6)) {
                            }
                            if (zHas) {
                            }
                            if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                                z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                            } else {
                                z7 = false;
                            }
                            if (!z5) {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1111111115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111115);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111115);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            } else {
                                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                                sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                                z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z8) {
                                    if (z8) {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        String string1111111116 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111116);
                                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111116);
                                    } else {
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                        } else {
                                            aVar2 = null;
                                            z9 = false;
                                        }
                                    }
                                    z9 = true;
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                        z9 = true;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z9) {
                                        sharedPreferences3 = hVar3;
                                    }
                                } else if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                                if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                    string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                                } else {
                                    string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                    string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                                }
                                OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                                f.a(string4, string5);
                                strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                    jSONObject5 = new JSONObject(strH);
                                    if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                        new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                    }
                                }
                                if (z6) {
                                    gVar.b(3);
                                }
                            }
                            a(gVar, gVar.j());
                            a(I.a(context));
                            return;
                        }
                        eVar3 = eVar8;
                        if (zHas) {
                        }
                        if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                            z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                        } else {
                            z7 = false;
                        }
                        if (!z5) {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string1111111117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111117);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111117);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        } else {
                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                            z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z8) {
                                if (z8) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string1111111118 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111118);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111118);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        aVar2 = null;
                                        z9 = false;
                                    }
                                }
                                z9 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z9 = true;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z9) {
                                    sharedPreferences3 = hVar3;
                                }
                            } else if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                            if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                                string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                            } else {
                                string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                                string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                            }
                            OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                            f.a(string4, string5);
                            strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                                jSONObject5 = new JSONObject(strH);
                                if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                    new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                                }
                            }
                            if (z6) {
                                gVar.b(3);
                            }
                        }
                        a(gVar, gVar.j());
                        a(I.a(context));
                        return;
                    }
                    eVar3 = eVar8;
                    if (eVar3.b().getInt("OT_MIGRATION_STATUS", 5) == 6) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (eVar3.b().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
                        z7 = eVar3.b().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
                    } else {
                        z7 = false;
                    }
                    if (!z5) {
                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z8) {
                            if (z8) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string1111111119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1111111119);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string1111111119);
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            z9 = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z9 = true;
                            } else {
                                aVar2 = null;
                                z9 = false;
                            }
                        }
                        new com.onetrust.otpublishers.headless.gpp.c(context);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                        } else if (z9) {
                            sharedPreferences3 = hVar3;
                        }
                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                        } else {
                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                        }
                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                        f.a(string4, string5);
                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                            jSONObject5 = new JSONObject(strH);
                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                            }
                        }
                        if (z6) {
                            gVar.b(3);
                        }
                    } else {
                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str6), 0);
                        z8 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z8) {
                            if (z8) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string11111111110 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11111111110);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string11111111110);
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                } else {
                                    aVar2 = null;
                                    z9 = false;
                                }
                            }
                            z9 = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str6, 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z9 = true;
                            } else {
                                aVar2 = null;
                                z9 = false;
                            }
                        }
                        new com.onetrust.otpublishers.headless.gpp.c(context);
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z9) {
                                sharedPreferences3 = hVar3;
                            }
                        } else if (z9) {
                            sharedPreferences3 = hVar3;
                        }
                        if (sharedPreferences3.getBoolean("OT_GPP_IS_ENABLED", false)) {
                            string4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORCONSENTS, "");
                            string5 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, "");
                        } else {
                            string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
                            string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
                        }
                        OTLogger.a(str2, 3, "Updating vendor array with status, vendorConsent = " + string4 + " , vendorLegitimateConsent = " + string5);
                        f.a(string4, string5);
                        strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).h();
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                            jSONObject5 = new JSONObject(strH);
                            if (new com.onetrust.otpublishers.headless.Internal.Models.d(context).a(jSONObject5)) {
                                new C0163m(context).a(jSONObject5.getJSONArray("Groups"), false, new JSONObject());
                            }
                        }
                        if (z6) {
                            gVar.b(3);
                        }
                    }
                    a(gVar, gVar.j());
                    a(I.a(context));
                    return;
                } catch (Exception e3) {
                    e = e3;
                    C0160j.a(e, new StringBuilder("error while parsing Global vendor list : "), 6, str2);
                    return;
                }
                jSONObject = jSONObject13;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    sharedPreferences4 = sharedPreferences4;
                    aVar = null;
                    hVar = null;
                    z = false;
                }
                z2 = z;
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                hVar2 = hVar;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z2) {
                        sharedPreferences2 = hVar2;
                    } else {
                        sharedPreferences2 = sharedPreferences4;
                    }
                } else if (z2) {
                    sharedPreferences2 = hVar2;
                } else {
                    sharedPreferences2 = sharedPreferences4;
                }
                string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                jSONObject2 = new JSONObject();
                zOptBoolean = jSONObject2.optBoolean("NewVendorsInactiveEnabled", true);
                i = 0;
                while (i < jSONObject12.length()) {
                    if (zOptBoolean) {
                        z10 = zOptBoolean;
                    } else {
                        z10 = zOptBoolean;
                        if (Integer.parseInt(jSONObject12.getJSONObject(jSONObject12.names().get(i).toString()).optString(str10, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID)) <= i2) {
                            jSONObject9 = jSONObject;
                        }
                        jSONObject = jSONObject9;
                        i++;
                        zOptBoolean = z10;
                    }
                    String string1124 = jSONObject12.names().get(i).toString();
                    JSONObject jSONObject1115 = jSONObject12.getJSONObject(jSONObject12.names().get(i).toString());
                    jSONObject9 = jSONObject;
                    jSONObject9.put(string1124, jSONObject1115);
                    jSONObject = jSONObject9;
                    i++;
                    zOptBoolean = z10;
                }
                JSONObject jSONObject1116 = jSONObject;
                string2 = eVar8.b().getString("OT_IAB_ACTIVE_VENDORLIST", "");
                str3 = str8;
                if (jSONObject2.has(str3)) {
                    str4 = "OTT_DEFAULT_USER";
                    z4 = false;
                } else {
                    str4 = "OTT_DEFAULT_USER";
                    z4 = false;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                    jSONObject3 = jSONObject11;
                } else {
                    eVar8.b().edit().putString("OT_IAB_DEFAULT_AVL", "").apply();
                    jSONObject3 = jSONObject11;
                }
                JSONObject jSONObject1117 = jSONObject2.getJSONObject("OverriddenVendors");
                String strOptString8 = jSONObject2.optString("VendorConsentModel", "");
                jSONObject4 = new JSONObject();
                str5 = str7;
                if (jSONObject2.has(str5)) {
                    jSONObject8 = jSONObject2.getJSONObject(str5);
                    if (jSONObject8.has("restrictions")) {
                        jSONObject4 = jSONObject8.getJSONObject("restrictions");
                    }
                }
                str6 = str4;
                str2 = "IABHelper";
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
            str2 = "IABHelper";
        }
    }

    public final void a(boolean z) {
        C0155e.a("create default tc string : ", z, 3, "OneTrust");
        if (z) {
            Context context = this.a;
            new E(context).a(context, true);
            new com.onetrust.otpublishers.headless.gpp.d(this.a).a();
        }
    }

    public static int d(String str) {
        OTLogger.a("IABHelper", 3, "active vendorList = " + str);
        int i = 0;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return 0;
        }
        JSONArray jSONArrayNames = new JSONObject(str).names();
        if (jSONArrayNames != null) {
            int i2 = 0;
            while (i < jSONArrayNames.length()) {
                int i3 = Integer.parseInt(jSONArrayNames.getString(i));
                if (i3 > i2) {
                    i2 = i3;
                }
                i++;
            }
            i = i2;
        }
        OTLogger.a("IABHelper", 4, "maximumVendorId = " + i);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x008b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0137  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0147 A[Catch: JSONException -> 0x014d, TRY_LEAVE, TryCatch #0 {JSONException -> 0x014d, blocks: (B:50:0x013d, B:52:0x0147), top: B:103:0x013d }] */
    /* JADX WARN: Code duplicated, block: B:59:0x015e A[PHI: r4
  0x015e: PHI (r4v12 java.lang.Object) = (r4v11 java.lang.Object), (r4v22 java.lang.Object) binds: [B:58:0x0151, B:51:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x0168 A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x017e A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0187 A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01af A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5 A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01eb A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ef A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f6 A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0210 A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0229  */
    /* JADX WARN: Code duplicated, block: B:93:0x0232 A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0237 A[Catch: JSONException -> 0x0250, TryCatch #2 {JSONException -> 0x0250, blocks: (B:62:0x0162, B:64:0x0168, B:66:0x017e, B:68:0x0187, B:71:0x01af, B:73:0x01ba, B:75:0x01ce, B:85:0x021f, B:91:0x022a, B:93:0x0232, B:95:0x023e, B:94:0x0237, B:72:0x01b5, B:76:0x01eb, B:78:0x01ef, B:80:0x01fc, B:82:0x0210, B:79:0x01f6), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0246  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Object obj;
        JSONObject jSONObject;
        int i;
        String string;
        JSONObject jSONObject2;
        int i2;
        Context context;
        SharedPreferences sharedPreferences;
        boolean z3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        SharedPreferences sharedPreferences2;
        String string3;
        JSONObject jSONObject3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        E e = this;
        String[] strArrSplit = new String[0];
        String string4 = PreferenceManager.getDefaultSharedPreferences(e.a).getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
        if (string4 != null && !com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
            strArrSplit = string4.substring(string4.lastIndexOf("~") + 1).split("\\.");
        }
        if (strArrSplit.length > 0) {
            Context context2 = e.a;
            SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z6) {
                if (z6) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string5);
                    hVar = null;
                    z = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                    } else {
                        hVar = null;
                        z = false;
                    }
                    aVar = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    hVar = null;
                    z = false;
                }
                aVar = null;
            }
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3 = hVar;
            SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
            try {
                try {
                    if (z7) {
                        if (z7) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            z2 = z;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string6);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                            sharedPreferences2 = aVar;
                        } else if (z2) {
                            sharedPreferences2 = hVar3;
                        } else {
                            sharedPreferences2 = sharedPreferences3;
                        }
                        obj = null;
                        string3 = sharedPreferences2.getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            jSONObject = obj;
                        } else {
                            jSONObject3 = new JSONObject(string3);
                        }
                        if (jSONObject != 0) {
                            jSONObject = jSONObject3;
                            return;
                        }
                        jSONObject = jSONObject3;
                        i = 0;
                        while (i < jSONObject.length()) {
                            try {
                                string = jSONObject.names().get(i).toString();
                                jSONObject2 = jSONObject.getJSONObject(string);
                                if (jSONObject2.length() > 0) {
                                    i2 = i;
                                    if (jSONObject2.getInt(OTVendorUtils.CONSENT_TYPE) != -1) {
                                        jSONObject2.put(OTVendorUtils.CONSENT_TYPE, Arrays.asList(strArrSplit).contains(string) ? 1 : 0);
                                        jSONObject.put(string, jSONObject2);
                                        context = e.a;
                                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (!z3) {
                                            if (z3) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                                                z5 = true;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    z4 = false;
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    z4 = false;
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    z5 = true;
                                                    aVar2 = null;
                                                } else {
                                                    z5 = z4;
                                                    aVar2 = null;
                                                }
                                            }
                                            hVar2 = null;
                                        } else {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                z4 = false;
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                z4 = false;
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                z5 = true;
                                                aVar2 = null;
                                            } else {
                                                z5 = z4;
                                                aVar2 = null;
                                                hVar2 = null;
                                            }
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a && z5) {
                                            sharedPreferences = aVar2;
                                        } else if (z5) {
                                            sharedPreferences = hVar2;
                                        }
                                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                        if (jSONObject instanceof JSONObject) {
                                            string2 = JSONObjectInstrumentation.toString(jSONObject);
                                        } else {
                                            string2 = jSONObject.toString();
                                        }
                                        editorEdit.putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", string2).apply();
                                    }
                                    i = i2 + 1;
                                    e = this;
                                } else {
                                    i2 = i;
                                }
                                i = i2 + 1;
                                e = this;
                            } catch (JSONException e2) {
                                C0159i.a(e2, new StringBuilder("Saved active google vendor list not found."), 3, "IABHelper");
                                return;
                            }
                        }
                    }
                    sharedPreferences3 = sharedPreferences3;
                    string3 = sharedPreferences2.getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                        jSONObject3 = new JSONObject(string3);
                    } else {
                        jSONObject = obj;
                    }
                } catch (JSONException e3) {
                    e = e3;
                    C0159i.a(e, new StringBuilder("error while getting culture data json on getActiveGoogleVendors, err: "), 6, "OneTrust");
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z2) {
                        sharedPreferences2 = hVar3;
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                } else if (z2) {
                    sharedPreferences2 = hVar3;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                obj = null;
            } catch (JSONException e4) {
                e = e4;
                obj = null;
            }
            z2 = z;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (jSONObject != 0) {
                jSONObject = jSONObject3;
                return;
            }
            jSONObject = jSONObject3;
            i = 0;
            while (i < jSONObject.length()) {
                string = jSONObject.names().get(i).toString();
                jSONObject2 = jSONObject.getJSONObject(string);
                if (jSONObject2.length() > 0) {
                    i2 = i;
                    if (jSONObject2.getInt(OTVendorUtils.CONSENT_TYPE) != -1) {
                        jSONObject2.put(OTVendorUtils.CONSENT_TYPE, Arrays.asList(strArrSplit).contains(string) ? 1 : 0);
                        jSONObject.put(string, jSONObject2);
                        context = e.a;
                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z3) {
                            if (z3) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string8);
                                z5 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    z4 = false;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z4 = false;
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z5 = true;
                                    aVar2 = null;
                                } else {
                                    z5 = z4;
                                    aVar2 = null;
                                }
                            }
                            hVar2 = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                z4 = false;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z4 = false;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z5 = true;
                                aVar2 = null;
                            } else {
                                z5 = z4;
                                aVar2 = null;
                                hVar2 = null;
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z5) {
                                sharedPreferences = hVar2;
                            }
                        } else if (z5) {
                            sharedPreferences = hVar2;
                        }
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        if (jSONObject instanceof JSONObject) {
                            string2 = jSONObject.toString();
                        } else {
                            string2 = JSONObjectInstrumentation.toString(jSONObject);
                        }
                        editorEdit2.putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", string2).apply();
                    }
                    i = i2 + 1;
                    e = this;
                } else {
                    i2 = i;
                }
                i = i2 + 1;
                e = this;
            }
        }
    }

    public final void a(com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, JSONArray jSONArray) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(this.a);
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                jSONObject.put(jSONObject2.getString("CustomGroupId"), a(oTPublishersHeadlessSDK, jSONObject2, jSONObject));
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on parsing vendor count for categories : "), 6, "IAB2V2Flow");
            }
        }
        JSONObject vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            try {
                jSONObject.put("activeIabVendorsCount", String.valueOf(vendorListUI.length()));
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("Error on setting active vendors count : "), 6, "IAB2V2Flow");
            }
        }
        gVar.getClass();
        OTLogger.a("IAB2V2Flow", 3, "Setting vendorCountForCategoryString = " + jSONObject);
        C0157g.a(jSONObject, gVar.a.b().edit(), "OT_VENDOR_COUNT_FOR_CATEGORIES");
    }

    public static String a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String strOptString = jSONObject.optString("CustomGroupId");
        try {
            if (!jSONObject.optString("Type").equalsIgnoreCase("IAB2_STACK") && !jSONObject.optString("Type").equalsIgnoreCase("IAB2V2_STACK") && jSONObject.getBoolean("IsIabPurpose")) {
                map.put(strOptString, jSONObject.optString("Type", ""));
            }
            a(map, jSONObject, map2);
            if (!map2.isEmpty()) {
                for (Map.Entry entry : map2.entrySet()) {
                    HashMap map3 = new HashMap();
                    map3.put((String) entry.getKey(), (String) entry.getValue());
                    String str = (String) entry.getKey();
                    JSONObject vendorsByPurpose = !map3.isEmpty() ? oTPublishersHeadlessSDK.getOtVendorUtils().getVendorsByPurpose(map3, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB)) : null;
                    jSONObject2.put(str, vendorsByPurpose != null ? String.valueOf(vendorsByPurpose.length()) : "");
                }
            }
            JSONObject vendorsByPurpose2 = map.isEmpty() ? null : oTPublishersHeadlessSDK.getOtVendorUtils().getVendorsByPurpose(map, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB));
            return vendorsByPurpose2 != null ? String.valueOf(vendorsByPurpose2.length()) : "";
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error in parsing vendor list link on setCategoriesForVendorList, returning empty string."), 6, "IABHelper");
            return "";
        }
    }

    public static void a(HashMap map, JSONObject jSONObject, HashMap map2) throws JSONException {
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.getBoolean("IsIabPurpose")) {
                    map.put(jSONObject2.getString("CustomGroupId"), jSONObject2.getString("Type"));
                    map2.put(jSONObject2.getString("CustomGroupId"), jSONObject2.getString("Type"));
                }
            }
        }
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, boolean z, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str) throws JSONException {
        String str2;
        String str3;
        JSONArray jSONArray;
        String str4;
        String str5;
        int i;
        boolean z2;
        boolean z3;
        String str6 = "";
        String str7 = "OT_IAB_DEFAULT_AVL";
        if (jSONObject3.length() > 0) {
            OTLogger.a("IABHelper", 3, "domain id contains overridden vendors");
            JSONArray jSONArrayNames = jSONObject3.names();
            if (jSONArrayNames != null) {
                int i2 = 0;
                while (i2 < jSONArrayNames.length()) {
                    String string = jSONArrayNames.getString(i2);
                    if (jSONObject2.has(string)) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(string);
                        if (!jSONObject4.getBoolean("active")) {
                            jSONObject2.remove(string);
                            jSONArray = jSONArrayNames;
                            str4 = str6;
                            str5 = str7;
                            i = i2;
                        } else {
                            JSONObject jSONObject5 = jSONObject2.getJSONObject(string);
                            jSONArray = jSONArrayNames;
                            if (jSONObject4.has("disabledCP") && jSONObject5.has("purposes")) {
                                JSONArray jSONArray2 = jSONObject4.getJSONArray("disabledCP");
                                i = i2;
                                JSONArray jSONArray3 = jSONObject5.getJSONArray("purposes");
                                str4 = str6;
                                str5 = str7;
                                int i3 = 0;
                                z2 = false;
                                while (i3 < jSONArray2.length()) {
                                    int i4 = jSONArray2.getInt(i3);
                                    List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
                                    int i5 = i3;
                                    JSONArray jSONArray4 = jSONArray2;
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= jSONArray3.length()) {
                                            i6 = -1;
                                            break;
                                        } else if (i4 == jSONArray3.getInt(i6)) {
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    }
                                    if (i6 > -1) {
                                        jSONArray3.remove(i6);
                                        z2 = true;
                                    }
                                    i3 = i5 + 1;
                                    jSONArray2 = jSONArray4;
                                }
                                if (z2) {
                                    jSONObject5.put("purposes", jSONArray3);
                                }
                            } else {
                                str4 = str6;
                                str5 = str7;
                                i = i2;
                                z2 = false;
                            }
                            if (jSONObject4.has("disabledLIP") && jSONObject5.has("legIntPurposes")) {
                                JSONArray jSONArray5 = jSONObject4.getJSONArray("disabledLIP");
                                JSONArray jSONArray6 = jSONObject5.getJSONArray("legIntPurposes");
                                int i7 = 0;
                                z3 = false;
                                while (i7 < jSONArray5.length()) {
                                    int i8 = jSONArray5.getInt(i7);
                                    List<Class<?>> list2 = com.onetrust.otpublishers.headless.Internal.d.a;
                                    JSONArray jSONArray7 = jSONArray5;
                                    int i9 = i7;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= jSONArray6.length()) {
                                            i10 = -1;
                                            break;
                                        } else if (i8 == jSONArray6.getInt(i10)) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    }
                                    if (i10 > -1) {
                                        jSONArray6.remove(i10);
                                        z3 = true;
                                    }
                                    i7 = i9 + 1;
                                    jSONArray5 = jSONArray7;
                                }
                                if (z3) {
                                    jSONObject5.put("legIntPurposes", jSONArray6);
                                }
                            } else {
                                z3 = false;
                            }
                            if (z2 || z3) {
                                jSONObject2.put(string, jSONObject5);
                            }
                        }
                    } else {
                        jSONArray = jSONArrayNames;
                        str4 = str6;
                        str5 = str7;
                        i = i2;
                    }
                    i2 = i + 1;
                    jSONArrayNames = jSONArray;
                    str6 = str4;
                    str7 = str5;
                }
                str2 = str6;
                str3 = str7;
                a(jSONObject2, jSONObject, jSONObject3, str, z);
            } else {
                str2 = "";
                str3 = "OT_IAB_DEFAULT_AVL";
            }
            OTLogger.a("IABHelper", 4, "IAB TCF Active Vendor list, applied overridden  vendors rules : " + jSONObject2.length() + " " + jSONObject2);
            OTLogger.a("IABHelper", 4, "IAB TCF Active Vendor list,  applied toggle state");
            eVar.b().edit().putString("OT_IAB_ACTIVE_VENDORLIST", !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
            String str8 = str3;
            if (com.onetrust.otpublishers.headless.Internal.d.d(eVar.b().getString(str8, str2))) {
                C0157g.a(jSONObject2, eVar.b().edit(), str8);
                return;
            }
            return;
        }
        OTLogger.a("IABHelper", 3, "domain id using global vendor list");
        a(jSONObject2, jSONObject, jSONObject3, str, z);
        boolean z4 = jSONObject2 instanceof JSONObject;
        OTLogger.a("IABHelper", 4, "IAB TCF Active Vendor list : " + jSONObject2.length() + " " + (!z4 ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)));
        eVar.b().edit().putString("OT_IAB_ACTIVE_VENDORLIST", !z4 ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)).apply();
        if (com.onetrust.otpublishers.headless.Internal.d.d(eVar.b().getString("OT_IAB_DEFAULT_AVL", ""))) {
            C0157g.a(jSONObject2, eVar.b().edit(), "OT_IAB_DEFAULT_AVL");
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayNames;
        if (jSONObject.length() > 0) {
            OTLogger.a("IABHelper", 3, "domain id contains publisher restriction.");
            JSONArray jSONArrayNames2 = jSONObject.names();
            if (jSONArrayNames2 != null) {
                for (int i = 0; i < jSONArrayNames2.length(); i++) {
                    String string = jSONArrayNames2.getString(i);
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    if (jSONObject3.length() != 0 && (jSONArrayNames = jSONObject3.names()) != null) {
                        for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                            String string2 = jSONArrayNames.getString(i2);
                            int i3 = jSONObject3.getInt(string2);
                            if (i3 != 0) {
                                if (i3 == 1) {
                                    if (jSONObject2.has(string2)) {
                                        JSONObject jSONObject4 = jSONObject2.getJSONObject(string2);
                                        if (jSONObject4.has("purposes")) {
                                            JSONArray jSONArray = jSONObject4.getJSONArray("purposes");
                                            int i4 = Integer.parseInt(string);
                                            List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
                                            int i5 = 0;
                                            while (true) {
                                                if (i5 >= jSONArray.length()) {
                                                    i5 = -1;
                                                    break;
                                                } else if (i4 == jSONArray.getInt(i5)) {
                                                    break;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                            if (i5 == -1) {
                                                jSONArray.put(string);
                                                jSONObject4.put("purposes", jSONArray);
                                                jSONObject2.put(string2, jSONObject4);
                                            }
                                        }
                                    }
                                } else if (i3 == 2 && jSONObject2.has(string2)) {
                                    JSONObject jSONObject5 = jSONObject2.getJSONObject(string2);
                                    if (jSONObject5.has("legIntPurposes")) {
                                        JSONArray jSONArray2 = jSONObject5.getJSONArray("legIntPurposes");
                                        int i6 = Integer.parseInt(string);
                                        List<Class<?>> list2 = com.onetrust.otpublishers.headless.Internal.d.a;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= jSONArray2.length()) {
                                                i7 = -1;
                                                break;
                                            } else if (i6 == jSONArray2.getInt(i7)) {
                                                break;
                                            } else {
                                                i7++;
                                            }
                                        }
                                        if (i7 == -1) {
                                            jSONArray2.put(string);
                                            jSONObject5.put("legIntPurposes", jSONArray2);
                                            jSONObject2.put(string2, jSONObject5);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009b A[PHI: r7
  0x009b: PHI (r7v25 ??) = (r7v30 ??), (r7v31 ??) binds: [B:35:0x00dd, B:21:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x009d A[PHI: r7
  0x009d: PHI (r7v21 ??) = (r7v35 ??), (r7v36 ??), (r7v37 ??), (r7v38 ??), (r7v39 ??) binds: [B:29:0x00bb, B:33:0x00cf, B:35:0x00dd, B:19:0x008b, B:21:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0126 A[PHI: r7
  0x0126: PHI (r7v10 ??) = (r7v42 ??), (r7v43 ??), (r7v44 ??) binds: [B:69:0x017e, B:65:0x016d, B:50:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0128 A[PHI: r7
  0x0128: PHI (r7v8 ??) = (r7v48 ??), (r7v49 ??), (r7v50 ??) binds: [B:69:0x017e, B:65:0x016d, B:50:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [int] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17, types: [org.json.JSONObject] */
    public static void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str, boolean z) throws JSONException {
        JSONArray jSONArrayNames;
        ?? r7;
        int i;
        ?? r8;
        ?? r9;
        ?? r10;
        ?? r11;
        int i2;
        int i3;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        OTLogger.a("IABHelper", 4, "saved vendors" + jSONObject2);
        OTLogger.a("IABHelper", 4, "overridden vendors" + jSONObject3);
        for (int i4 = 0; i4 < jSONObject.length() && (jSONArrayNames = jSONObject.names()) != null; i4++) {
            String string = jSONArrayNames.get(i4).toString();
            if (jSONObject3.has(string)) {
                OTLogger.a("IABHelper", 3, "adding toggle status ");
                if (!jSONObject2.has(string)) {
                    boolean zEquals = str.equals("opt-out");
                    if (!jSONObject3.getJSONObject(string).getBoolean(OTVendorUtils.CONSENT_TYPE) || jSONObject.getJSONObject(string).getJSONArray("purposes").length() <= 0) {
                        r15 = zEquals;
                        r15 = -1;
                    }
                    r15 = zEquals;
                    r12 = r15;
                    if (!jSONObject3.getJSONObject(string).getBoolean("legInt") || jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() <= 0) {
                        r13 = i2;
                        r12 = i2;
                        r14 = i2;
                        r12 = i2;
                        r13 = i2;
                        r12 = i2;
                        r14 = r15;
                        r12 = r15;
                        i3 = -1;
                        r13 = r12;
                    } else {
                        r13 = i2;
                        r12 = i2;
                        r14 = i2;
                        r12 = i2;
                        r14 = r15;
                        r12 = r15;
                        i3 = 1;
                        r13 = r14;
                    }
                } else {
                    i2 = jSONObject3.getJSONObject(string).getBoolean(OTVendorUtils.CONSENT_TYPE) ? jSONObject2.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE) : -1;
                    r12 = i2;
                    if (jSONObject3.getJSONObject(string).getBoolean("legInt")) {
                        i3 = jSONObject2.getJSONObject(string).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
                        if (-1 == i3) {
                            if (!jSONObject3.getJSONObject(string).getBoolean("legInt") || jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() <= 0) {
                                r13 = i2;
                                r12 = i2;
                                r14 = i2;
                                r12 = i2;
                                r13 = i2;
                                r12 = i2;
                                r14 = r15;
                                r12 = r15;
                                i3 = -1;
                                r13 = r12;
                            } else {
                                r13 = i2;
                                r12 = i2;
                                r14 = i2;
                                r12 = i2;
                                r14 = r15;
                                r12 = r15;
                                i3 = 1;
                                r13 = r14;
                            }
                        }
                    } else {
                        r13 = i2;
                        r12 = i2;
                        r14 = i2;
                        r12 = i2;
                        r13 = i2;
                        r12 = i2;
                        r14 = r15;
                        r12 = r15;
                        i3 = -1;
                        r13 = r12;
                    }
                }
                r13 = i2;
                jSONObject.getJSONObject(string).put(OTVendorUtils.CONSENT_TYPE, r13);
                if (z) {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, i3);
                } else {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, -1);
                }
            }
            if (!jSONObject3.has(string)) {
                boolean zEquals2 = str.equals("opt-out");
                if (!jSONObject2.has(string)) {
                    if (jSONObject.getJSONObject(string).getJSONArray("purposes").length() <= 0) {
                        r11 = zEquals2;
                        r11 = -1;
                    }
                    r11 = zEquals2;
                    r10 = r11;
                    r8 = r11;
                    if (jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() > 0) {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = 1;
                        r9 = r10;
                    } else {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = -1;
                        r9 = r8;
                    }
                } else {
                    if (jSONObject2.getJSONObject(string).has(OTVendorUtils.CONSENT_TYPE)) {
                        r7 = jSONObject2.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE);
                    } else if (jSONObject.getJSONObject(string).getJSONArray("purposes").length() <= 0) {
                        r7 = zEquals2;
                        r7 = -1;
                    }
                    r7 = zEquals2;
                    if (jSONObject2.getJSONObject(string).has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) {
                        int i5 = jSONObject2.getJSONObject(string).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
                        if (-1 != i5) {
                            i = i5;
                            r9 = r7;
                        } else if (jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() > 0) {
                            r10 = r7;
                            r8 = r7;
                            r10 = r7;
                            r8 = r7;
                            i = 1;
                            r9 = r10;
                        } else {
                            r10 = r7;
                            r8 = r7;
                            r10 = r7;
                            r8 = r7;
                            i = -1;
                            r9 = r8;
                        }
                    } else if (jSONObject.getJSONObject(string).getJSONArray("legIntPurposes").length() > 0) {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = 1;
                        r9 = r10;
                    } else {
                        r10 = r7;
                        r8 = r7;
                        r10 = r7;
                        r8 = r7;
                        i = -1;
                        r9 = r8;
                    }
                }
                jSONObject.getJSONObject(string).put(OTVendorUtils.CONSENT_TYPE, r9);
                if (z) {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, i);
                } else {
                    jSONObject.getJSONObject(string).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, -1);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    public final String a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (z2) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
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
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
            C0154d.a("Saved IAB Active Vendor List : ", 3, string2, "IABHelper");
            return string2;
        }
        OTLogger.a("IABHelper", 3, "Vendor List is empty");
        return string2;
    }

    public final void a(Context context, boolean z) {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i;
        try {
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
            int i2 = eVar2.b().getInt("OT_IAB_TCFPOLICY_VERSION", 0);
            int i3 = eVar2.b().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
            int i4 = eVar2.b().getInt("OT_IAB_PURPOSEONETREATMENT", 1);
            Date dateA = a(eVar2);
            Date dateA2 = a(eVar2, dateA);
            try {
                JSONObject jSONObject = new JSONObject(eVar2.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", ""));
                com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
                JSONObject jSONObjectG = gVar.g();
                if (i3 == 0) {
                    Q.a(context, eVar2, jSONObjectG);
                    eVar = eVar2;
                    i = eVar.b().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
                } else {
                    eVar = eVar2;
                    i = i3;
                }
                JSONObject jSONObjectE = gVar.e();
                String strD = d(jSONObjectE);
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObjectE.has("publisher")) {
                    JSONObject jSONObject3 = jSONObjectE.getJSONObject("publisher");
                    if (jSONObject3.has("restrictions")) {
                        jSONObject2 = jSONObject3.getJSONObject("restrictions");
                    }
                }
                JSONObject jSONObject4 = jSONObject2;
                boolean zN = gVar.n();
                String str2 = "IabV2Data";
                if (zN) {
                    str2 = "Iab2V2Data";
                }
                String str3 = str2;
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("Version", 2);
                jSONObject5.put("Created", dateA2);
                jSONObject5.put("LastUpdated", dateA);
                jSONObject5.put("CmpId", Integer.parseInt(jSONObjectG.getJSONObject(str3).getString("cmpId")));
                jSONObject5.put("CmpVersion", Integer.parseInt(jSONObjectG.getJSONObject(str3).getString("cmpVersion")));
                jSONObject5.put("ConsentScreen", Integer.parseInt(jSONObjectG.getJSONObject(str3).getString("consentScreen")));
                jSONObject5.put("ConsentLanguage", strD);
                jSONObject5.put("PublisherCC", jSONObjectE.optString("PublisherCC"));
                jSONObject5.put("VendorListVersion", i);
                jSONObject5.put("TcfPolicyVersion", i2);
                jSONObject5.put("PurposesConsent", a(jSONObject.getJSONObject("purposes")));
                jSONObject5.put("PurposesLITransparency", b(jSONObject.getJSONObject("purposeLegitimateInterests")));
                jSONObject5.put("SpecialFeatureOptins", c(jSONObject.getJSONObject("special_feature_opt_ins")));
                jSONObject5.put("VendorConsents", a(""));
                jSONObject5.put("VendorLegitimateInterest", a("legInt"));
                jSONObject5.put("OOBVendorsAllowed", new JSONArray());
                jSONObject5.put("DisclosedVendors", new JSONArray());
                jSONObject5.put("AllowedVendors", new JSONArray());
                jSONObject5.put("NumCustomPurposes", 0);
                jSONObject5.put("CustomPurposesConsent", new JSONArray());
                jSONObject5.put("CustomPurposesLITransparency", new JSONArray());
                jSONObject5.put("PurposeOneTreatment", i4);
                jSONObject5.put("IsServiceSpecific", 1);
                jSONObject5.put("UseNonStandardStacks", jSONObjectE.optBoolean("UseNonStandardStacks") ? 1 : 0);
                jSONObject5.put("gdprApplies", com.onetrust.otpublishers.headless.Internal.d.h(context) ? 1 : 0);
                str = "IABHelper";
                try {
                    OTLogger.a(str, 4, "PublisherRestrictions = " + jSONObject4);
                    jSONObject5.put("PublisherRestrictions", jSONObject4);
                    int iD = d(a());
                    OTLogger.a(str, 4, "maxVendorIDFromVendorList = " + iD);
                    jSONObject5.put("maxVendorIDFromVendorList", iD);
                    a("IAB Encoder Input : ", jSONObject5);
                    L.a(zN).getClass();
                    OTLogger.a(str, 4, "IAB Encoded String : " + L.a(context, jSONObject5));
                    L.a(zN).getClass();
                    a("IAB Encoded Output : ", L.b(context));
                    eVar.b().edit().putBoolean("OT_SAVED_TC_STRING_TYPE_DEFAULT", z).apply();
                } catch (Exception e) {
                    e = e;
                    C0160j.a(e, new StringBuilder("error while constructing IAB encoder input "), 6, str);
                }
            } catch (Exception e2) {
                e = e2;
                str = "IABHelper";
            }
        } catch (Exception e3) {
            e = e3;
            str = "IABHelper";
        }
    }

    public static void a(String str, JSONObject jSONObject) {
        OTLogger.a("IABHelper", 4, str);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                try {
                    String string = jSONArrayNames.getString(i);
                    OTLogger.a("IABHelper", 4, string + ": " + jSONObject.getString(string));
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("error while logging IAB encoder details : "), 5, "IABHelper");
                }
            }
        }
    }

    public static Date a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
        Date date = new Date();
        Date date2 = new Date(date.getTime() - (date.getTime() % 86400000));
        SharedPreferences.Editor editorEdit = eVar.b().edit();
        editorEdit.putString("OT_IAB_TCStr_LastUpdated", date2.toString());
        editorEdit.putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", date2.getTime()).apply();
        OTLogger.a("IABHelper", 3, "Tc string updating date timestamp = " + date2.getTime());
        return date2;
    }

    public static Date a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, Date date) {
        SharedPreferences.Editor editorEdit = eVar.b().edit();
        editorEdit.putString("OT_IAB_TCStr_Created", date.toString());
        editorEdit.putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", date.getTime()).apply();
        OTLogger.a("IABHelper", 3, "Tc string Created date timestamp = " + date.getTime());
        return date;
    }

    public static JSONArray a(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < jSONObject.length(); i++) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i).toString()));
                }
            } catch (Exception e) {
                C0160j.a(e, new StringBuilder("error in getting purpose ids : "), 6, "IABHelper");
            }
        }
        OTLogger.a("IABHelper", 3, "purposes consent " + (!(jSONArray instanceof JSONArray) ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray)));
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:35:0x010b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:51:0x014b A[Catch: Exception -> 0x0195, TryCatch #2 {Exception -> 0x0195, blocks: (B:49:0x0145, B:51:0x014b, B:53:0x0155, B:54:0x015d, B:55:0x0168, B:57:0x016e), top: B:84:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x016e A[Catch: Exception -> 0x0195, TRY_LEAVE, TryCatch #2 {Exception -> 0x0195, blocks: (B:49:0x0145, B:51:0x014b, B:53:0x0155, B:54:0x015d, B:55:0x0168, B:57:0x016e), top: B:84:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public final JSONArray a(String str) {
        JSONArray jSONArray;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        SharedPreferences sharedPreferences;
        boolean z2;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String string;
        JSONObject jSONObject;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        String string2;
        String string3;
        boolean z3;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        JSONArray jSONArray4 = new JSONArray();
        JSONArray jSONArray5 = new JSONArray();
        Context context = this.a;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
        boolean z5 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        try {
            if (z4) {
                if (z4) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    jSONArray = jSONArray5;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string4);
                }
                z = true;
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z2) {
                    if (z2) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string5);
                        i = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                        sharedPreferences2 = aVar;
                    } else if (z) {
                        sharedPreferences2 = hVar;
                    }
                    string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        try {
                            jSONObject = new JSONObject(string);
                        } catch (JSONException e) {
                            C0159i.a(e, new StringBuilder("error while returning culture domain data, err: "), 6, "OneTrust");
                            jSONObject = new JSONObject();
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    if (!jSONObject.isNull("LegIntSettings") && jSONObject.getJSONObject("LegIntSettings").has("PAllowLI")) {
                        z5 = jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
                    }
                    z3 = z5;
                    jSONObject2 = new JSONObject(a());
                    while (i < jSONObject2.length()) {
                        String string6 = jSONObject2.names().get(i).toString();
                        jSONArray2 = jSONArray4;
                        jSONArray3 = jSONArray;
                        try {
                            a(str, jSONArray2, jSONArray3, jSONObject2.getJSONObject(string6), string6, z3);
                            i++;
                            jSONArray4 = jSONArray2;
                            jSONArray = jSONArray3;
                        } catch (Exception e2) {
                            e = e2;
                            C0160j.a(e, new StringBuilder("error in getting vendor ids : "), 6, "IABHelper");
                            StringBuilder sb = new StringBuilder("vendor consent ");
                            if (jSONArray2 instanceof JSONArray) {
                                string2 = JSONArrayInstrumentation.toString(jSONArray2);
                            } else {
                                string2 = jSONArray2.toString();
                            }
                            StringBuilder sbAppend = sb.append(string2).append("vendor legInt ");
                            if (jSONArray3 instanceof JSONArray) {
                                string3 = JSONArrayInstrumentation.toString(jSONArray3);
                            } else {
                                string3 = jSONArray3.toString();
                            }
                            OTLogger.a("IABHelper", 3, sbAppend.append(string3).toString());
                            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                return jSONArray2;
                            }
                            return jSONArray3;
                        }
                    }
                    jSONArray2 = jSONArray4;
                    jSONArray3 = jSONArray;
                    StringBuilder sb2 = new StringBuilder("vendor consent ");
                    if (jSONArray2 instanceof JSONArray) {
                        string2 = jSONArray2.toString();
                    } else {
                        string2 = JSONArrayInstrumentation.toString(jSONArray2);
                    }
                    StringBuilder sbAppend2 = sb2.append(string2).append("vendor legInt ");
                    if (jSONArray3 instanceof JSONArray) {
                        string3 = jSONArray3.toString();
                    } else {
                        string3 = JSONArrayInstrumentation.toString(jSONArray3);
                    }
                    OTLogger.a("IABHelper", 3, sbAppend2.append(string3).toString());
                    if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                        return jSONArray2;
                    }
                    return jSONArray3;
                }
                z = z;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    i = 0;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z) {
                        sharedPreferences2 = hVar;
                    }
                } else if (z) {
                    sharedPreferences2 = hVar;
                }
                string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = new JSONObject();
                }
                if (!jSONObject.isNull("LegIntSettings")) {
                    z5 = jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
                }
                z3 = z5;
                jSONObject2 = new JSONObject(a());
                while (i < jSONObject2.length()) {
                    String string7 = jSONObject2.names().get(i).toString();
                    jSONArray2 = jSONArray4;
                    jSONArray3 = jSONArray;
                    a(str, jSONArray2, jSONArray3, jSONObject2.getJSONObject(string7), string7, z3);
                    i++;
                    jSONArray4 = jSONArray2;
                    jSONArray = jSONArray3;
                }
                jSONArray2 = jSONArray4;
                jSONArray3 = jSONArray;
                StringBuilder sb3 = new StringBuilder("vendor consent ");
                if (jSONArray2 instanceof JSONArray) {
                    string2 = jSONArray2.toString();
                } else {
                    string2 = JSONArrayInstrumentation.toString(jSONArray2);
                }
                StringBuilder sbAppend3 = sb3.append(string2).append("vendor legInt ");
                if (jSONArray3 instanceof JSONArray) {
                    string3 = jSONArray3.toString();
                } else {
                    string3 = JSONArrayInstrumentation.toString(jSONArray3);
                }
                OTLogger.a("IABHelper", 3, sbAppend3.append(string3).toString());
                if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                    return jSONArray2;
                }
                return jSONArray3;
            }
            jSONArray4 = jSONArray4;
            if (z2) {
                if (z2) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string8);
                    i = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z) {
                        sharedPreferences2 = hVar;
                    }
                } else if (z) {
                    sharedPreferences2 = hVar;
                }
                string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = new JSONObject();
                }
                if (!jSONObject.isNull("LegIntSettings")) {
                    z5 = jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
                }
                z3 = z5;
                jSONObject2 = new JSONObject(a());
                while (i < jSONObject2.length()) {
                    String string9 = jSONObject2.names().get(i).toString();
                    jSONArray2 = jSONArray4;
                    jSONArray3 = jSONArray;
                    a(str, jSONArray2, jSONArray3, jSONObject2.getJSONObject(string9), string9, z3);
                    i++;
                    jSONArray4 = jSONArray2;
                    jSONArray = jSONArray3;
                }
                jSONArray2 = jSONArray4;
                jSONArray3 = jSONArray;
                StringBuilder sb4 = new StringBuilder("vendor consent ");
                if (jSONArray2 instanceof JSONArray) {
                    string2 = jSONArray2.toString();
                } else {
                    string2 = JSONArrayInstrumentation.toString(jSONArray2);
                }
                StringBuilder sbAppend4 = sb4.append(string2).append("vendor legInt ");
                if (jSONArray3 instanceof JSONArray) {
                    string3 = jSONArray3.toString();
                } else {
                    string3 = JSONArrayInstrumentation.toString(jSONArray3);
                }
                OTLogger.a("IABHelper", 3, sbAppend4.append(string3).toString());
                if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                    return jSONArray2;
                }
                return jSONArray3;
            }
            z = z;
            if (!jSONObject.isNull("LegIntSettings")) {
                z5 = jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            z3 = z5;
            jSONObject2 = new JSONObject(a());
            while (i < jSONObject2.length()) {
                String string10 = jSONObject2.names().get(i).toString();
                jSONArray2 = jSONArray4;
                jSONArray3 = jSONArray;
                a(str, jSONArray2, jSONArray3, jSONObject2.getJSONObject(string10), string10, z3);
                i++;
                jSONArray4 = jSONArray2;
                jSONArray = jSONArray3;
            }
            jSONArray2 = jSONArray4;
            jSONArray3 = jSONArray;
        } catch (Exception e3) {
            e = e3;
            jSONArray2 = jSONArray4;
            jSONArray3 = jSONArray;
        }
        jSONArray = jSONArray5;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        }
        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            aVar = null;
            z = true;
        } else {
            aVar = null;
            z = false;
        }
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            i = 0;
            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            i = 0;
            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
        }
        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            if (z) {
                sharedPreferences2 = hVar;
            }
        } else if (z) {
            sharedPreferences2 = hVar;
        }
        string = sharedPreferences2.getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            jSONObject = new JSONObject(string);
        } else {
            jSONObject = new JSONObject();
        }
        StringBuilder sb5 = new StringBuilder("vendor consent ");
        if (jSONArray2 instanceof JSONArray) {
            string2 = jSONArray2.toString();
        } else {
            string2 = JSONArrayInstrumentation.toString(jSONArray2);
        }
        StringBuilder sbAppend5 = sb5.append(string2).append("vendor legInt ");
        if (jSONArray3 instanceof JSONArray) {
            string3 = jSONArray3.toString();
        } else {
            string3 = JSONArrayInstrumentation.toString(jSONArray3);
        }
        OTLogger.a("IABHelper", 3, sbAppend5.append(string3).toString());
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return jSONArray2;
        }
        return jSONArray3;
    }

    public static void a(String str, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject, String str2, boolean z) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            if (jSONObject.getInt(OTVendorUtils.CONSENT_TYPE) == 1) {
                jSONArray.put(Integer.parseInt(str2));
            }
        } else if (jSONObject.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) == 1 || (jSONObject.getJSONArray("purposes").length() == 0 && jSONObject.getJSONArray("legIntPurposes").length() == 0 && jSONObject.getJSONArray("specialPurposes").length() > 0 && z)) {
            jSONArray2.put(Integer.parseInt(str2));
        }
    }
}
