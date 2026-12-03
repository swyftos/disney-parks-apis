package com.braze.models;

import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o implements IPutIntoJson {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14796b;

    public o(String str) {
        t.f(str, "log");
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        t.f(str, "log");
        this.f14795a = str;
        this.f14796b = jNowInMilliseconds;
    }

    public final String c() {
        return this.f14795a;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonKey() {
        return new JSONObject().put("log", this.f14795a).put("time", this.f14796b);
    }
}
