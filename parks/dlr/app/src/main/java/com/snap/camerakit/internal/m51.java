package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m51 extends pz1 {
    public final tb0 a;
    public final gr b;
    public final gr c;
    public final int d;
    public final int e;
    public final br3 f;
    public final List g;

    public m51(tb0 tb0Var, gr grVar, gr grVar2, int i, int i2, br3 br3Var, List list) {
        vc0.j(br3Var, "rotation");
        vc0.j(list, "faces");
        this.a = tb0Var;
        this.b = grVar;
        this.c = grVar2;
        this.d = i;
        this.e = i2;
        this.f = br3Var;
        this.g = list;
    }

    @Override // com.snap.camerakit.internal.pz1
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m51)) {
            return false;
        }
        m51 m51Var = (m51) obj;
        return vc0.f(this.a, m51Var.a) && vc0.f(this.b, m51Var.b) && vc0.f(this.c, m51Var.c) && this.d == m51Var.d && this.e == m51Var.e && this.f == m51Var.f && vc0.f(this.g, m51Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + xn2.a(this.e, xn2.a(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "Image(id=" + this.a + ", uri=" + this.b + ", thumbnailUri=" + this.c + ", width=" + this.d + ", height=" + this.e + ", rotation=" + this.f + ", faces=" + this.g + ')';
    }
}
