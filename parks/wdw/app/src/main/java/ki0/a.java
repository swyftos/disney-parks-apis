package ki0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends bi0.b {
    public static void h(bi0.a aVar, int i) {
        aVar.l(1, i, 0);
    }

    public static void i(bi0.a aVar, int i) {
        aVar.l(3, i, 0);
    }

    public static void j(bi0.a aVar, long j) {
        aVar.i(4, j, 0L);
    }

    public static void k(bi0.a aVar, int i) {
        aVar.l(2, i, 0);
    }

    public static int m(bi0.a aVar) {
        return aVar.p();
    }

    public static void q(bi0.a aVar) {
        aVar.H(6);
    }

    public a f(int i, ByteBuffer byteBuffer) {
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

    public String l() {
        int iB = b(6);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public String n() {
        int iB = b(10);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public long o() {
        int iB = b(12);
        if (iB != 0) {
            return this.b.getLong(iB + this.a);
        }
        return 0L;
    }

    public String p() {
        int iB = b(8);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }
}
