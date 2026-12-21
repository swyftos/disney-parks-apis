package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.p f23969a;

    public z(com.braze.models.p sealedSession) {
        C4448t.f(sealedSession, "sealedSession");
        this.f23969a = sealedSession;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && C4448t.a(this.f23969a, ((z) obj).f23969a);
    }

    public final int hashCode() {
        return this.f23969a.hashCode();
    }

    public final String toString() {
        return "SessionSealedEvent(sealedSession=" + this.f23969a + ")";
    }
}
