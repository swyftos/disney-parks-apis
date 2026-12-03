package com.android.billingclient.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14124a;

    C1084j(String str) throws JSONException {
        this.f14124a = new JSONObject(str).optString("externalTransactionToken");
    }
}
