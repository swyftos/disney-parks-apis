package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import org.json.JSONArray;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l implements IPutIntoJson, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f24310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONArray f24311b;

    public l(JSONObject userObject) {
        C4448t.f(userObject, "userObject");
        this.f24310a = userObject;
        this.f24311b = new JSONArray().put(userObject);
    }

    @Override // com.braze.models.IPutIntoJson
    public final Object forJsonPut() {
        JSONArray jsonArrayForJsonPut = this.f24311b;
        C4448t.e(jsonArrayForJsonPut, "jsonArrayForJsonPut");
        return jsonArrayForJsonPut;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.f24310a.length() == 0 || (this.f24310a.length() == 1 && this.f24310a.has("user_id"));
    }
}
