package com.braze.models.response;

import org.json.JSONArray;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONArray f24325d;

    public c(JSONObject jsonObject) {
        C4448t.f(jsonObject, "jsonObject");
        this.f24322a = jsonObject.optLong("last_card_updated_at", -1L);
        this.f24323b = jsonObject.optLong("last_full_sync_at", -1L);
        this.f24324c = jsonObject.optBoolean("full_sync", false);
        this.f24325d = jsonObject.optJSONArray("cards");
    }

    public c(String serializedCardJson) {
        C4448t.f(serializedCardJson, "serializedCardJson");
        this.f24324c = false;
        this.f24322a = -1L;
        this.f24323b = -1L;
        this.f24325d = new JSONArray().put(new JSONObject(serializedCardJson));
    }
}
