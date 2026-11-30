package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class a {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;

    public a(Context context) {
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        }
    }

    public static OTGeolocationModel b(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
            return oTGeolocationModel;
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("error in formatting ott data with err = "), 6, "GLDataHandler");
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
        return b(string);
    }

    public final OTGeolocationModel c(String str, int i, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("country", str);
        jSONObject.put("state", str2);
        if (i == 1) {
            z.a(jSONObject, this.a.b().edit(), "OTT_USER_CONSENT_LOCATION");
        } else if (i == 2) {
            z.a(jSONObject, this.a.b().edit(), "OT_DATA_DOWNLOADED_GEO_LOCATION");
        } else if (i == 3) {
            z.a(jSONObject, this.a.b().edit(), "OT_CONSENTED_LOCATION");
        }
        return b(JSONObjectInstrumentation.toString(jSONObject));
    }
}
