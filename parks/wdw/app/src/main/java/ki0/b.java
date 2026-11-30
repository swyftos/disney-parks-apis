package ki0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi0.b {
    public static void h(bi0.a aVar, long j) {
        aVar.i(1, j, 0L);
    }

    public static void i(bi0.a aVar, long j) {
        aVar.i(0, j, 0L);
    }

    public static void j(bi0.a aVar, int i) {
        aVar.l(6, i, 0);
    }

    public static void k(bi0.a aVar, int i) {
        aVar.l(5, i, 0);
    }

    public static void l(bi0.a aVar, int i) {
        aVar.l(4, i, 0);
    }

    public static void m(bi0.a aVar, int i) {
        aVar.l(7, i, 0);
    }

    public static void n(bi0.a aVar, long j) {
        aVar.i(3, j, 0L);
    }

    public static int r(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public static int s(bi0.a aVar) {
        return aVar.p();
    }

    public static void v(bi0.a aVar) {
        aVar.H(9);
    }

    public b f(int i, ByteBuffer byteBuffer) {
        g(i, byteBuffer);
        return this;
    }

    public void g(int i, ByteBuffer byteBuffer) {
        this.a = i;
        this.b = byteBuffer;
        int i2 = i - byteBuffer.getInt(i);
        this.c = i2;
        this.d = this.b.getShort(i2);
    }

    public long o() {
        int iB = b(6);
        if (iB != 0) {
            return this.b.getLong(iB + this.a);
        }
        return 0L;
    }

    public long p() {
        int iB = b(4);
        if (iB != 0) {
            return this.b.getLong(iB + this.a);
        }
        return 0L;
    }

    public String q() {
        int iB = b(16);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public String t() {
        int iB = b(14);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public String u() {
        int iB = b(12);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public c w(int i) {
        return x(new c(), i);
    }

    public c x(c cVar, int i) {
        int iB = b(18);
        if (iB != 0) {
            return cVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int y() {
        int iB = b(18);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public long z() {
        int iB = b(10);
        if (iB != 0) {
            return this.b.getLong(iB + this.a);
        }
        return 0L;
    }
}
