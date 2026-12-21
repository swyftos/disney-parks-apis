package com.braze.models;

import com.braze.support.DateTimeUtils;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24274b;

    public o(String log) {
        C4448t.f(log, "log");
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        C4448t.f(log, "log");
        this.f24273a = log;
        this.f24274b = jNowInMilliseconds;
    }

    public final String c() {
        return this.f24273a;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getValue() {
        return new JSONObject().put("log", this.f24273a).put("time", this.f24274b);
    }
}
