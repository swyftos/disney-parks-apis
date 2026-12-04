package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.j f14474a;

    public k(com.braze.requests.j jVar) {
        kotlin.jvm.internal.t.f(jVar, "request");
        this.f14474a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && kotlin.jvm.internal.t.a(this.f14474a, ((k) obj).f14474a);
    }

    public final int hashCode() {
        return this.f14474a.hashCode();
    }

    public final String toString() {
        return "FeatureFlagsRequestSuccessEvent(request=" + this.f14474a + ")";
    }
}
