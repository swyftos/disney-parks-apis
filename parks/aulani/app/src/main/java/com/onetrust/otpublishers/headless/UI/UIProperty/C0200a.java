package com.onetrust.otpublishers.headless.UI.UIProperty;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0200a {
    public final Context a;

    public C0200a(Context context) {
        this.a = context;
    }

    public static C0202c a(String str, JSONObject jSONObject) {
        C0202c c0202c = new C0202c();
        try {
            if (jSONObject.has(str)) {
                c0202c.g = jSONObject.getString(str);
            }
            return c0202c;
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in parsing button property :"), 6, "OneTrust");
            return c0202c;
        }
    }
}
