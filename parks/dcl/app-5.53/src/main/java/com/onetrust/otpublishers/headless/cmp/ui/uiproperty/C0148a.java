package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.uiproperty.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class C0148a {
    public final Context a;

    public C0148a(Context context) {
        this.a = context;
    }

    public static C0150c a(String str, JSONObject jSONObject) {
        C0150c c0150c = new C0150c();
        try {
            if (!jSONObject.has(str)) {
                return c0150c;
            }
            c0150c.g = jSONObject.getString(str);
            return c0150c;
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return c0150c;
        }
    }
}
