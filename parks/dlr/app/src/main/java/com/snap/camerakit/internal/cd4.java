package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cd4 {
    public final Set a;
    public final vz2 b;
    public final vz2 c;

    public cd4(Set set, vz2 vz2Var, vz2 vz2Var2) {
        vc0.j(set, "screenZones");
        vc0.j(vz2Var, "inputSize");
        vc0.j(vz2Var2, "previewSize");
        this.a = set;
        this.b = vz2Var;
        this.c = vz2Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd4)) {
            return false;
        }
        cd4 cd4Var = (cd4) obj;
        return vc0.f(this.a, cd4Var.a) && vc0.f(this.b, cd4Var.b) && vc0.f(this.c, cd4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Result(screenZones=" + this.a + ", inputSize=" + this.b + ", previewSize=" + this.c + ')';
    }
}
