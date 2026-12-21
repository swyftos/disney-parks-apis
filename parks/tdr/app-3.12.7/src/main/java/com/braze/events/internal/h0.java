package com.braze.events.internal;

import java.util.List;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f23950a;

    public h0(List triggeredActions) {
        C4448t.f(triggeredActions, "triggeredActions");
        this.f23950a = triggeredActions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && C4448t.a(this.f23950a, ((h0) obj).f23950a);
    }

    public final int hashCode() {
        return this.f23950a.hashCode();
    }

    public final String toString() {
        return "TriggeredActionsReceivedEvent(triggeredActions=" + this.f23950a + ")";
    }
}
