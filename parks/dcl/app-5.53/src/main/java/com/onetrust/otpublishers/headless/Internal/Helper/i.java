package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class i {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;
    public final Context b;

    public i(Context context) {
        this.b = context;
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
    }

    public static OTGeolocationModel a(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
            return oTGeolocationModel;
        } catch (JSONException e) {
            f.a(e, new StringBuilder("error in formatting ott data with err = "), 6, "GLDataHandler");
            return oTGeolocationModel;
        }
    }

    public final OTGeolocationModel a(int i) {
        String string = "";
        if (i == 1) {
            string = this.a.b().getString("OTT_USER_CONSENT_LOCATION", "");
        } else if (i == 2) {
            string = this.a.b().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
        } else if (i == 3) {
            string = this.a.b().getString("OT_CONSENTED_LOCATION", "");
        }
        return a(string);
    }

    public final OTGeolocationModel a(String str, int i, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("country", str);
        jSONObject.put("state", str2);
        if (i == 1) {
            this.a.b().edit().putString("OTT_USER_CONSENT_LOCATION", JSONObjectInstrumentation.toString(jSONObject)).apply();
        } else if (i == 2) {
            this.a.b().edit().putString("OT_DATA_DOWNLOADED_GEO_LOCATION", JSONObjectInstrumentation.toString(jSONObject)).apply();
        } else if (i == 3) {
            this.a.b().edit().putString("OT_CONSENTED_LOCATION", JSONObjectInstrumentation.toString(jSONObject)).apply();
        }
        return a(JSONObjectInstrumentation.toString(jSONObject));
    }
}
