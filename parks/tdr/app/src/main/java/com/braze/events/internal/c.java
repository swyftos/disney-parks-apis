package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.a f14447a;

    public c(com.braze.requests.a aVar) {
        kotlin.jvm.internal.t.f(aVar, "request");
        this.f14447a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.t.a(this.f14447a, ((c) obj).f14447a);
    }

    public final int hashCode() {
        return this.f14447a.hashCode();
    }

    public final String toString() {
        return "BannersRequestSuccessEvent(request=" + this.f14447a + ")";
    }
}
