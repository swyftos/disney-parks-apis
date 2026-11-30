package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jk0 {
    public final int a;
    public final long b;
    public final xz3 c;

    public jk0(int i, long j, Set set) {
        this.a = i;
        this.b = j;
        this.c = xz3.f(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jk0.class == obj.getClass()) {
            jk0 jk0Var = (jk0) obj;
            if (this.a == jk0Var.a && this.b == jk0Var.b && ur3.a(this.c, jk0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), this.c});
    }

    public final String toString() {
        return new lx0(jk0.class.getSimpleName()).a(String.valueOf(this.a), "maxAttempts").a(String.valueOf(this.b), "hedgingDelayNanos").a(this.c, "nonFatalStatusCodes").toString();
    }
}
