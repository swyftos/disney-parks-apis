package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.g f14451a;

    public d0(com.braze.requests.g gVar) {
        kotlin.jvm.internal.t.f(gVar, "request");
        this.f14451a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && kotlin.jvm.internal.t.a(this.f14451a, ((d0) obj).f14451a);
    }

    public final int hashCode() {
        return this.f14451a.hashCode();
    }

    public final String toString() {
        return "TriggerDispatchStartedEvent(request=" + this.f14451a + ")";
    }
}
