package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g0 {
    public final com.braze.triggers.events.b a;
    public final com.braze.triggers.actions.a b;

    public g0(com.braze.triggers.events.b bVar, com.braze.triggers.actions.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "originalTriggerEvent");
        Intrinsics.checkNotNullParameter(aVar, "failedTriggeredAction");
        this.a = bVar;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual(this.a, g0Var.a) && Intrinsics.areEqual(this.b, g0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggeredActionRetryEvent(originalTriggerEvent=" + this.a + ", failedTriggeredAction=" + this.b + ")";
    }
}
