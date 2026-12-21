package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.n f23968a;

    public y(com.braze.models.n session) {
        C4448t.f(session, "session");
        this.f23968a = session;
        if (session.f24315d) {
            throw new IllegalArgumentException("Session created events cannot be created with already sealed sessions.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && C4448t.a(this.f23968a, ((y) obj).f23968a);
    }

    public final int hashCode() {
        return this.f23968a.hashCode();
    }

    public final String toString() {
        return "SessionCreatedEvent(session=" + this.f23968a + ")";
    }
}
