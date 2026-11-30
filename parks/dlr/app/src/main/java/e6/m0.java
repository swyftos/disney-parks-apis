package e6;

import h6.q0;

/* JADX INFO: loaded from: classes13.dex */
public final class m0 {
    public static final m0 e = new m0(0, 0);
    private static final String f = q0.F0(0);
    private static final String g = q0.F0(1);
    private static final String h = q0.F0(3);
    public final int a;
    public final int b;

    @Deprecated
    public final int c;
    public final float d;

    public m0(int i, int i2) {
        this(i, i2, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (this.a == m0Var.a && this.b == m0Var.b && this.d == m0Var.d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((217 + this.a) * 31) + this.b) * 31) + Float.floatToRawIntBits(this.d);
    }

    public m0(int i, int i2, float f2) {
        this.a = i;
        this.b = i2;
        this.c = 0;
        this.d = f2;
    }
}
