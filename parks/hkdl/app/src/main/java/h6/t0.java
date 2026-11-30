package h6;

import java.math.RoundingMode;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class t0 implements s0.d {
    protected final int b;
    protected final int c;
    protected final int d;
    protected final int e;
    protected final int f;
    public final int g;
    public final int h;

    public static class a {
        private int a = 250000;
        private int b = 750000;
        private int c = 4;
        private int d = 250000;
        private int e = 50000000;
        private int f = 2;
        private int g = 4;

        public t0 h() {
            return new t0(this);
        }
    }

    protected t0(a aVar) {
        this.b = aVar.a;
        this.c = aVar.b;
        this.d = aVar.c;
        this.e = aVar.d;
        this.f = aVar.e;
        this.g = aVar.f;
        this.h = aVar.g;
    }

    protected static int b(int i, int i2, int i3) {
        return com.google.common.primitives.g.e(((((long) i) * ((long) i2)) * ((long) i3)) / 1000000);
    }

    private static int d(int i) {
        int iB = e7.t.b(i);
        com.google.common.base.p.y(iB != -2147483647);
        return iB;
    }

    @Override // h6.s0.d
    public int a(int i, int i2, int i3, int i4, int i5, int i10, double d) {
        return (((Math.max(i, (int) (((double) c(i, i2, i3, i4, i5, i10)) * d)) + i4) - 1) / i4) * i4;
    }

    protected int c(int i, int i2, int i3, int i4, int i5, int i10) {
        if (i3 == 0) {
            return g(i, i5, i4);
        }
        if (i3 == 1) {
            return e(i2);
        }
        if (i3 == 2) {
            return f(i2, i10);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i) {
        return com.google.common.primitives.g.e((((long) this.f) * ((long) d(i))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    protected int f(int i, int i2) {
        int i3;
        int iD;
        int i4 = this.e;
        if (i != 5) {
            if (i == 8) {
                i3 = this.h;
            }
            if (i2 != -1) {
                iD = lb0.d.b(i2, 8, RoundingMode.CEILING);
            } else {
                iD = d(i);
            }
            return com.google.common.primitives.g.e((((long) i4) * ((long) iD)) / 1000000);
        }
        i3 = this.g;
        i4 *= i3;
        if (i2 != -1) {
            iD = lb0.d.b(i2, 8, RoundingMode.CEILING);
        } else {
            iD = d(i);
        }
        return com.google.common.primitives.g.e((((long) i4) * ((long) iD)) / 1000000);
    }

    protected int g(int i, int i2, int i3) {
        return z5.t0.o(i * this.d, b(this.b, i2, i3), b(this.c, i2, i3));
    }
}
