package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mf3 extends cq3 {
    public final tb0 b;
    public final List c;
    public final List d;
    public final ly3 e;

    public mf3(tb0 tb0Var, List list, List list2) {
        ly3 ly3Var = ly3.FRONT;
        vc0.j(tb0Var, "lensId");
        vc0.j(ly3Var, "cameraFacing");
        this.b = tb0Var;
        this.c = list;
        this.d = list2;
        this.e = ly3Var;
    }

    @Override // com.snap.camerakit.internal.za4
    public final List a() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.za4
    public final List b() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.cq3
    public final tb0 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf3)) {
            return false;
        }
        mf3 mf3Var = (mf3) obj;
        return vc0.f(this.b, mf3Var.b) && vc0.f(this.c, mf3Var.c) && vc0.f(this.d, mf3Var.d) && this.e == mf3Var.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (this.b.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "First(lensId=" + this.b + ", rightLenses=" + this.c + ", leftLenses=" + this.d + ", cameraFacing=" + this.e + ')';
    }
}
