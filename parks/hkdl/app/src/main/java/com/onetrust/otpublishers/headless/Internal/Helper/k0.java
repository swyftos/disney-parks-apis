package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class k0 {
    /* JADX WARN: Code duplicated, block: B:11:0x004f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static void a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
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
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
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
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        if (sharedPreferences.contains("OT_ALL_CONSENTED_GROUPS")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (sharedPreferences.contains("OTT_CONSENT_STATUS") && j(sharedPreferences.getString("OTT_CONSENT_STATUS", "{}"), jSONObject)) {
            return;
        }
        if (sharedPreferences.contains("OTT_ALWAYS_ACTIVE_GROUPS") && j(sharedPreferences.getString("OTT_ALWAYS_ACTIVE_GROUPS", "{}"), jSONObject)) {
            return;
        }
        OTLogger.a("AppDataUtils", 3, "checkAndUpdateConsentMap : " + jSONObject);
        z.a(jSONObject, sharedPreferences.edit(), "OT_ALL_CONSENTED_GROUPS");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0083 A[Catch: JSONException -> 0x0049, TryCatch #0 {JSONException -> 0x0049, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:17:0x0051, B:19:0x0065, B:29:0x00b4, B:35:0x00c5, B:16:0x004c, B:21:0x0083, B:23:0x0087, B:25:0x0092, B:27:0x00a6, B:24:0x008d), top: B:39:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0087 A[Catch: JSONException -> 0x0049, TryCatch #0 {JSONException -> 0x0049, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:17:0x0051, B:19:0x0065, B:29:0x00b4, B:35:0x00c5, B:16:0x004c, B:21:0x0083, B:23:0x0087, B:25:0x0092, B:27:0x00a6, B:24:0x008d), top: B:39:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x008d A[Catch: JSONException -> 0x0049, TryCatch #0 {JSONException -> 0x0049, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:17:0x0051, B:19:0x0065, B:29:0x00b4, B:35:0x00c5, B:16:0x004c, B:21:0x0083, B:23:0x0087, B:25:0x0092, B:27:0x00a6, B:24:0x008d), top: B:39:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6 A[Catch: JSONException -> 0x0049, TryCatch #0 {JSONException -> 0x0049, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:17:0x0051, B:19:0x0065, B:29:0x00b4, B:35:0x00c5, B:16:0x004c, B:21:0x0083, B:23:0x0087, B:25:0x0092, B:27:0x00a6, B:24:0x008d), top: B:39:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    public static void b(Context context, String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("info")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("info");
                if (jSONObject2.has("lastLaunch")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("lastLaunch");
                    boolean z = false;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
                    if (z2) {
                        if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                            } else {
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
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z = true;
                        } else {
                            aVar = null;
                        }
                    }
                    String strOptString = jSONObject3.optString("date");
                    if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    sharedPreferences.edit().putString("OT_SDK_API_FETCH_TIMESTAMP", strOptString).apply();
                    OTLogger.a("AppDataUtils", 3, "saveAPIFetchTimeStamp: value = " + strOptString);
                }
            }
        } catch (JSONException e) {
            g0.a("saveAPIFetchTimeStamp :", e, 6, "AppDataUtils");
        }
    }

    public static void c(SharedPreferences sharedPreferences, boolean z, JSONArray jSONArray, JSONArray jSONArray2, boolean z2) {
        if (!z || !z2 || com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
            OTLogger.a("OneTrust", 3, "No changes in purpose toggle configurations found");
            return;
        }
        String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "{}");
        String string2 = sharedPreferences.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "{}");
        String string3 = sharedPreferences.getString("OTT_CONSENTABLE_PARENT_GROUPS", "{}");
        String string4 = sharedPreferences.getString("OTT_CONSENT_LOG_DATA", "{}");
        String string5 = sharedPreferences.getString("OT_CL_DEFAULT_PAYLOAD", "{}");
        try {
            JSONObject jSONObject = new JSONObject(string);
            JSONObject jSONObject2 = new JSONObject(string2);
            JSONArray jSONArray3 = new JSONArray(string3);
            JSONObject jSONObject3 = new JSONObject(string4);
            JSONObject jSONObject4 = new JSONObject(string5);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string6 = jSONArray.getString(i);
                if (jSONObject2.has(string6)) {
                    String string7 = jSONObject2.getString(string6);
                    jSONObject2.remove(string6);
                    if (jSONObject.has(string7)) {
                        jSONObject.remove(string7);
                    }
                    for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                        if (string7.equals(jSONArray3.getString(i2))) {
                            jSONArray3.remove(i2);
                        }
                    }
                }
                g(string6, jSONObject3, jSONObject4);
            }
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                String string8 = jSONArray.getString(i3);
                if (jSONObject2.has(string8)) {
                    String string9 = jSONObject2.getString(string8);
                    jSONObject2.remove(string8);
                    if (jSONObject.has(string9)) {
                        jSONObject.remove(string9);
                    }
                    for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                        if (string9.equals(jSONArray3.getString(i4))) {
                            jSONArray3.remove(i4);
                        }
                    }
                }
                f(string8, jSONObject3);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject));
            editorEdit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", JSONObjectInstrumentation.toString(jSONObject2));
            editorEdit.putString("OTT_PARENT_GROUPS", JSONArrayInstrumentation.toString(jSONArray3));
            editorEdit.putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject3));
            editorEdit.putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject4));
            editorEdit.apply();
        } catch (JSONException e) {
            d0.a(e, new StringBuilder("exception while removing no toggle purposes from saved Data "), 6, "OneTrust");
        }
    }

    public static void d(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        eVar.b().edit().putBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", true).apply();
    }

    public static void e(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str) {
        v.a(eVar, "OT_TEMPLATE_TYPE", str);
    }

    public static void f(String str, JSONObject jSONObject) {
        try {
            JSONArray jSONArray = new JSONArray();
            if (jSONObject.has("consentPayload")) {
                jSONArray = jSONObject.getJSONObject("consentPayload").getJSONArray("purposes");
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                if (str.equalsIgnoreCase(jSONArray.getJSONObject(i).getString("Id"))) {
                    jSONArray.getJSONObject(i).put("TransactionType", "OPT_OUT");
                }
            }
        } catch (JSONException e) {
            d0.a(e, new StringBuilder("exception while changing no  LI toggle purposes from saved Consent data"), 6, "OneTrust");
        }
    }

    public static void g(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            if (jSONObject.has("consentPayload")) {
                jSONArray = jSONObject.getJSONObject("consentPayload").getJSONArray("purposes");
            }
            if (jSONObject2.has("consentPayload")) {
                jSONArray2 = jSONObject2.getJSONObject("consentPayload").getJSONArray("purposes");
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                Locale locale = Locale.ENGLISH;
                if (str.toLowerCase(locale).equals(jSONArray.getJSONObject(i).getString("Id").toLowerCase(locale))) {
                    jSONArray.remove(i);
                }
                if (str.toLowerCase(locale).equals(jSONArray2.getJSONObject(i).getString("Id").toLowerCase(locale))) {
                    jSONArray2.remove(i);
                }
            }
        } catch (JSONException e) {
            d0.a(e, new StringBuilder("exception while removing no toggle purposes from saved Consent data"), 6, "OneTrust");
        }
    }

    public static boolean h(String str) {
        return "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
    }

    public static boolean i(JSONObject jSONObject, boolean z) {
        if (jSONObject.optBoolean("IsIabPurpose") && jSONObject.optString("Status", "").contains("always")) {
            return true;
        }
        if (z) {
            return jSONObject.optBoolean("HasConsentOptOut") || jSONObject.optBoolean("HasLegIntOptOut");
        }
        return jSONObject.optBoolean("HasConsentOptOut");
    }

    public static boolean j(String str, JSONObject jSONObject) {
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            try {
                JSONArray jSONArrayNames = new JSONObject(str).names();
                if (jSONArrayNames == null) {
                    return true;
                }
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    jSONObject.put(jSONArrayNames.getString(i).toLowerCase(), -1);
                }
            } catch (JSONException e) {
                g0.a("checkAndUpdateConsentMap: ", e, 6, "AppDataUtils");
            }
        }
        return false;
    }
}
