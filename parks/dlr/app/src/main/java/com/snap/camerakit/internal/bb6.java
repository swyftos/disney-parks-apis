package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bb6 extends xh {
    public final ae2 a;

    public bb6() {
        p44 p44Var = on4.a;
        vc0.j(p44Var, "progress");
        this.a = p44Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bb6) && vc0.f(this.a, ((bb6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Loading(progress=" + this.a + ')';
    }
}
