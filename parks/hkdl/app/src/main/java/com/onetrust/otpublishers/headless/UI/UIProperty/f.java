package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class f {
    public final Context a;

    public f(Context context) {
        this.a = context;
    }

    public static h a(String str, JSONObject jSONObject) {
        h hVar = new h();
        try {
            if (!jSONObject.has(str)) {
                return hVar;
            }
            hVar.g = jSONObject.getString(str);
            return hVar;
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return hVar;
        }
    }
}
