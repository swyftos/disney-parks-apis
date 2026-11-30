package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jv2 extends za4 {
    public final List b;
    public final List c;
    public final ly3 d;

    public jv2(List list, List list2, int i) {
        list = (i & 1) != 0 ? y7.a : list;
        list2 = (i & 2) != 0 ? y7.a : list2;
        ly3 ly3Var = ly3.FRONT;
        vc0.j(list, "rightLenses");
        vc0.j(list2, "leftLenses");
        vc0.j(ly3Var, "cameraFacing");
        this.b = list;
        this.c = list2;
        this.d = ly3Var;
    }

    @Override // com.snap.camerakit.internal.za4
    public final List a() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.za4
    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jv2)) {
            return false;
        }
        jv2 jv2Var = (jv2) obj;
        return vc0.f(this.b, jv2Var.b) && vc0.f(this.c, jv2Var.c) && this.d == jv2Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Idle(rightLenses=" + this.b + ", leftLenses=" + this.c + ", cameraFacing=" + this.d + ')';
    }
}
