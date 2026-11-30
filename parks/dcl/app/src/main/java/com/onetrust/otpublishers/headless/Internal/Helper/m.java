package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class m {
    public com.onetrust.otpublishers.headless.Internal.Preferences.d a;

    public m(Context context) {
        this.a = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
    }

    public OTGeolocationModel a(int i) {
        SharedPreferences sharedPreferencesA;
        String str;
        String string = "";
        if (i == 1) {
            sharedPreferencesA = this.a.a();
            str = "OTT_USER_CONSENT_LOCATION";
        } else {
            if (i != 2) {
                if (i == 3) {
                    sharedPreferencesA = this.a.a();
                    str = "OT_CONSENTED_LOCATION";
                }
                return a(string);
            }
            sharedPreferencesA = this.a.a();
            str = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        }
        string = sharedPreferencesA.getString(str, "");
        return a(string);
    }

    public OTGeolocationModel a(int i, String str, String str2) {
        SharedPreferences.Editor editorEdit;
        String string;
        String str3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("country", str);
        jSONObject.put("state", str2);
        if (i == 1) {
            editorEdit = this.a.a().edit();
            string = JSONObjectInstrumentation.toString(jSONObject);
            str3 = "OTT_USER_CONSENT_LOCATION";
        } else {
            if (i != 2) {
                if (i == 3) {
                    editorEdit = this.a.a().edit();
                    string = JSONObjectInstrumentation.toString(jSONObject);
                    str3 = "OT_CONSENTED_LOCATION";
                }
                return a(JSONObjectInstrumentation.toString(jSONObject));
            }
            editorEdit = this.a.a().edit();
            string = JSONObjectInstrumentation.toString(jSONObject);
            str3 = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        }
        editorEdit.putString(str3, string).apply();
        return a(JSONObjectInstrumentation.toString(jSONObject));
    }

    public OTGeolocationModel a(String str) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
            return oTGeolocationModel;
        } catch (JSONException e) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e.getMessage());
            return oTGeolocationModel;
        }
    }
}
