package l6;

import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d0 {
    public static final d0 c;
    public static final d0 d;
    public static final d0 e;
    public static final d0 f;
    public static final d0 g;
    public final long a;
    public final long b;

    static {
        d0 d0Var = new d0(0L, 0L);
        c = d0Var;
        d = new d0(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new d0(Long.MAX_VALUE, 0L);
        f = new d0(0L, Long.MAX_VALUE);
        g = d0Var;
    }

    public d0(long j, long j2) {
        com.google.common.base.s.d(j >= 0);
        com.google.common.base.s.d(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long a(long j, long j2, long j3) {
        long j4 = this.a;
        if (j4 == 0 && this.b == 0) {
            return j;
        }
        long jV1 = q0.v1(j, j4, Long.MIN_VALUE);
        long jC = q0.c(j, this.b, Long.MAX_VALUE);
        boolean z = false;
        boolean z2 = jV1 <= j2 && j2 <= jC;
        if (jV1 <= j3 && j3 <= jC) {
            z = true;
        }
        if (z2 && z) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
            return j3;
        }
        if (!z2) {
            if (z) {
                return j3;
            }
            return jV1;
        }
        return j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d0.class == obj.getClass()) {
            d0 d0Var = (d0) obj;
            if (this.a == d0Var.a && this.b == d0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
