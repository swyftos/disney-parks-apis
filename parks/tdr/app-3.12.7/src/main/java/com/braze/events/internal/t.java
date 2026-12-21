package com.braze.events.internal;

import com.braze.managers.d1;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f23964a;

    public t(d1 debugConfig) {
        C4448t.f(debugConfig, "debugConfig");
        this.f23964a = debugConfig;
    }

    public final d1 a() {
        return this.f23964a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && C4448t.a(this.f23964a, ((t) obj).f23964a);
    }

    public final int hashCode() {
        return this.f23964a.hashCode();
    }

    public final String toString() {
        return "SdkDebuggerConfigUpdateEvent(debugConfig=" + this.f23964a + ")";
    }
}
