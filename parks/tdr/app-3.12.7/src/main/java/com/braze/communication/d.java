package com.braze.communication;

import java.util.Map;
import org.json.JSONObject;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f23742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f23743c;

    public d(int i10, Map responseHeaders, JSONObject jSONObject) {
        C4448t.f(responseHeaders, "responseHeaders");
        this.f23741a = i10;
        this.f23742b = responseHeaders;
        this.f23743c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f23741a == dVar.f23741a && C4448t.a(this.f23742b, dVar.f23742b) && C4448t.a(this.f23743c, dVar.f23743c);
    }

    public final int hashCode() {
        int iHashCode = (this.f23742b.hashCode() + (Integer.hashCode(this.f23741a) * 31)) * 31;
        JSONObject jSONObject = this.f23743c;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "HttpConnectorResult(responseCode=" + this.f23741a + ", responseHeaders=" + this.f23742b + ", jsonResponse=" + this.f23743c + ")";
    }

    public /* synthetic */ d(int i10, Map map, int i11) {
        this(i10, (i11 & 2) != 0 ? M.h() : map, (JSONObject) null);
    }
}
