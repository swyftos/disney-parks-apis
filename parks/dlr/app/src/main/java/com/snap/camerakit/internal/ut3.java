package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ut3 extends x44 {
    public final tb0 a;
    public final Set b;
    public final Object c;

    public ut3(tb0 tb0Var, Set set, Object obj) {
        vc0.j(tb0Var, "removedId");
        this.a = tb0Var;
        this.b = set;
        this.c = obj;
    }

    @Override // com.snap.camerakit.internal.x44
    public final Set a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut3)) {
            return false;
        }
        ut3 ut3Var = (ut3) obj;
        return vc0.f(this.a, ut3Var.a) && vc0.f(this.b, ut3Var.b) && vc0.f(this.c, ut3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Removed(removedId=" + this.a + ", appliedLayers=" + this.b + ", tag=" + this.c + ')';
    }
}
