package com.braze.events.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f14444a;

    public a(JSONObject jSONObject) {
        kotlin.jvm.internal.t.f(jSONObject, "bannersData");
        this.f14444a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && kotlin.jvm.internal.t.a(this.f14444a, ((a) obj).f14444a);
    }

    public final int hashCode() {
        return this.f14444a.hashCode();
    }

    public final String toString() {
        return "BannersReceivedEvent(bannersData=" + this.f14444a + ")";
    }
}
