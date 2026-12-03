package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.b f14467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.actions.a f14468b;

    public g0(com.braze.triggers.events.b bVar, com.braze.triggers.actions.a aVar) {
        kotlin.jvm.internal.t.f(bVar, "originalTriggerEvent");
        kotlin.jvm.internal.t.f(aVar, "failedTriggeredAction");
        this.f14467a = bVar;
        this.f14468b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return kotlin.jvm.internal.t.a(this.f14467a, g0Var.f14467a) && kotlin.jvm.internal.t.a(this.f14468b, g0Var.f14468b);
    }

    public final int hashCode() {
        return this.f14468b.hashCode() + (this.f14467a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggeredActionRetryEvent(originalTriggerEvent=" + this.f14467a + ", failedTriggeredAction=" + this.f14468b + ")";
    }
}
