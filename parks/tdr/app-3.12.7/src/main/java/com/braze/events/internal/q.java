package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.b f23962a;

    public q(com.braze.requests.b request) {
        C4448t.f(request, "request");
        this.f23962a = request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && C4448t.a(this.f23962a, ((q) obj).f23962a);
    }

    public final int hashCode() {
        return this.f23962a.hashCode();
    }

    public final String toString() {
        return "RequestDispatchCompletedEvent(request=" + this.f23962a + ")";
    }
}
