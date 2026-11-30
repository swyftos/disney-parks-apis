package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c90 extends cj0 {
    public final gr a;
    public final int b;
    public final int c;
    public final br3 d;
    public final List e;

    public c90(gr grVar, int i, int i2, br3 br3Var, List list) {
        vc0.j(br3Var, "rotation");
        vc0.j(list, "faces");
        this.a = grVar;
        this.b = i;
        this.c = i2;
        this.d = br3Var;
        this.e = list;
    }

    @Override // com.snap.camerakit.internal.cj0
    public final br3 a() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.cj0
    public final gr b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c90)) {
            return false;
        }
        c90 c90Var = (c90) obj;
        return vc0.f(this.a, c90Var.a) && this.b == c90Var.b && this.c == c90Var.c && this.d == c90Var.d && vc0.f(this.e, c90Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + xn2.a(this.c, xn2.a(this.b, this.a.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "WithFace(uri=" + this.a + ", height=" + this.b + ", width=" + this.c + ", rotation=" + this.d + ", faces=" + this.e + ')';
    }
}
