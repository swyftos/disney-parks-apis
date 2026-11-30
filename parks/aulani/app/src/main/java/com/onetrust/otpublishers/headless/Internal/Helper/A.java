package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import com.disney.id.android.core.scalp.IdentitySiteConfigHolder;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class A {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;

    public A(Context context) {
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        }
    }

    public static OTGeolocationModel a(String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            oTGeolocationModel.country = jSONObject.optString(IdentitySiteConfigHolder.COUNTRY);
            oTGeolocationModel.state = jSONObject.optString("state");
            return oTGeolocationModel;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error in formatting ott data with err = "), 6, "GLDataHandler");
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
        jSONObject.put(IdentitySiteConfigHolder.COUNTRY, str);
        jSONObject.put("state", str2);
        if (i == 1) {
            C0157g.a(jSONObject, this.a.b().edit(), "OTT_USER_CONSENT_LOCATION");
        } else if (i == 2) {
            C0157g.a(jSONObject, this.a.b().edit(), "OT_DATA_DOWNLOADED_GEO_LOCATION");
        } else if (i == 3) {
            C0157g.a(jSONObject, this.a.b().edit(), "OT_CONSENTED_LOCATION");
        }
        return a(!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
    }
}
