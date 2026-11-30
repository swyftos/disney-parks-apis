package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kk0 extends s41 {
    public final gr a;
    public final gr b;
    public final long c;
    public final int d;
    public final int e;
    public final br3 f;
    public final List g;

    public kk0(gr grVar, gr grVar2, long j, int i, int i2, br3 br3Var, List list) {
        vc0.j(br3Var, "rotation");
        vc0.j(list, "faces");
        this.a = grVar;
        this.b = grVar2;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = br3Var;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk0)) {
            return false;
        }
        kk0 kk0Var = (kk0) obj;
        return vc0.f(this.a, kk0Var.a) && vc0.f(this.b, kk0Var.b) && this.c == kk0Var.c && this.d == kk0Var.d && this.e == kk0Var.e && this.f == kk0Var.f && vc0.f(this.g, kk0Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + xn2.a(this.e, xn2.a(this.d, zj1.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "Image(uri=" + this.a + ", thumbnailUri=" + this.b + ", creationDate=" + this.c + ", width=" + this.d + ", height=" + this.e + ", rotation=" + this.f + ", faces=" + this.g + ')';
    }
}
