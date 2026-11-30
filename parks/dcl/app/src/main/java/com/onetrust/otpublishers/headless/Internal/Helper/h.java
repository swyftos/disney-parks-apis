package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class h {
    public final Context a;
    public final SharedPreferences b;

    public h(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        this.a = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.b = z ? fVar : sharedPreferences;
    }

    public void a(JSONObject jSONObject, boolean z) {
        String string = this.b.getString("OTT_CONSENT_LOG_DATA", "");
        String string2 = this.b.getString("OT_CL_DEFAULT_PAYLOAD", "");
        String str = "consentLogging not initialized.";
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            if (!z || !new OTPublishersHeadlessSDK(this.a).shouldShowBanner()) {
                try {
                    JSONObject jSONObject2 = new JSONObject(string);
                    if (a(jSONObject2, jSONObject, z)) {
                        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER");
                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(dVar);
                        dVar.a().edit().putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                        String string3 = jSONObject2.getString("consentApi");
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("consentPayload");
                        String string4 = jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3);
                        OTLogger.a(4, "ConsentLogging", "payloadObj" + string4);
                        OTLogger.a(4, "ConsentLogging", "consent obj" + jSONObject2);
                        new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a("https://cookies2-ds.dev.otdev.org/request/v1/", string3, string4, 1);
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    OTLogger.a(6, "ConsentLogging", "error in reading old consent data. error - " + e.getMessage());
                    return;
                }
            }
            try {
                if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    OTLogger.a(5, "ConsentLogging", "consentLogging not initialized.");
                    return;
                }
                JSONObject jSONObject4 = new JSONObject(string2);
                OTLogger.a(4, "ConsentLogging", "payloadObj default" + jSONObject4.getJSONObject("consentPayload"));
                OTLogger.a(4, "ConsentLogging", "consent obj default" + jSONObject4);
                com.onetrust.otpublishers.headless.Internal.Network.b bVar = new com.onetrust.otpublishers.headless.Internal.Network.b(this.a);
                String string5 = jSONObject4.getString("consentApi");
                JSONObject jSONObject5 = jSONObject4.getJSONObject("consentPayload");
                bVar.a("https://cookies2-ds.dev.otdev.org/request/v1/", string5, jSONObject5 == null ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5), 1);
                return;
            } catch (JSONException e2) {
                str = "Error while logging consent for default values." + e2.getMessage();
            }
        }
        OTLogger.a(5, "ConsentLogging", str);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:38:0x012c  */
    /* JADX WARN: Code duplicated, block: B:39:0x012f  */
    public final boolean a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        boolean z2;
        JSONObject jSONObject3;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        boolean z3;
        Object obj;
        String strOptString = jSONObject.optString("consentPayload");
        boolean z4 = false;
        if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
            OTLogger.a(4, "ConsentLogging", "Created consent logging template contains no payload");
            return false;
        }
        JSONObject jSONObject4 = new JSONObject(strOptString);
        String strOptString2 = jSONObject4.optString("purposes");
        if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
            OTLogger.a(4, "ConsentLogging", "Created consent logging template contains no purpose");
            return false;
        }
        JSONObject jSONObject5 = new JSONObject(this.b.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", ""));
        JSONArray jSONArray = new JSONArray(strOptString2);
        if (!z) {
            int i = 0;
            while (i < jSONArray.length()) {
                String strOptString3 = jSONObject5.optString(jSONArray.getJSONObject(i).getString("Id"));
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                    if (jSONObject2.has(strOptString3)) {
                        jSONArray.getJSONObject(i).put("TransactionType", jSONObject2.getInt(strOptString3) <= 0 ? "OPT_OUT" : "CONFIRMED");
                        z2 = z4;
                        jSONObject3 = jSONObject5;
                    } else {
                        Context context = this.a;
                        StringBuilder sb = new StringBuilder();
                        sb.append("com.onetrust.otpublishers.headless.preference");
                        jSONObject3 = jSONObject5;
                        sb.append("OTT_DEFAULT_USER");
                        SharedPreferences sharedPreferences = context.getSharedPreferences(sb.toString(), 0);
                        z2 = false;
                        if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z3 = true;
                        } else {
                            fVar = null;
                            z3 = false;
                        }
                        if (z3) {
                            sharedPreferences = fVar;
                        }
                        String string = sharedPreferences.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                            try {
                                Locale locale = Locale.ENGLISH;
                                if (!new JSONObject(string.toLowerCase(locale)).has(strOptString3.toLowerCase(locale))) {
                                    JSONObject jSONObject6 = jSONArray.getJSONObject(i);
                                    if (new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).a(strOptString3) <= 0) {
                                        obj = "OPT_OUT";
                                    } else {
                                        obj = "CONFIRMED";
                                    }
                                    jSONObject6.put("TransactionType", obj);
                                }
                            } catch (Exception e) {
                                OTLogger.a(6, "OTSPUtils", "Error in getting always active groups " + e.getMessage());
                            }
                        } else {
                            JSONObject jSONObject7 = jSONArray.getJSONObject(i);
                            if (new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).a(strOptString3) <= 0) {
                                obj = "OPT_OUT";
                            } else {
                                obj = "CONFIRMED";
                            }
                            jSONObject7.put("TransactionType", obj);
                        }
                    }
                } else {
                    z2 = z4;
                    jSONObject3 = jSONObject5;
                    OTLogger.a(3, "ConsentLogging", "always active purpose not updated");
                }
                i++;
                z4 = z2;
                jSONObject5 = jSONObject3;
            }
        }
        jSONObject4.put("purposes", jSONArray);
        jSONObject.put("consentPayload", jSONObject4);
        return true;
    }
}
