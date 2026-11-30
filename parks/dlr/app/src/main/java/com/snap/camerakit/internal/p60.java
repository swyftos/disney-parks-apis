package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p60 {
    public final xm0 a;

    public final boolean equals(Object obj) {
        return (obj instanceof p60) && vc0.f(this.a, ((p60) obj).a);
    }

    public final int hashCode() {
        xm0 xm0Var = this.a;
        if (xm0Var == null) {
            return 0;
        }
        return xm0Var.hashCode();
    }

    public final String toString() {
        return "SinglePayload(payload=" + this.a + ')';
    }
}
