package com.braze.models.response;

import com.braze.requests.o;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f14850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.communication.d f14851b;

    public f(o oVar, com.braze.communication.d dVar) {
        t.f(oVar, "originalRequest");
        t.f(dVar, "connectionResult");
        this.f14850a = oVar;
        this.f14851b = dVar;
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
        return t.a(this.f14850a, fVar.f14850a) && t.a("An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.", "An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.") && t.a(this.f14851b, fVar.f14851b);
    }

    public final int hashCode() {
        return this.f14851b.hashCode() + (((this.f14850a.hashCode() * 31) - 525898564) * 31);
    }

    public final String toString() {
        return "NetworkCommunicationFailureResponseError(originalRequest=" + this.f14850a + ", errorMessage=An error occurred during request processing, resulting in no valid response being received. Check the error log for more details., connectionResult=" + this.f14851b + ")";
    }
}
