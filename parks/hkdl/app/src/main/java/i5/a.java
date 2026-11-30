package i5;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a extends c {
    public a f(int i6, ByteBuffer byteBuffer) {
        g(i6, byteBuffer);
        return this;
    }

    public void g(int i6, ByteBuffer byteBuffer) {
        c(i6, byteBuffer);
    }

    public int h(int i6) {
        int iB = b(16);
        if (iB != 0) {
            return this.f17367b.getInt(d(iB) + (i6 * 4));
        }
        return 0;
    }

    public int i() {
        int iB = b(16);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public boolean j() {
        int iB = b(6);
        return (iB == 0 || this.f17367b.get(iB + this.f17366a) == 0) ? false : true;
    }

    public short k() {
        int iB = b(14);
        if (iB != 0) {
            return this.f17367b.getShort(iB + this.f17366a);
        }
        return (short) 0;
    }

    public int l() {
        int iB = b(4);
        if (iB != 0) {
            return this.f17367b.getInt(iB + this.f17366a);
        }
        return 0;
    }

    public short m() {
        int iB = b(8);
        if (iB != 0) {
            return this.f17367b.getShort(iB + this.f17366a);
        }
        return (short) 0;
    }

    public short n() {
        int iB = b(12);
        if (iB != 0) {
            return this.f17367b.getShort(iB + this.f17366a);
        }
        return (short) 0;
    }
}
