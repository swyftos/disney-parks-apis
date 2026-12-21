package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements IPutIntoJson, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24303b;

    public i(long j10, boolean z10) {
        this.f24302a = j10;
        this.f24303b = z10;
    }

    @Override // com.braze.models.IPutIntoJson
    public final Object forJsonPut() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("config_time", this.f24302a);
        return jSONObject;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return !this.f24303b;
    }
}
