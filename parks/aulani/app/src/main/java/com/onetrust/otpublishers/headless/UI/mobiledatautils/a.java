package com.onetrust.otpublishers.headless.UI.mobiledatautils;

import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public final int a;

    public a(int i) {
        this.a = i;
    }

    public static String a(String str, JSONObject jSONObject) {
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return jSONObject != null ? jSONObject.optString("PcTextColor") : "#E8E8E8";
        }
        return str;
    }

    public final String a(String str, String str2, String str3, String str4) {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            return this.a == 11 ? str4 : str3;
        }
        return str2;
    }
}
