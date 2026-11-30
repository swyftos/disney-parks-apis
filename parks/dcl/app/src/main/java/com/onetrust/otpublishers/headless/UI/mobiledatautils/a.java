package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public int a;

    public a(int i) {
        this.a = i;
    }

    public int a(String str) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return 2;
        }
        return Integer.parseInt(str);
    }

    public String a(String str, String str2, String str3, String str4) {
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return str;
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            return this.a == 11 ? str4 : str3;
        }
        return str2;
    }

    public String a(String str, String str2, JSONObject jSONObject) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            return jSONObject != null ? jSONObject.optString(str2) : "#E8E8E8";
        }
        return str;
    }
}
