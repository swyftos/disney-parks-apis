package com.braze.events.internal;

import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONArray f14473a;

    public i(JSONArray jSONArray) {
        kotlin.jvm.internal.t.f(jSONArray, "featureFlagsData");
        this.f14473a = jSONArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && kotlin.jvm.internal.t.a(this.f14473a, ((i) obj).f14473a);
    }

    public final int hashCode() {
        return this.f14473a.hashCode();
    }

    public final String toString() {
        return "FeatureFlagsReceivedEvent(featureFlagsData=" + this.f14473a + ")";
    }
}
