package h6;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e0 {
    public static final e0 c = new e0(-1, -1);
    public static final e0 d = new e0(0, 0);
    private static final String e = q0.F0(0);
    private static final String f = q0.F0(1);
    private final int a;
    private final int b;

    public e0(int i, int i2) {
        com.google.common.base.s.d((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.a == e0Var.a && this.b == e0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.b;
        int i2 = this.a;
        return ((i2 >>> 16) | (i2 << 16)) ^ i;
    }

    public String toString() {
        return this.a + "x" + this.b;
    }
}
