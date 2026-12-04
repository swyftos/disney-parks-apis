package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.b f14485a;

    public r(com.braze.requests.b bVar) {
        kotlin.jvm.internal.t.f(bVar, "request");
        this.f14485a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && kotlin.jvm.internal.t.a(this.f14485a, ((r) obj).f14485a);
    }

    public final int hashCode() {
        return this.f14485a.hashCode();
    }

    public final String toString() {
        return "RequestDispatchStartedEvent(request=" + this.f14485a + ")";
    }
}
