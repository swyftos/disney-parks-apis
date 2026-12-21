package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.requests.o f23942a;

    public f(com.braze.requests.o request) {
        C4448t.f(request, "request");
        this.f23942a = request;
        request.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && C4448t.a(this.f23942a, ((f) obj).f23942a);
    }

    public final int hashCode() {
        return this.f23942a.hashCode();
    }

    public final String toString() {
        return "DispatchFailedEvent(request=" + this.f23942a + ")";
    }
}
