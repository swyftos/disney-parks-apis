package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.enums.e f14481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.enums.e f14482b;

    public o(com.braze.enums.e eVar, com.braze.enums.e eVar2) {
        kotlin.jvm.internal.t.f(eVar, "oldNetworkLevel");
        kotlin.jvm.internal.t.f(eVar2, "newNetworkLevel");
        this.f14481a = eVar;
        this.f14482b = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f14481a == oVar.f14481a && this.f14482b == oVar.f14482b;
    }

    public final int hashCode() {
        return this.f14482b.hashCode() + (this.f14481a.hashCode() * 31);
    }

    public final String toString() {
        return "NetworkLevelChangeEvent(oldNetworkLevel=" + this.f14481a + ", newNetworkLevel=" + this.f14482b + ")";
    }
}
