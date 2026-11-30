package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d {
    public final com.braze.models.response.m a;
    public final com.braze.models.response.m b;

    public d(com.braze.models.response.m mVar, com.braze.models.response.m mVar2) {
        Intrinsics.checkNotNullParameter(mVar, "oldConfig");
        Intrinsics.checkNotNullParameter(mVar2, "newConfig");
        this.a = mVar;
        this.b = mVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.a, dVar.a) && Intrinsics.areEqual(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfigChangeEvent(oldConfig=" + this.a + ", newConfig=" + this.b + ")";
    }
}
