package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class p0 {
    public final Context a;
    public final SharedPreferences b;

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x0058  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public p0(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        this.a = context;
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
        this.b = sharedPreferences;
    }

    public final void a(JSONObject jSONObject, boolean z) {
        int i;
        String string = this.b.getString("OTT_CONSENT_LOG_DATA", "");
        String string2 = this.b.getString("OT_CL_DEFAULT_PAYLOAD", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            OTLogger.a("ConsentLogging", 5, "consentLogging not initialized.");
            return;
        }
        if (!z || !new OTPublishersHeadlessSDK(this.a).shouldShowBanner()) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                if (b(jSONObject2, jSONObject, z)) {
                    z.a(jSONObject2, new q0(this.a).a.b().edit(), "OTT_CONSENT_LOG_DATA");
                    String string3 = jSONObject2.getString("consentApi");
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("consentPayload");
                    String string4 = jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3);
                    OTLogger.a("ConsentLogging", 4, "payloadObj" + string4);
                    OTLogger.a("ConsentLogging", 4, "consent obj" + jSONObject2);
                    new com.onetrust.otpublishers.headless.Internal.Network.h(this.a).f(string3, 1, string4);
                    return;
                }
                return;
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("error in reading old consent data. error - "), 6, "ConsentLogging");
                return;
            }
        }
        try {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                JSONObject jSONObject4 = new JSONObject(string2);
                OTLogger.a("ConsentLogging", 4, "payloadObj default" + jSONObject4.getJSONObject("consentPayload"));
                OTLogger.a("ConsentLogging", 4, "consent obj default" + jSONObject4);
                com.onetrust.otpublishers.headless.Internal.Network.h hVar = new com.onetrust.otpublishers.headless.Internal.Network.h(this.a);
                String string5 = jSONObject4.getString("consentApi");
                JSONObject jSONObject5 = jSONObject4.getJSONObject("consentPayload");
                hVar.f(string5, 1, jSONObject5 == null ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5));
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
        b0.a(e, new StringBuilder("Error while logging consent for default values."), i, "ConsentLogging");
    }

    public final boolean b(JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        String strOptString = jSONObject.optString("consentPayload");
        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            OTLogger.a("ConsentLogging", 4, "Created consent logging template contains no payload");
            return false;
        }
        JSONObject jSONObject3 = new JSONObject(strOptString);
        String strOptString2 = jSONObject3.optString("purposes");
        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
            OTLogger.a("ConsentLogging", 4, "Created consent logging template contains no purpose");
            return false;
        }
        JSONObject jSONObject4 = new JSONObject(this.b.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", ""));
        JSONArray jSONArray = new JSONArray(strOptString2);
        if (!z) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString3 = jSONObject4.optString(jSONArray.getJSONObject(i).getString("Id"));
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                    OTLogger.a("ConsentLogging", 3, "always active purpose not updated");
                } else {
                    boolean zHas = jSONObject2.has(strOptString3);
                    String str = ReviewConfirmScreenContent.ReviewStateScreenContent.CONFIRMED_STATE_KEY;
                    if (zHas) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                        if (jSONObject2.getInt(strOptString3) <= 0) {
                            str = "OPT_OUT";
                        }
                        jSONObject5.put("TransactionType", str);
                    } else if (!new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).l(strOptString3)) {
                        JSONObject jSONObject6 = jSONArray.getJSONObject(i);
                        if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).b(strOptString3) <= 0) {
                            str = "OPT_OUT";
                        }
                        jSONObject6.put("TransactionType", str);
                    }
                }
            }
        }
        jSONObject3.put("purposes", jSONArray);
        jSONObject.put("consentPayload", jSONObject3);
        return true;
    }
}
