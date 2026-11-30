package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q44 extends pq4 {
    public final ae2 a;

    public q44(ae2 ae2Var) {
        vc0.j(ae2Var, "progress");
        this.a = ae2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q44) && vc0.f(this.a, ((q44) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InProgress(progress=" + this.a + ')';
    }
}
