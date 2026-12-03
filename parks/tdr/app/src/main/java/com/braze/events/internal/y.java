package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.n f14490a;

    public y(com.braze.models.n nVar) {
        kotlin.jvm.internal.t.f(nVar, "session");
        this.f14490a = nVar;
        if (nVar.f14837d) {
            throw new IllegalArgumentException("Session created events cannot be created with already sealed sessions.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.t.a(this.f14490a, ((y) obj).f14490a);
    }

    public final int hashCode() {
        return this.f14490a.hashCode();
    }

    public final String toString() {
        return "SessionCreatedEvent(session=" + this.f14490a + ")";
    }
}
