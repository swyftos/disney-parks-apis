package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class v {
    public final Context a;
    public final SharedPreferences b;

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    public v(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        this.a = context;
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
        this.b = sharedPreferences;
    }

    public final void a(JSONObject jSONObject, boolean z) {
        String string;
        int i;
        String string2;
        String string3 = this.b.getString("OTT_CONSENT_LOG_DATA", "");
        String string4 = this.b.getString("OT_CL_DEFAULT_PAYLOAD", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
            OTLogger.a("ConsentLogging", 5, "consentLogging not initialized.");
            return;
        }
        if (!z || !new OTPublishersHeadlessSDK(this.a).shouldShowBanner()) {
            try {
                JSONObject jSONObject2 = new JSONObject(string3);
                if (a(jSONObject2, jSONObject, z)) {
                    C0157g.a(jSONObject2, new w(this.a).a.b().edit(), "OTT_CONSENT_LOG_DATA");
                    String string5 = jSONObject2.getString("consentApi");
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("consentPayload");
                    if (jSONObject3 instanceof JSONObject) {
                        string = JSONObjectInstrumentation.toString(jSONObject3);
                    } else {
                        string = jSONObject3.toString();
                    }
                    OTLogger.a("ConsentLogging", 4, "payloadObj" + string);
                    OTLogger.a("ConsentLogging", 4, "consent obj" + jSONObject2);
                    new com.onetrust.otpublishers.headless.Internal.Network.c(this.a).a(string5, 1, string);
                    return;
                }
                return;
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error in reading old consent data. error - "), 6, "ConsentLogging");
                return;
            }
        }
        try {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                JSONObject jSONObject4 = new JSONObject(string4);
                OTLogger.a("ConsentLogging", 4, "payloadObj default" + jSONObject4.getJSONObject("consentPayload"));
                OTLogger.a("ConsentLogging", 4, "consent obj default" + jSONObject4);
                com.onetrust.otpublishers.headless.Internal.Network.c cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                String string6 = jSONObject4.getString("consentApi");
                JSONObject jSONObject5 = jSONObject4.getJSONObject("consentPayload");
                if (jSONObject5 instanceof JSONObject) {
                    string2 = JSONObjectInstrumentation.toString(jSONObject5);
                } else {
                    string2 = jSONObject5.toString();
                }
                cVar.a(string6, 1, string2);
                return;
            }
            i = 5;
            try {
                OTLogger.a("ConsentLogging", 5, "consentLogging not initialized.");
                return;
            } catch (JSONException e2) {
                e = e2;
            }
        } catch (JSONException e3) {
            e = e3;
            i = 5;
        }
        C0159i.a(e, new StringBuilder("Error while logging consent for default values."), i, "ConsentLogging");
    }

    public final boolean a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        String strOptString = jSONObject.optString("consentPayload");
        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            OTLogger.a("ConsentLogging", 4, "Created consent logging template contains no payload");
            return false;
        }
        JSONObject jSONObject3 = new JSONObject(strOptString);
        String strOptString2 = jSONObject3.optString("purposes");
        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
            OTLogger.a("ConsentLogging", 4, "Created consent logging template contains no purpose");
            return false;
        }
        JSONObject jSONObject4 = new JSONObject(this.b.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", ""));
        JSONArray jSONArray = new JSONArray(strOptString2);
        if (!z) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString3 = jSONObject4.optString(jSONArray.getJSONObject(i).getString("Id"));
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                    if (jSONObject2.has(strOptString3)) {
                        jSONArray.getJSONObject(i).put("TransactionType", jSONObject2.getInt(strOptString3) > 0 ? "CONFIRMED" : "OPT_OUT");
                    } else if (!new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).b(strOptString3)) {
                        jSONArray.getJSONObject(i).put("TransactionType", new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).a(strOptString3) > 0 ? "CONFIRMED" : "OPT_OUT");
                    }
                } else {
                    OTLogger.a("ConsentLogging", 3, "always active purpose not updated");
                }
            }
        }
        jSONObject3.put("purposes", jSONArray);
        jSONObject.put("consentPayload", jSONObject3);
        return true;
    }
}
