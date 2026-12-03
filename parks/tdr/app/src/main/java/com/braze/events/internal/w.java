package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.m f14488a;

    public w(com.braze.models.response.m mVar) {
        kotlin.jvm.internal.t.f(mVar, "serverConfig");
        this.f14488a = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && kotlin.jvm.internal.t.a(this.f14488a, ((w) obj).f14488a);
    }

    public final int hashCode() {
        return this.f14488a.hashCode();
    }

    public final String toString() {
        return "ServerConfigReceivedEvent(serverConfig=" + this.f14488a + ")";
    }
}
