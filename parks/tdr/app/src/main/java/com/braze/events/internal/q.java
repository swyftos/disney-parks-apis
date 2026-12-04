package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.b f14484a;

    public q(com.braze.requests.b bVar) {
        kotlin.jvm.internal.t.f(bVar, "request");
        this.f14484a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && kotlin.jvm.internal.t.a(this.f14484a, ((q) obj).f14484a);
    }

    public final int hashCode() {
        return this.f14484a.hashCode();
    }

    public final String toString() {
        return "RequestDispatchCompletedEvent(request=" + this.f14484a + ")";
    }
}
