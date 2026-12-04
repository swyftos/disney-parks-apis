package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l implements IPutIntoJson, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f14832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONArray f14833b;

    public l(JSONObject jSONObject) {
        t.f(jSONObject, "userObject");
        this.f14832a = jSONObject;
        this.f14833b = new JSONArray().put(jSONObject);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonKey() {
        JSONArray jSONArray = this.f14833b;
        t.e(jSONArray, "jsonArrayForJsonPut");
        return jSONArray;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.f14832a.length() == 0 || (this.f14832a.length() == 1 && this.f14832a.has("user_id"));
    }
}
