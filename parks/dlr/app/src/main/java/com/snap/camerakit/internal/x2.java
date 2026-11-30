package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x2 extends cn {
    public final tb0 a;

    public x2(tb0 tb0Var) {
        this.a = tb0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x2) && vc0.f(this.a, ((x2) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "Restore(id=" + this.a + ')';
    }
}
