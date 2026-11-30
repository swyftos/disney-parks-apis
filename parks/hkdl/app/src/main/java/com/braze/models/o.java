package com.braze.models;

import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o implements IPutIntoJson {
    public final String a;
    public final long b;

    public o(String str) {
        Intrinsics.checkNotNullParameter(str, "log");
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        Intrinsics.checkNotNullParameter(str, "log");
        this.a = str;
        this.b = jNowInMilliseconds;
    }

    public final String b() {
        return this.a;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getValue() {
        return new JSONObject().put("log", this.a).put("time", this.b);
    }
}
