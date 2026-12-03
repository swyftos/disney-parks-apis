package com.braze.events.internal;

import com.braze.managers.d1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f14486a;

    public t(d1 d1Var) {
        kotlin.jvm.internal.t.f(d1Var, "debugConfig");
        this.f14486a = d1Var;
    }

    public final d1 a() {
        return this.f14486a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && kotlin.jvm.internal.t.a(this.f14486a, ((t) obj).f14486a);
    }

    public final int hashCode() {
        return this.f14486a.hashCode();
    }

    public final String toString() {
        return "SdkDebuggerConfigUpdateEvent(debugConfig=" + this.f14486a + ")";
    }
}
