package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gz4 {
    public final String a;
    public final hp4 b;

    public gz4(String str, hp4 hp4Var) {
        this.a = str;
        this.b = hp4Var;
        if (rn.l(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz4)) {
            return false;
        }
        gz4 gz4Var = (gz4) obj;
        return vc0.f(this.a, gz4Var.a) && this.b == gz4Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Validation(value='" + this.a + "', source=" + this.b + ')';
    }
}
