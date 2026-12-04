package C0;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MetadataItem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends c {
    public a f(int i5, ByteBuffer byteBuffer) {
        g(i5, byteBuffer);
        return this;
    }

    public void g(int i5, ByteBuffer byteBuffer) {
        c(i5, byteBuffer);
    }

    public int h(int i5) {
        int iB = b(16);
        if (iB != 0) {
            return this.f272b.getInt(d(iB) + (i5 * 4));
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
        return (iB == 0 || this.f272b.get(iB + this.f271a) == 0) ? false : true;
    }

    public short k() {
        int iB = b(14);
        if (iB != 0) {
            return this.f272b.getShort(iB + this.f271a);
        }
        return (short) 0;
    }

    public int l() {
        int iB = b(4);
        if (iB != 0) {
            return this.f272b.getInt(iB + this.f271a);
        }
        return 0;
    }

    public short m() {
        int iB = b(8);
        if (iB != 0) {
            return this.f272b.getShort(iB + this.f271a);
        }
        return (short) 0;
    }

    public short n() {
        int iB = b(12);
        if (iB != 0) {
            return this.f272b.getShort(iB + this.f271a);
        }
        return (short) 0;
    }
}
