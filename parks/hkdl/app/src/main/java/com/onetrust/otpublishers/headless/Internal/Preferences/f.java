package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class f {
    /* JADX WARN: Code duplicated, block: B:10:0x0052  */
    /* JADX WARN: Code duplicated, block: B:12:0x0056  */
    /* JADX WARN: Code duplicated, block: B:13:0x005c  */
    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    public static String a(Context context, e eVar) {
        e eVar2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                new a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            String string2 = eVar.b().getString("OT_API_FETCH_STATUS_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.d.v(string2) ? new JSONObject(string2) : new JSONObject();
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error while getting status data json, err: "), 6, "OneTrust");
        }
        String string3 = eVar.b().getString("OTT_DOMAIN_DATA", "");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
            jSONObject2 = new JSONObject();
        } else {
            try {
                jSONObject2 = new JSONObject(string3);
            } catch (JSONException e2) {
                b0.a(e2, new StringBuilder("error while returning domain data, err: "), 6, "OneTrust");
                jSONObject2 = new JSONObject();
            }
        }
        try {
            String string4 = eVar.b().getString("OT_CULTURE_DATA", "");
            jSONObject3 = !com.onetrust.otpublishers.headless.Internal.d.v(string4) ? new JSONObject(string4) : new JSONObject();
        } catch (JSONException e3) {
            b0.a(e3, new StringBuilder("Error while getting culture data json on getCultureData, err: "), 6, "OneTrust");
        }
        b("status", jSONObject4, jSONObject);
        b("domain", jSONObject4, jSONObject2);
        b("culture", jSONObject4, jSONObject3);
        return JSONObjectInstrumentation.toString(jSONObject4);
    }

    public static void b(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Exception thrown while constructing ott data, err : "), 3, "OTSharedPreferenceHelper");
        }
    }
}
