package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.o f14464a;

    public f(com.braze.requests.o oVar) {
        kotlin.jvm.internal.t.f(oVar, "request");
        this.f14464a = oVar;
        oVar.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.t.a(this.f14464a, ((f) obj).f14464a);
    }

    public final int hashCode() {
        return this.f14464a.hashCode();
    }

    public final String toString() {
        return "DispatchFailedEvent(request=" + this.f14464a + ")";
    }
}
