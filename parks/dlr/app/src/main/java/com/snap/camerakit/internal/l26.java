package com.snap.camerakit.internal;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class l26 extends ia0 {
    public static final Logger b = Logger.getLogger(l26.class.getName());
    public static final boolean c = ca2.e;
    public h a;

    public static int A(int i, long j) {
        return h(j) + P(i);
    }

    public static int C(int i) {
        return P(i) + 4;
    }

    public static int D(int i, int i2) {
        return Q(i2) + P(i);
    }

    public static int G(int i) {
        return P(i) + 8;
    }

    public static int J(int i) {
        return P(i) + 4;
    }

    public static int L(int i) {
        return P(i) + 4;
    }

    public static int N(int i) {
        return P(i) + 8;
    }

    public static int P(int i) {
        return Q(i << 3);
    }

    public static int Q(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int R(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static int b(int i) {
        return P(i) + 1;
    }

    public static int c(int i, int i2) {
        return y(i2) + P(i);
    }

    public static int d(int i, long j) {
        return h(j) + P(i);
    }

    public static int e(int i, t40 t40Var, f32 f32Var) {
        return t40Var.a(f32Var) + (P(i) * 2);
    }

    public static int f(int i, cy3 cy3Var) {
        return i(cy3Var) + P(i);
    }

    public static int g(int i, String str) {
        return j(str) + P(i);
    }

    public static int h(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int i(cy3 cy3Var) {
        int size = cy3Var.size();
        return Q(size) + size;
    }

    public static int j(String str) {
        int length;
        try {
            length = pk2.c(str);
        } catch (o02 unused) {
            length = str.getBytes(bh5.a).length;
        }
        return Q(length) + length;
    }

    public static int p(int i) {
        return P(i) + 8;
    }

    public static int q(int i, int i2) {
        return P(i) + (i2 >= 0 ? Q(i2) : 10);
    }

    public static int r(int i, long j) {
        return h(s(j)) + P(i);
    }

    public static long s(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int y(int i) {
        if (i >= 0) {
            return Q(i);
        }
        return 10;
    }

    public static int z(int i, int i2) {
        return Q(R(i2)) + P(i);
    }

    public abstract void B(long j);

    public abstract void E(int i, long j);

    public abstract void F(long j);

    public abstract void H(int i, int i2);

    public abstract void I(int i, long j);

    public abstract void K(int i, int i2);

    public abstract void M(int i, int i2);

    public abstract void O(int i, int i2);

    public abstract void S(int i);

    public abstract void T(int i);

    public abstract void U(int i);

    public abstract void k(byte b2);

    public abstract void l(int i, boolean z);

    public abstract void m(t40 t40Var);

    public final void n(String str, o02 o02Var) throws pi5 {
        b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) o02Var);
        byte[] bytes = str.getBytes(bh5.a);
        try {
            U(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new pi5(e);
        }
    }

    public abstract void o(byte[] bArr, int i);

    public abstract void t(int i, t40 t40Var, f32 f32Var);

    public abstract void u(int i, cy3 cy3Var);

    public abstract void v(int i, String str);

    public abstract void w(cy3 cy3Var);

    public abstract void x(String str);
}
