package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2508s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f23686e;

    C2508s(String str) throws JSONException {
        this.f23682a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f23683b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f23684c = strOptString;
        this.f23685d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f23686e = jSONObject.optString("serializedDocid");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2508s) {
            return TextUtils.equals(this.f23682a, ((C2508s) obj).f23682a);
        }
        return false;
    }

    public int hashCode() {
        return this.f23682a.hashCode();
    }

    public String toString() {
        return "UnfetchedProduct{productId='" + this.f23683b + "', productType='" + this.f23684c + "', statusCode=" + this.f23685d + "}";
    }
}
