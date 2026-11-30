package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class g {
    public static boolean a(JSONObject jSONObject, boolean z) {
        return jSONObject != null ? jSONObject.getBoolean("PAllowLI") : z;
    }

    public void a(JSONArray jSONArray, JSONObject jSONObject, Context context) {
        JSONObject jSONObject2;
        int i = 0;
        while (i < jSONArray.length()) {
            try {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                if (jSONObject3.has("SubGroups") && jSONObject3.has("CustomGroupId") && !jSONObject3.getString("Status").contains("always")) {
                    String string = jSONObject3.getString("CustomGroupId");
                    int i2 = jSONObject.getInt(string);
                    jSONObject2 = jSONObject;
                    a(jSONObject2, string, a(jSONObject2, i2, jSONObject3, false, null, null), i2, context);
                } else {
                    jSONObject2 = jSONObject;
                }
                i++;
                jSONObject = jSONObject2;
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while setting default consent status of parent category,err: " + e.toString());
                return;
            }
        }
    }

    public void a(JSONArray jSONArray, q qVar, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        try {
            String string = dVar.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                jSONObject = new JSONObject(string);
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.has("SubGroups")) {
                    String strOptString = jSONObject2.optString("CustomGroupId", AnalyticsConstants.PAST_RESERVATION_ARRIVAL_WINDOW);
                    int iA = qVar.a(q.b(strOptString), "purposeLegitimateInterests", "active", dVar, false);
                    int iA2 = a(new JSONObject(), iA, jSONObject2, true, qVar, dVar);
                    if (jSONObject.has("purposeLegitimateInterests")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("purposeLegitimateInterests");
                        if (iA >= 0 && iA != iA2) {
                            jSONObject3.put(q.b(strOptString), iA2);
                            jSONObject.put("purposeLegitimateInterests", jSONObject3);
                            OTLogger.a(3, "OneTrust", "setting LI status of " + strOptString + " to " + iA2 + "as per status configured for its subgroups");
                        }
                    }
                }
            }
            dVar.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", JSONObjectInstrumentation.toString(jSONObject)).apply();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while setting default LI status of parent category,err: " + e.toString());
        }
    }

    public static int a(JSONObject jSONObject, int i, JSONObject jSONObject2, boolean z, q qVar, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        int iA;
        JSONArray jSONArray = jSONObject2.getJSONArray("SubGroups");
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
            if (jSONObject3.optString("Status", "").startsWith("always")) {
                i3++;
                i2++;
            } else {
                String strOptString = jSONObject3.optString("CustomGroupId", AnalyticsConstants.PAST_RESERVATION_ARRIVAL_WINDOW);
                if (!z || qVar == null || dVar == null) {
                    iA = jSONObject.has(strOptString) ? jSONObject.getInt(strOptString) : -1;
                } else {
                    iA = qVar.a(q.b(strOptString), "purposeLegitimateInterests", "active", dVar, false);
                }
                if (iA == 0) {
                    return 0;
                }
                if (iA < 0) {
                    i3++;
                }
            }
        }
        if (i2 > 0) {
            if (i2 != jSONArray.length()) {
                return 1;
            }
        } else if (i3 != jSONArray.length()) {
            return 1;
        }
        return i;
    }

    public static void a(JSONObject jSONObject, String str, int i, int i2, Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        if (i2 < 0 || i2 == i) {
            return;
        }
        jSONObject.put(str, i);
        OTLogger.a(3, "OneTrust", "setting consent status of " + str + " to " + i + "as per status configured for its subgroups");
        OTLogger.a(3, "OTT_CONSENT_STATUS", "Updating SDK status of the parent category.");
        w wVar = new w(context);
        boolean z = true;
        if (wVar.b(str, i == 1)) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z = false;
                fVar = null;
            }
            if (z) {
                sharedPreferences = fVar;
            }
            wVar.c(sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
        }
    }
}
