package li0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi0.b {
    public static void h(bi0.a aVar, int i) {
        aVar.l(0, i, 0);
    }

    public static int i(bi0.a aVar, int[] iArr) {
        aVar.I(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            aVar.k(iArr[length]);
        }
        return aVar.q();
    }

    public static int j(bi0.a aVar, int i) {
        aVar.H(1);
        h(aVar, i);
        return k(aVar);
    }

    public static int k(bi0.a aVar) {
        return aVar.p();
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

    public a l(int i) {
        return m(new a(), i);
    }

    public a m(a aVar, int i) {
        int iB = b(4);
        if (iB != 0) {
            return aVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }

    public int n() {
        int iB = b(4);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }
}
