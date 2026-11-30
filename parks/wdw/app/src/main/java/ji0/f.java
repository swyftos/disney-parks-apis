package ji0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi0.b {
    public static void h(bi0.a aVar, int i) {
        aVar.l(0, i, 0);
    }

    public static void i(bi0.a aVar, long j) {
        aVar.i(1, j, 0L);
    }

    public static int j(bi0.a aVar, int i, long j) {
        aVar.H(2);
        i(aVar, j);
        h(aVar, i);
        return k(aVar);
    }

    public static int k(bi0.a aVar) {
        int iP = aVar.p();
        aVar.F(iP, 4);
        return iP;
    }

    public f f(int i, ByteBuffer byteBuffer) {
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
        int iB = b(4);
        if (iB != 0) {
            return c(iB + this.a);
        }
        return null;
    }

    public long m() {
        int iB = b(6);
        if (iB != 0) {
            return this.b.getLong(iB + this.a);
        }
        return 0L;
    }
}
