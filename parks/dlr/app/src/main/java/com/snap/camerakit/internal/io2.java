package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class io2 {
    public static final io2 c;
    public final s50 a;
    public final Object b;

    static {
        new io2(s50.NONE, d30.a);
        c = new io2(s50.MIXED_FACING, cq4.b);
    }

    public io2(s50 s50Var, Set set) {
        vc0.j(s50Var, "cameraContext");
        vc0.j(set, "applicableContexts");
        this.a = s50Var;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io2)) {
            return false;
        }
        io2 io2Var = (io2) obj;
        return this.a == io2Var.a && vc0.f(this.b, io2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LensContext(cameraContext=" + this.a + ", applicableContexts=" + this.b + ')';
    }
}
