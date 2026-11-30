package ji0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi0.b {
    public static int A(bi0.a aVar) {
        return aVar.p();
    }

    public static void K(bi0.a aVar) {
        aVar.H(8);
    }

    public static void h(bi0.a aVar, int i) {
        aVar.l(5, i, 0);
    }

    public static void i(bi0.a aVar, int i) {
        aVar.l(3, i, 0);
    }

    public static void j(bi0.a aVar, int i) {
        aVar.l(2, i, 0);
    }

    public static void k(bi0.a aVar, int i) {
        aVar.l(4, i, 0);
    }

    public static void l(bi0.a aVar, int i) {
        aVar.l(7, i, 0);
    }

    public static void m(bi0.a aVar, int i) {
        aVar.l(1, i, 0);
    }

    public static void n(bi0.a aVar, int i) {
        aVar.l(0, i, 0);
    }

    public static int r(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public static int s(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public static int t(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public static int u(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public static int v(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public static int w(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public ki0.b B(int i) {
        return C(new ki0.b(), i);
    }

    public ki0.b C(ki0.b bVar, int i) {
        int iB = b(12);
        if (iB != 0) {
            return bVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int D() {
        int iB = b(12);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public li0.b E(int i) {
        return F(new li0.b(), i);
    }

    public li0.b F(li0.b bVar, int i) {
        int iB = b(18);
        if (iB != 0) {
            return bVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int G() {
        int iB = b(18);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public f H(int i) {
        return I(new f(), i);
    }

    public f I(f fVar, int i) {
        int iB = b(6);
        if (iB != 0) {
            return fVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int J() {
        int iB = b(6);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public g L(int i) {
        return M(new g(), i);
    }

    public g M(g gVar, int i) {
        int iB = b(4);
        if (iB != 0) {
            return gVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int N() {
        int iB = b(4);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public d f(int i, ByteBuffer byteBuffer) {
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

    public b o(int i) {
        return p(new b(), i);
    }

    public b p(b bVar, int i) {
        int iB = b(10);
        if (iB != 0) {
            return bVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int q() {
        int iB = b(10);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public c x(int i) {
        return y(new c(), i);
    }

    public c y(c cVar, int i) {
        int iB = b(8);
        if (iB != 0) {
            return cVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int z() {
        int iB = b(8);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }
}
