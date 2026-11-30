package com.onetrust.otpublishers.headless.Internal.Preferences;

import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f {
    public static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Exception thrown while constructing ott data, err : "), 3, "OTSharedPreferenceHelper");
        }
    }
}
