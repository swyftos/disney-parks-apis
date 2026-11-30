package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class f92 {
    public static final my5 f = new jq();
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public f92(dz1 dz1Var) {
        this.a = dz1Var.a;
        this.b = dz1Var.b;
        this.c = dz1Var.c;
        this.d = dz1Var.d;
        this.e = dz1Var.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f92)) {
            return false;
        }
        f92 f92Var = (f92) obj;
        return this.a == f92Var.a && this.b == f92Var.b && this.c == f92Var.c && this.d == f92Var.d && this.e == f92Var.e;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        return ((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0);
    }
}
