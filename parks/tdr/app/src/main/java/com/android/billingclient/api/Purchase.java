package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Purchase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f13991c;

    public Purchase(String str, String str2) throws JSONException {
        this.f13989a = str;
        this.f13990b = str2;
        this.f13991c = new JSONObject(str);
    }

    private final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f13991c;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i5));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    public String a() {
        return this.f13989a;
    }

    public List<String> b() {
        return h();
    }

    public int c() {
        return this.f13991c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public long d() {
        return this.f13991c.optLong("purchaseTime");
    }

    public String e() {
        JSONObject jSONObject = this.f13991c;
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
        return TextUtils.equals(this.f13989a, purchase.a()) && TextUtils.equals(this.f13990b, purchase.f());
    }

    public String f() {
        return this.f13990b;
    }

    public boolean g() {
        return this.f13991c.optBoolean("acknowledged", true);
    }

    public int hashCode() {
        return this.f13989a.hashCode();
    }

    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f13989a));
    }
}
