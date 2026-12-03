package com.braze.events.internal;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14472a;

    public h0(List list) {
        kotlin.jvm.internal.t.f(list, "triggeredActions");
        this.f14472a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && kotlin.jvm.internal.t.a(this.f14472a, ((h0) obj).f14472a);
    }

    public final int hashCode() {
        return this.f14472a.hashCode();
    }

    public final String toString() {
        return "TriggeredActionsReceivedEvent(triggeredActions=" + this.f14472a + ")";
    }
}
