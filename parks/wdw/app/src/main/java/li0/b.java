package li0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi0.b {
    public static void h(bi0.a aVar, int i) {
        aVar.l(4, i, 0);
    }

    public static void i(bi0.a aVar, int i) {
        aVar.l(5, i, 0);
    }

    public static void j(bi0.a aVar, boolean z) {
        aVar.a(2, z, false);
    }

    public static void k(bi0.a aVar, int i) {
        aVar.l(1, i, 0);
    }

    public static void l(bi0.a aVar, int i) {
        aVar.l(0, i, 0);
    }

    public static void m(bi0.a aVar, int i) {
        aVar.l(3, i, 0);
    }

    public static int p(bi0.a aVar) {
        return aVar.p();
    }

    public static void t(bi0.a aVar) {
        aVar.H(6);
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

    public String n() {
        int iB = b(12);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public String o() {
        int iB = b(14);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public boolean q() {
        int iB = b(8);
        return (iB == 0 || this.b.get(iB + this.a) == 0) ? false : true;
    }

    public String r() {
        int iB = b(6);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public String s() {
        int iB = b(4);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public c u() {
        return v(new c());
    }

    public c v(c cVar) {
        int iB = b(10);
        if (iB != 0) {
            return cVar.f(a(iB + this.a), this.b);
        }
        return null;
    }
}
