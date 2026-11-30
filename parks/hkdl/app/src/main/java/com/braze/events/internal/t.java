package com.braze.events.internal;

import com.braze.managers.y0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t {
    public final y0 a;

    public t(y0 y0Var) {
        Intrinsics.checkNotNullParameter(y0Var, "debugConfig");
        this.a = y0Var;
    }

    public final y0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.areEqual(this.a, ((t) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SdkDebuggerConfigUpdateEvent(debugConfig=" + this.a + ")";
    }
}
