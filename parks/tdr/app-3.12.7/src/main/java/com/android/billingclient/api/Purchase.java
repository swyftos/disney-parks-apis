package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Purchase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f23469c;

    public Purchase(String str, String str2) throws JSONException {
        this.f23467a = str;
        this.f23468b = str2;
        this.f23469c = new JSONObject(str);
    }

    private final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f23469c;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i10));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    public String a() {
        return this.f23467a;
    }

    public List<String> b() {
        return h();
    }

    public int c() {
        return this.f23469c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public long d() {
        return this.f23469c.optLong("purchaseTime");
    }

    public String e() {
        JSONObject jSONObject = this.f23469c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        return TextUtils.equals(this.f23467a, purchase.a()) && TextUtils.equals(this.f23468b, purchase.f());
    }

    public String f() {
        return this.f23468b;
    }

    public boolean g() {
        return this.f23469c.optBoolean("acknowledged", true);
    }

    public int hashCode() {
        return this.f23467a.hashCode();
    }

    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f23467a));
    }
}
