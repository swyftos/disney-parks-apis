package com.braze.models.response;

import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONArray f14847d;

    public c(JSONObject jSONObject) {
        t.f(jSONObject, "jsonObject");
        this.f14844a = jSONObject.optLong("last_card_updated_at", -1L);
        this.f14845b = jSONObject.optLong("last_full_sync_at", -1L);
        this.f14846c = jSONObject.optBoolean("full_sync", false);
        this.f14847d = jSONObject.optJSONArray("cards");
    }

    public c(String str) {
        t.f(str, "serializedCardJson");
        this.f14846c = false;
        this.f14844a = -1L;
        this.f14845b = -1L;
        this.f14847d = new JSONArray().put(new JSONObject(str));
    }
}
