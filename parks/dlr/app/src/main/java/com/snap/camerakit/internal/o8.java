package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o8 {
    public static final /* synthetic */ boolean c = true;
    public final lg2 a;
    public final Object b;

    public o8(Object obj) {
        this.b = obj;
        this.a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o8.class == obj.getClass()) {
            o8 o8Var = (o8) obj;
            if (ur3.a(this.a, o8Var.a) && ur3.a(this.b, o8Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        if (this.b != null) {
            return new lx0(o8.class.getSimpleName()).a(this.b, "config").toString();
        }
        if (c || this.a != null) {
            return new lx0(o8.class.getSimpleName()).a(this.a, "error").toString();
        }
        throw new AssertionError();
    }

    public o8(lg2 lg2Var) {
        this.b = null;
        this.a = (lg2) gt0.a(lg2Var, "status");
        gt0.e(lg2Var, "cannot use OK status: %s", !lg2Var.f());
    }
}
