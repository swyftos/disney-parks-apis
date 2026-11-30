package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class d {
    public static JSONArray a(JSONObject jSONObject, JSONArray jSONArray) {
        return jSONObject.has("consentPayload") ? jSONObject.getJSONObject("consentPayload").getJSONArray("purposes") : jSONArray;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, String str, JSONArray jSONArray) {
        if (jSONObject2.has(str)) {
            String string = jSONObject2.getString(str);
            jSONObject2.remove(str);
            if (jSONObject.has(string)) {
                jSONObject.remove(string);
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                if (string.equals(jSONArray.getString(i))) {
                    jSONArray.remove(i);
                }
            }
        }
    }

    public static boolean a(String str) {
        return "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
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

    public String a(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        String string = dVar.a().getString("OT_TEMPLATE_TYPE", "");
        return com.onetrust.otpublishers.headless.Internal.b.c(string) ? "" : string;
    }

    public void a(String str, JSONObject jSONObject) {
        try {
            JSONArray jSONArrayA = a(jSONObject, new JSONArray());
            for (int i = 0; i < jSONArrayA.length(); i++) {
                if (str.equalsIgnoreCase(jSONArrayA.getJSONObject(i).getString("Id"))) {
                    jSONArrayA.getJSONObject(i).put("TransactionType", "OPT_OUT");
                }
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "exception while changing no  LI toggle purposes from saved Consent data" + e.toString());
        }
    }

    public boolean a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("IabType");
        return "IAB2".equalsIgnoreCase(strOptString) || "IAB2V2".equalsIgnoreCase(strOptString);
    }

    public boolean b(com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        String strA = a(dVar);
        return "IAB2".equalsIgnoreCase(strA) || "IAB2V2".equalsIgnoreCase(strA);
    }

    public static boolean a(JSONObject jSONObject, String str) {
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            try {
                JSONArray jSONArrayNames = new JSONObject(str).names();
                if (jSONArrayNames == null) {
                    return true;
                }
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    jSONObject.put(jSONArrayNames.getString(i).toLowerCase(), -1);
                }
            } catch (JSONException e) {
                OTLogger.a(6, "AppDataUtils", "checkAndUpdateConsentMap: " + e);
            }
        }
        return false;
    }

    public static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArrayA = a(jSONObject, jSONArray);
            JSONArray jSONArrayA2 = a(jSONObject2, jSONArray2);
            for (int i = 0; i < jSONArrayA.length(); i++) {
                Locale locale = Locale.ENGLISH;
                if (str.toLowerCase(locale).equals(jSONArrayA.getJSONObject(i).getString("Id").toLowerCase(locale))) {
                    jSONArrayA.remove(i);
                }
                if (str.toLowerCase(locale).equals(jSONArrayA2.getJSONObject(i).getString("Id").toLowerCase(locale))) {
                    jSONArrayA2.remove(i);
                }
            }
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "exception while removing no toggle purposes from saved Consent data" + e.toString());
        }
    }

    public void a(SharedPreferences sharedPreferences, boolean z, JSONArray jSONArray, JSONArray jSONArray2, boolean z2) {
        if (!z || !z2 || com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
            OTLogger.a(3, "OneTrust", "No changes in purpose toggle configurations found");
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
                a(jSONObject, jSONObject2, string6, jSONArray3);
                a(string6, jSONObject3, jSONObject4);
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                String string7 = jSONArray.getString(i2);
                a(jSONObject, jSONObject2, string7, jSONArray3);
                a(string7, jSONObject3);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("OTT_CONSENT_STATUS", JSONObjectInstrumentation.toString(jSONObject));
            editorEdit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", JSONObjectInstrumentation.toString(jSONObject2));
            editorEdit.putString("OTT_PARENT_GROUPS", JSONArrayInstrumentation.toString(jSONArray3));
            editorEdit.putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject3));
            editorEdit.putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject4));
            editorEdit.apply();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "exception while removing no toggle purposes from saved Data " + e.toString());
        }
    }
}
