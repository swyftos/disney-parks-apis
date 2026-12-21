package com.braze.models.response;

import com.braze.requests.o;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f24328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.communication.d f24329b;

    public f(o originalRequest, com.braze.communication.d connectionResult) {
        C4448t.f(originalRequest, "originalRequest");
        C4448t.f(connectionResult, "connectionResult");
        this.f24328a = originalRequest;
        this.f24329b = connectionResult;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return "An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return C4448t.a(this.f24328a, fVar.f24328a) && C4448t.a("An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.", "An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.") && C4448t.a(this.f24329b, fVar.f24329b);
    }

    public final int hashCode() {
        return this.f24329b.hashCode() + (((this.f24328a.hashCode() * 31) - 525898564) * 31);
    }

    public final String toString() {
        return "NetworkCommunicationFailureResponseError(originalRequest=" + this.f24328a + ", errorMessage=An error occurred during request processing, resulting in no valid response being received. Check the error log for more details., connectionResult=" + this.f24329b + ")";
    }
}
