package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0167q {
    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    public static void a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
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
        if (sharedPreferences.contains("OT_ALL_CONSENTED_GROUPS")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (sharedPreferences.contains("OTT_CONSENT_STATUS") && b(sharedPreferences.getString("OTT_CONSENT_STATUS", "{}"), jSONObject)) {
            return;
        }
        if (sharedPreferences.contains("OTT_ALWAYS_ACTIVE_GROUPS") && b(sharedPreferences.getString("OTT_ALWAYS_ACTIVE_GROUPS", "{}"), jSONObject)) {
            return;
        }
        OTLogger.a("AppDataUtils", 3, "checkAndUpdateConsentMap : " + jSONObject);
        C0157g.a(jSONObject, sharedPreferences.edit(), "OT_ALL_CONSENTED_GROUPS");
    }

    public static boolean b(String str, JSONObject jSONObject) {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            try {
                JSONArray jSONArrayNames = new JSONObject(str).names();
                if (jSONArrayNames == null) {
                    return true;
                }
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    jSONObject.put(jSONArrayNames.getString(i).toLowerCase(), -1);
                }
            } catch (JSONException e) {
                C0164n.a("checkAndUpdateConsentMap: ", e, 6, "AppDataUtils");
            }
        }
        return false;
    }

    public static boolean a(JSONObject jSONObject, boolean z) {
        if (jSONObject.optBoolean("IsIabPurpose") && jSONObject.optString("Status", "").contains("always")) {
            return true;
        }
        if (z) {
            return jSONObject.optBoolean("HasConsentOptOut") || jSONObject.optBoolean("HasLegIntOptOut");
        }
        return jSONObject.optBoolean("HasConsentOptOut");
    }

    public static void a(SharedPreferences sharedPreferences, boolean z, JSONArray jSONArray, JSONArray jSONArray2, boolean z2) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        if (z && z2 && !com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
            String string6 = sharedPreferences.getString("OTT_CONSENT_STATUS", "{}");
            String string7 = sharedPreferences.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "{}");
            String string8 = sharedPreferences.getString("OTT_CONSENTABLE_PARENT_GROUPS", "{}");
            String string9 = sharedPreferences.getString("OTT_CONSENT_LOG_DATA", "{}");
            String string10 = sharedPreferences.getString("OT_CL_DEFAULT_PAYLOAD", "{}");
            try {
                JSONObject jSONObject = new JSONObject(string6);
                JSONObject jSONObject2 = new JSONObject(string7);
                JSONArray jSONArray3 = new JSONArray(string8);
                JSONObject jSONObject3 = new JSONObject(string9);
                JSONObject jSONObject4 = new JSONObject(string10);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string11 = jSONArray.getString(i);
                    if (jSONObject2.has(string11)) {
                        String string12 = jSONObject2.getString(string11);
                        jSONObject2.remove(string11);
                        if (jSONObject.has(string12)) {
                            jSONObject.remove(string12);
                        }
                        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                            if (string12.equals(jSONArray3.getString(i2))) {
                                jSONArray3.remove(i2);
                            }
                        }
                    }
                    a(string11, jSONObject3, jSONObject4);
                }
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    String string13 = jSONArray.getString(i3);
                    if (jSONObject2.has(string13)) {
                        String string14 = jSONObject2.getString(string13);
                        jSONObject2.remove(string13);
                        if (jSONObject.has(string14)) {
                            jSONObject.remove(string14);
                        }
                        for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                            if (string14.equals(jSONArray3.getString(i4))) {
                                jSONArray3.remove(i4);
                            }
                        }
                    }
                    a(string13, jSONObject3);
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (jSONObject instanceof JSONObject) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                } else {
                    string = jSONObject.toString();
                }
                editorEdit.putString("OTT_CONSENT_STATUS", string);
                if (jSONObject2 instanceof JSONObject) {
                    string2 = JSONObjectInstrumentation.toString(jSONObject2);
                } else {
                    string2 = jSONObject2.toString();
                }
                editorEdit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", string2);
                if (jSONArray3 instanceof JSONArray) {
                    string3 = JSONArrayInstrumentation.toString(jSONArray3);
                } else {
                    string3 = jSONArray3.toString();
                }
                editorEdit.putString("OTT_PARENT_GROUPS", string3);
                if (jSONObject3 instanceof JSONObject) {
                    string4 = JSONObjectInstrumentation.toString(jSONObject3);
                } else {
                    string4 = jSONObject3.toString();
                }
                editorEdit.putString("OTT_CONSENT_LOG_DATA", string4);
                if (jSONObject4 instanceof JSONObject) {
                    string5 = JSONObjectInstrumentation.toString(jSONObject4);
                } else {
                    string5 = jSONObject4.toString();
                }
                editorEdit.putString("OT_CL_DEFAULT_PAYLOAD", string5);
                editorEdit.apply();
                return;
            } catch (JSONException e) {
                C0161k.a(e, new StringBuilder("exception while removing no toggle purposes from saved Data "), 6, "OneTrust");
                return;
            }
        }
        OTLogger.a("OneTrust", 3, "No changes in purpose toggle configurations found");
    }

    public static void a(String str, JSONObject jSONObject) {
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
            C0161k.a(e, new StringBuilder("exception while changing no  LI toggle purposes from saved Consent data"), 6, "OneTrust");
        }
    }

    public static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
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
            C0161k.a(e, new StringBuilder("exception while removing no toggle purposes from saved Consent data"), 6, "OneTrust");
        }
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str) {
        C0153c.a(eVar, "OT_TEMPLATE_TYPE", str);
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        eVar.b().edit().putBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", true).apply();
    }

    public static boolean a(String str) {
        return "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0080 A[Catch: JSONException -> 0x00e1, TryCatch #0 {JSONException -> 0x00e1, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:15:0x004e, B:17:0x0062, B:27:0x00b2, B:33:0x00c3, B:14:0x0049, B:18:0x0080, B:20:0x0084, B:22:0x008f, B:24:0x00a3, B:21:0x008a), top: B:38:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0084 A[Catch: JSONException -> 0x00e1, TryCatch #0 {JSONException -> 0x00e1, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:15:0x004e, B:17:0x0062, B:27:0x00b2, B:33:0x00c3, B:14:0x0049, B:18:0x0080, B:20:0x0084, B:22:0x008f, B:24:0x00a3, B:21:0x008a), top: B:38:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008a A[Catch: JSONException -> 0x00e1, TryCatch #0 {JSONException -> 0x00e1, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:15:0x004e, B:17:0x0062, B:27:0x00b2, B:33:0x00c3, B:14:0x0049, B:18:0x0080, B:20:0x0084, B:22:0x008f, B:24:0x00a3, B:21:0x008a), top: B:38:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3 A[Catch: JSONException -> 0x00e1, TryCatch #0 {JSONException -> 0x00e1, blocks: (B:5:0x0010, B:7:0x001b, B:9:0x0025, B:13:0x0043, B:15:0x004e, B:17:0x0062, B:27:0x00b2, B:33:0x00c3, B:14:0x0049, B:18:0x0080, B:20:0x0084, B:22:0x008f, B:24:0x00a3, B:21:0x008a), top: B:38:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b1  */
    public static void a(Context context, String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
                if (jSONObject2.has("lastLaunch")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("lastLaunch");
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
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    sharedPreferences.edit().putString("OT_SDK_API_FETCH_TIMESTAMP", strOptString).apply();
                    OTLogger.a("AppDataUtils", 3, "saveAPIFetchTimeStamp: value = " + strOptString);
                }
            }
        } catch (JSONException e) {
            C0164n.a("saveAPIFetchTimeStamp :", e, 6, "AppDataUtils");
        }
    }
}
