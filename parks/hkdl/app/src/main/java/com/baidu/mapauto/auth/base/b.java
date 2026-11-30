package com.baidu.mapauto.auth.base;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class b {
    public String a;
    public final JSONObject b;

    public b(String str) {
        JSONObject jSONObject;
        this.a = str;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        this.b = jSONObject;
    }
}
