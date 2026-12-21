package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.d f23967a;

    public x(com.braze.models.response.d responseError) {
        C4448t.f(responseError, "responseError");
        this.f23967a = responseError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && C4448t.a(this.f23967a, ((x) obj).f23967a);
    }

    public final int hashCode() {
        return this.f23967a.hashCode();
    }

    public final String toString() {
        return "ServerResponseErrorEvent(responseError=" + this.f23967a + ")";
    }
}
