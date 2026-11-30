package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class N {
    public static boolean a(String str, String str2, JSONObject jSONObject, boolean z) throws JSONException {
        if (str.equalsIgnoreCase(str2)) {
            jSONObject.put("userConsentStatus", z ? "OPT_IN" : "OPT_OUT");
            return true;
        }
        OTLogger.a("UCPurposesDataHandler", 5, "Invalid ID passed to update UCP Consent values");
        return false;
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        SharedPreferences.Editor editorEdit = eVar.b().edit();
        editorEdit.putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject));
        editorEdit.putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject2));
        editorEdit.putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject3));
        editorEdit.apply();
    }

    public static int a(String str, JSONObject jSONObject) {
        OTLogger.a("UCPurposesDataHandler", 4, "getConsentStatus: " + str + " : " + jSONObject);
        if (!jSONObject.has(str)) {
            return -1;
        }
        String strOptString = jSONObject.optJSONObject(str).optString("userConsentStatus");
        int i = (ConstantsKt.DEVICE_STATUS_ACTIVE.equalsIgnoreCase(strOptString) || "OPT_IN".equalsIgnoreCase(strOptString)) ? 1 : 0;
        OTLogger.a("UCPurposesDataHandler", 4, "getConsentStatus: " + str + " : " + i);
        return i;
    }
}
