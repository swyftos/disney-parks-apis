package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.b f23945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.actions.a f23946b;

    public g0(com.braze.triggers.events.b originalTriggerEvent, com.braze.triggers.actions.a failedTriggeredAction) {
        C4448t.f(originalTriggerEvent, "originalTriggerEvent");
        C4448t.f(failedTriggeredAction, "failedTriggeredAction");
        this.f23945a = originalTriggerEvent;
        this.f23946b = failedTriggeredAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return C4448t.a(this.f23945a, g0Var.f23945a) && C4448t.a(this.f23946b, g0Var.f23946b);
    }

    public final int hashCode() {
        return this.f23946b.hashCode() + (this.f23945a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggeredActionRetryEvent(originalTriggerEvent=" + this.f23945a + ", failedTriggeredAction=" + this.f23946b + ")";
    }
}
