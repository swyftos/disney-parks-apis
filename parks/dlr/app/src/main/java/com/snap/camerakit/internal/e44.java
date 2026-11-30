package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e44 {
    public final bt3 a;
    public final lg2 b;

    public e44(bt3 bt3Var, lg2 lg2Var) {
        this.a = (bt3) gt0.a(bt3Var, "state is null");
        this.b = (lg2) gt0.a(lg2Var, "status is null");
    }

    public static e44 a(bt3 bt3Var) {
        if (bt3Var != bt3.TRANSIENT_FAILURE) {
            return new e44(bt3Var, lg2.e);
        }
        throw new IllegalArgumentException("state is TRANSIENT_ERROR. Use forError() instead");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e44)) {
            return false;
        }
        e44 e44Var = (e44) obj;
        return this.a.equals(e44Var.a) && this.b.equals(e44Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    public final String toString() {
        if (this.b.f()) {
            return this.a.toString();
        }
        return this.a + "(" + this.b + ")";
    }
}
