package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.o f14466a;

    public g(com.braze.requests.o oVar) {
        kotlin.jvm.internal.t.f(oVar, "request");
        this.f14466a = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && kotlin.jvm.internal.t.a(this.f14466a, ((g) obj).f14466a);
    }

    public final int hashCode() {
        return this.f14466a.hashCode();
    }

    public final String toString() {
        return "DispatchSucceededEvent(request=" + this.f14466a + ")";
    }
}
