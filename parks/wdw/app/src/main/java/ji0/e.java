package ji0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi0.b {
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

    public static int j(bi0.a aVar) {
        return aVar.p();
    }

    public static e k(ByteBuffer byteBuffer) {
        return l(byteBuffer, new e());
    }

    public static e l(ByteBuffer byteBuffer, e eVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return eVar.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public static void o(bi0.a aVar) {
        aVar.H(1);
    }

    public e f(int i, ByteBuffer byteBuffer) {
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

    public d m(int i) {
        return n(new d(), i);
    }

    public d n(d dVar, int i) {
        int iB = b(4);
        if (iB != 0) {
            return dVar.f(a(d(iB) + (i * 4)), this.b);
        }
        return null;
    }
}
