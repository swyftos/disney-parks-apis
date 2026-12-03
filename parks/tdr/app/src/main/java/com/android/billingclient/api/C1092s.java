package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1092s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f14208e;

    C1092s(String str) throws JSONException {
        this.f14204a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f14205b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f14206c = strOptString;
        this.f14207d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f14208e = jSONObject.optString("serializedDocid");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1092s) {
            return TextUtils.equals(this.f14204a, ((C1092s) obj).f14204a);
        }
        return false;
    }

    public int hashCode() {
        return this.f14204a.hashCode();
    }

    public String toString() {
        return "UnfetchedProduct{productId='" + this.f14205b + "', productType='" + this.f14206c + "', statusCode=" + this.f14207d + "}";
    }
}
