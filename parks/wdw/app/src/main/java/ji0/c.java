package ji0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi0.b {
    public static void h(bi0.a aVar, int i) {
        aVar.l(0, i, 0);
    }

    public static void i(bi0.a aVar, double d) {
        aVar.f(1, d, 0.0d);
    }

    public static int j(bi0.a aVar, int i, double d) {
        aVar.H(2);
        i(aVar, d);
        h(aVar, i);
        return k(aVar);
    }

    public static int k(bi0.a aVar) {
        int iP = aVar.p();
        aVar.F(iP, 4);
        return iP;
    }

    public c f(int i, ByteBuffer byteBuffer) {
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

    public double m() {
        int iB = b(6);
        if (iB != 0) {
            return this.b.getDouble(iB + this.a);
        }
        return 0.0d;
    }
}
