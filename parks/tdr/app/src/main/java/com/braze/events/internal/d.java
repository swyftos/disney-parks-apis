package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.m f14449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.models.response.m f14450b;

    public d(com.braze.models.response.m mVar, com.braze.models.response.m mVar2) {
        kotlin.jvm.internal.t.f(mVar, "oldConfig");
        kotlin.jvm.internal.t.f(mVar2, "newConfig");
        this.f14449a = mVar;
        this.f14450b = mVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.t.a(this.f14449a, dVar.f14449a) && kotlin.jvm.internal.t.a(this.f14450b, dVar.f14450b);
    }

    public final int hashCode() {
        return this.f14450b.hashCode() + (this.f14449a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfigChangeEvent(oldConfig=" + this.f14449a + ", newConfig=" + this.f14450b + ")";
    }
}
