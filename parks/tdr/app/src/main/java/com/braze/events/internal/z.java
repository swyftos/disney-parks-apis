package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.p f14491a;

    public z(com.braze.models.p pVar) {
        kotlin.jvm.internal.t.f(pVar, "sealedSession");
        this.f14491a = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && kotlin.jvm.internal.t.a(this.f14491a, ((z) obj).f14491a);
    }

    public final int hashCode() {
        return this.f14491a.hashCode();
    }

    public final String toString() {
        return "SessionSealedEvent(sealedSession=" + this.f14491a + ")";
    }
}
