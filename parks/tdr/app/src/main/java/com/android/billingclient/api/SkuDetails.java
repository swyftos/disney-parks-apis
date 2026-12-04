package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Deprecated
public class SkuDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f13996b;

    public String a() {
        return this.f13996b.optString("productId");
    }

    public String b() {
        return this.f13996b.optString("type");
    }

    public int c() {
        return this.f13996b.optInt("offer_type");
    }

    public String d() {
        return this.f13996b.optString("offer_id");
    }

    public String e() {
        JSONObject jSONObject = this.f13996b;
        String strOptString = jSONObject.optString("offerIdToken");
        return strOptString.isEmpty() ? jSONObject.optString("offer_id_token") : strOptString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuDetails) {
            return TextUtils.equals(this.f13995a, ((SkuDetails) obj).f13995a);
        }
        return false;
    }

    public final String f() {
        return this.f13996b.optString("packageName");
    }

    public String g() {
        return this.f13996b.optString("serializedDocid");
    }

    final String h() {
        return this.f13996b.optString("skuDetailsToken");
    }

    public int hashCode() {
        return this.f13995a.hashCode();
    }

    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f13995a));
    }
}
