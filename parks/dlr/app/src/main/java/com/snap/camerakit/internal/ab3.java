package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ab3 {
    public final v41 a;
    public final jg1 b;
    public final rp3 c;
    public final zl3 d;

    public ab3(rp3 rp3Var, jg1 jg1Var, v41 v41Var, zl3 zl3Var) {
        this.c = (rp3) gt0.a(rp3Var, "method");
        this.b = (jg1) gt0.a(jg1Var, "headers");
        this.a = (v41) gt0.a(v41Var, "callOptions");
        this.d = (zl3) gt0.a(zl3Var, "pickDetailsConsumer");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ab3.class == obj.getClass()) {
            ab3 ab3Var = (ab3) obj;
            if (ur3.a(this.a, ab3Var.a) && ur3.a(this.b, ab3Var.b) && ur3.a(this.c, ab3Var.c) && ur3.a(this.d, ab3Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        return "[method=" + this.c + " headers=" + this.b + " callOptions=" + this.a + "]";
    }
}
