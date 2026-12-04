package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.d f14489a;

    public x(com.braze.models.response.d dVar) {
        kotlin.jvm.internal.t.f(dVar, "responseError");
        this.f14489a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && kotlin.jvm.internal.t.a(this.f14489a, ((x) obj).f14489a);
    }

    public final int hashCode() {
        return this.f14489a.hashCode();
    }

    public final String toString() {
        return "ServerResponseErrorEvent(responseError=" + this.f14489a + ")";
    }
}
