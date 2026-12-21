package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Deprecated
public class SkuDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f23474b;

    public String a() {
        return this.f23474b.optString("productId");
    }

    public String b() {
        return this.f23474b.optString("type");
    }

    public int c() {
        return this.f23474b.optInt("offer_type");
    }

    public String d() {
        return this.f23474b.optString("offer_id");
    }

    public String e() {
        JSONObject jSONObject = this.f23474b;
        String strOptString = jSONObject.optString("offerIdToken");
        return strOptString.isEmpty() ? jSONObject.optString("offer_id_token") : strOptString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuDetails) {
            return TextUtils.equals(this.f23473a, ((SkuDetails) obj).f23473a);
        }
        return false;
    }

    public final String f() {
        return this.f23474b.optString("packageName");
    }

    public String g() {
        return this.f23474b.optString("serializedDocid");
    }

    final String h() {
        return this.f23474b.optString("skuDetailsToken");
    }

    public int hashCode() {
        return this.f23473a.hashCode();
    }

    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f23473a));
    }
}
