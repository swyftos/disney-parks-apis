package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class i {
    public com.onetrust.otpublishers.headless.Internal.Preferences.d a;
    public com.onetrust.otpublishers.headless.Internal.Preferences.e b;

    public i(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        this.a = dVar;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(dVar);
    }

    public String a() {
        return this.a.a().getString("OTT_CONSENT_LOG_DATA", "");
    }

    public void a(com.onetrust.otpublishers.headless.Internal.Models.a aVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("identifier", aVar.b.c);
        jSONObject.put("purposes", aVar.b.b);
        jSONObject.put("requestInformation", aVar.b.a);
        jSONObject2.put("consentApi", aVar.a);
        jSONObject2.put("consentPayload", jSONObject);
        OTLogger.a(3, "consent data", "data" + jSONObject2);
        this.a.a().edit().putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        this.a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        if (this.a.a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
            return;
        }
        String string = this.a.a().getString("OT_CL_DEFAULT_PAYLOAD", "");
        String string2 = this.a.a().getString("OT_CL_DEFAULT_TRANSACTION_VALUES", "");
        JSONObject jSONObject3 = new JSONObject(string);
        jSONObject3.getJSONObject("consentPayload").put("purposes", new JSONArray(string2));
        OTLogger.a(3, "consentLoggingDH", "default payload " + jSONObject3);
        this.a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject3)).apply();
    }

    public void b() {
        try {
            if (com.onetrust.otpublishers.headless.Internal.b.c(a())) {
                return;
            }
            OTLogger.a(4, "consentLoggingDH", "setting DSID to Consent payload");
            JSONObject jSONObject = new JSONObject(a());
            String strF = this.b.f();
            jSONObject.getJSONObject("consentPayload").put("identifier", strF);
            this.a.a().edit().putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject)).apply();
            if (this.a.a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(this.a.a().getString("OT_CL_DEFAULT_PAYLOAD", ""));
            jSONObject2.getJSONObject("consentPayload").put("identifier", strF);
            this.a.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        } catch (Exception e) {
            OTLogger.a(6, "consentLoggingDH", "error while setting DSID to consent payload" + e.getMessage());
        }
    }

    public void a(String str) {
        this.b.a.a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", str).apply();
    }

    public void a(int i) {
        this.b.a.a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", i).apply();
    }

    public void a(Context context, String str) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        OTLogger.a(4, "consentLoggingDH", "override data subject identifier : " + str);
        JSONObject jSONObject = new JSONObject();
        if (this.b.f().equals(str)) {
            return;
        }
        a(str);
        b();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(a())) {
            jSONObject = new JSONObject(a());
        }
        if (jSONObject.length() > 0) {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                fVar = null;
            }
            if (z) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getInt("OTT_USER_CONSENT_STATUS", -1) == 1) {
                OTLogger.a(4, "consentLoggingDH", "Consent logging with overridden data subject identifier");
                if (jSONObject.getJSONObject("consentPayload").getJSONArray("purposes").length() > 0) {
                    String string = jSONObject.getString("consentApi");
                    com.onetrust.otpublishers.headless.Internal.Network.b bVar = new com.onetrust.otpublishers.headless.Internal.Network.b(context);
                    JSONObject jSONObject2 = jSONObject.getJSONObject("consentPayload");
                    bVar.a("https://cookies2-ds.dev.otdev.org/request/v1/", string, jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2), 1);
                }
            }
        }
    }
}
