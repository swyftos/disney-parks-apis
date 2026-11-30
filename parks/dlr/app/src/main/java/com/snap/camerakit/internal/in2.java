package com.snap.camerakit.internal;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class in2 {
    public static final in2 c;
    public final long a;
    public final long b;

    static {
        in2 in2Var = new in2(0L, 0L);
        new in2(LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE);
        new in2(LongCompanionObject.MAX_VALUE, 0L);
        new in2(0L, LongCompanionObject.MAX_VALUE);
        c = in2Var;
    }

    public in2(long j, long j2) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j2 < 0) {
            throw new IllegalArgumentException();
        }
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && in2.class == obj.getClass()) {
            in2 in2Var = (in2) obj;
            if (this.a == in2Var.a && this.b == in2Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
