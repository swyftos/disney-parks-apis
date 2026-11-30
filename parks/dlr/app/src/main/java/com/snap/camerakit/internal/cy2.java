package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cy2 {
    public final vc5 a;
    public final Object b;

    public cy2(vc5 vc5Var, Object obj) {
        this.a = vc5Var;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cy2.class == obj.getClass()) {
            cy2 cy2Var = (cy2) obj;
            if (ur3.a(this.a, cy2Var.a) && ur3.a(this.b, cy2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return new lx0(cy2.class.getSimpleName()).a(this.a, "provider").a(this.b, "config").toString();
    }
}
