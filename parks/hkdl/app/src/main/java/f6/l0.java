package f6;

import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l0 {
    public static final l0 c;
    public static final l0 d;
    public static final l0 e;
    public static final l0 f;
    public static final l0 g;
    public final long a;
    public final long b;

    static {
        l0 l0Var = new l0(0L, 0L);
        c = l0Var;
        d = new l0(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new l0(Long.MAX_VALUE, 0L);
        f = new l0(0L, Long.MAX_VALUE);
        g = l0Var;
    }

    public l0(long j, long j2) {
        com.google.common.base.p.d(j >= 0);
        com.google.common.base.p.d(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long a(long j, long j2, long j3) {
        long j4 = this.a;
        if (j4 == 0 && this.b == 0) {
            return j;
        }
        long jY1 = t0.y1(j, j4, Long.MIN_VALUE);
        long jC = t0.c(j, this.b, Long.MAX_VALUE);
        boolean z = false;
        boolean z2 = jY1 <= j2 && j2 <= jC;
        if (jY1 <= j3 && j3 <= jC) {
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
            return jY1;
        }
        return j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l0.class == obj.getClass()) {
            l0 l0Var = (l0) obj;
            if (this.a == l0Var.a && this.b == l0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
