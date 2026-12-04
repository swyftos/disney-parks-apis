package com.braze.communication;

import java.util.Map;
import kotlin.collections.M;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f14264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f14265c;

    public d(int i5, Map map, JSONObject jSONObject) {
        t.f(map, "responseHeaders");
        this.f14263a = i5;
        this.f14264b = map;
        this.f14265c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f14263a == dVar.f14263a && t.a(this.f14264b, dVar.f14264b) && t.a(this.f14265c, dVar.f14265c);
    }

    public final int hashCode() {
        int iHashCode = (this.f14264b.hashCode() + (Integer.hashCode(this.f14263a) * 31)) * 31;
        JSONObject jSONObject = this.f14265c;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "HttpConnectorResult(responseCode=" + this.f14263a + ", responseHeaders=" + this.f14264b + ", jsonResponse=" + this.f14265c + ")";
    }

    public /* synthetic */ d(int i5, Map map, int i6) {
        this(i5, (i6 & 2) != 0 ? M.h() : map, (JSONObject) null);
    }
}
