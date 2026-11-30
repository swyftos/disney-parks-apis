package com.onetrust.otpublishers.headless.UI.UIProperty;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class g {
    public String a(int i, String str, String str2) {
        if (i == 11) {
            return com.onetrust.otpublishers.headless.Internal.b.c(str2) ? "" : str2;
        }
        return com.onetrust.otpublishers.headless.Internal.b.c(str) ? "" : str;
    }

    public JSONObject a(JSONObject jSONObject, String str, String str2) {
        if (!jSONObject.has(str)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        if (jSONObject2.has(str2)) {
            return jSONObject2.getJSONObject(str2);
        }
        return null;
    }
}
