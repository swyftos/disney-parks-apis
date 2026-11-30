package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class q0 {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g b;

    public q0(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.a = eVar;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, eVar);
    }

    public final void a() {
        try {
            if (com.onetrust.otpublishers.headless.Internal.d.v(this.a.b().getString("OTT_CONSENT_LOG_DATA", ""))) {
                return;
            }
            OTLogger.a("consentLoggingDH", 4, "setting DSID to Consent payload");
            JSONObject jSONObject = new JSONObject(this.a.b().getString("OTT_CONSENT_LOG_DATA", ""));
            String strT = this.b.t();
            jSONObject.getJSONObject("consentPayload").put("identifier", strT);
            this.a.b().edit().putString("OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject)).apply();
            if (this.a.b().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(this.a.b().getString("OT_CL_DEFAULT_PAYLOAD", ""));
            jSONObject2.getJSONObject("consentPayload").put("identifier", strT);
            this.a.b().edit().putString("OT_CL_DEFAULT_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject2)).apply();
        } catch (Exception e) {
            c0.a(e, new StringBuilder("error while setting DSID to consent payload"), 6, "consentLoggingDH");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00dd A[PHI: r2
  0x00dd: PHI (r2v25 com.onetrust.otpublishers.headless.Internal.Preferences.a) = 
  (r2v15 com.onetrust.otpublishers.headless.Internal.Preferences.a)
  (r2v35 com.onetrust.otpublishers.headless.Internal.Preferences.a)
 binds: [B:53:0x0151, B:30:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2 A[PHI: r13
  0x00e2: PHI (r13v4 com.onetrust.otpublishers.headless.Internal.Preferences.h) = 
  (r13v1 com.onetrust.otpublishers.headless.Internal.Preferences.h)
  (r13v6 com.onetrust.otpublishers.headless.Internal.Preferences.h)
 binds: [B:55:0x0154, B:32:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0123  */
    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    /* JADX WARN: Code duplicated, block: B:46:0x012d  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    public final void b(Context context, String str) {
        SharedPreferences sharedPreferences;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        OTLogger.a("consentLoggingDH", 4, "override data subject identifier : " + str);
        JSONObject jSONObject = new JSONObject();
        if (this.b.t().equals(str)) {
            return;
        }
        this.b.u(str);
        a();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.a.b().getString("OTT_CONSENT_LOG_DATA", ""))) {
            jSONObject = new JSONObject(this.a.b().getString("OTT_CONSENT_LOG_DATA", ""));
        }
        if (jSONObject.length() > 0) {
            boolean z = false;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z = true;
                            aVar = null;
                        } else {
                            aVar = null;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
            } else {
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z = true;
                            aVar = null;
                        } else {
                            aVar = null;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
            }
            if (sharedPreferences.getInt("OTT_USER_CONSENT_STATUS", -1) == 1) {
                OTLogger.a("consentLoggingDH", 4, "Consent logging with overridden data subject identifier");
                if (jSONObject.getJSONObject("consentPayload").getJSONArray("purposes").length() > 0) {
                    String string3 = jSONObject.getString("consentApi");
                    com.onetrust.otpublishers.headless.Internal.Network.h hVar2 = new com.onetrust.otpublishers.headless.Internal.Network.h(context);
                    JSONObject jSONObject2 = jSONObject.getJSONObject("consentPayload");
                    hVar2.f(string3, 1, jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
                }
            }
        }
    }

    public final void c(com.onetrust.otpublishers.headless.Internal.Models.a aVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("identifier", aVar.b.c);
        jSONObject.put("purposes", aVar.b.b);
        jSONObject.put("requestInformation", aVar.b.a);
        jSONObject2.put("consentApi", aVar.a);
        jSONObject2.put("consentPayload", jSONObject);
        OTLogger.a("consent data", 3, "data" + jSONObject2);
        v.a(this.a, "OTT_CONSENT_LOG_DATA", JSONObjectInstrumentation.toString(jSONObject2));
        z.a(jSONObject2, this.a.b().edit(), "OT_CL_DEFAULT_PAYLOAD");
        if (this.a.b().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
            return;
        }
        String string = this.a.b().getString("OT_CL_DEFAULT_PAYLOAD", "");
        String string2 = this.a.b().getString("OT_CL_DEFAULT_TRANSACTION_VALUES", "");
        JSONObject jSONObject3 = new JSONObject(string);
        jSONObject3.getJSONObject("consentPayload").put("purposes", new JSONArray(string2));
        OTLogger.a("consentLoggingDH", 3, "default payload " + jSONObject3);
        z.a(jSONObject3, this.a.b().edit(), "OT_CL_DEFAULT_PAYLOAD");
    }
}
