package com.onetrust.otpublishers.headless.Internal.Helper;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class k {
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e a;

    public k(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        this.a = eVar;
    }

    public final void a(JSONObject jSONObject) {
        try {
            if (jSONObject.has(OTVendorListMode.GENERAL)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
                if (jSONObject2.has("objectToLI")) {
                    String string = jSONObject2.getString("objectToLI");
                    OTLogger.a("RejectAllFlow", 4, "Mobile data, reject all type = " + string);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        string = "ObjectToLI";
                    }
                    this.a.b().edit().putString("OT_SDK_REJECT_ALL_TYPE", string).apply();
                }
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error on parsing reject all flag. Error = "), 6, "RejectAllFlow");
        }
    }
}
