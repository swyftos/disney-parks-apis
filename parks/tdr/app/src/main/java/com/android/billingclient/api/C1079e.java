package com.android.billingclient.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1079e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14087a;

    C1079e(String str) throws JSONException {
        this.f14087a = new JSONObject(str).optString("countryCode");
    }
}
