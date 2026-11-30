package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o {
    public final com.braze.enums.d a;
    public final com.braze.enums.d b;

    public o(com.braze.enums.d dVar, com.braze.enums.d dVar2) {
        Intrinsics.checkNotNullParameter(dVar, "oldNetworkLevel");
        Intrinsics.checkNotNullParameter(dVar2, "newNetworkLevel");
        this.a = dVar;
        this.b = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a == oVar.a && this.b == oVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NetworkLevelChangeEvent(oldNetworkLevel=" + this.a + ", newNetworkLevel=" + this.b + ")";
    }
}
