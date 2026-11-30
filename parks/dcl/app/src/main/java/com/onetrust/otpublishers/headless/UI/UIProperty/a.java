package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public Context a;

    public a(Context context) {
        this.a = context;
    }

    public c a(JSONObject jSONObject, String str) {
        c cVar = new c();
        try {
            if (!jSONObject.has(str)) {
                return cVar;
            }
            cVar.g = jSONObject.getString(str);
            return cVar;
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "Error in parsing button property :" + e.getMessage());
            return cVar;
        }
    }
}
