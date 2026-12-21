package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.g f23929a;

    public d0(com.braze.requests.g request) {
        C4448t.f(request, "request");
        this.f23929a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && C4448t.a(this.f23929a, ((d0) obj).f23929a);
    }

    public final int hashCode() {
        return this.f23929a.hashCode();
    }

    public final String toString() {
        return "TriggerDispatchStartedEvent(request=" + this.f23929a + ")";
    }
}
