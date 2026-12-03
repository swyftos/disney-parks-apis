package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class D0 implements Iterable, Serializable {
    public static final D0 b = new C0(C1111m1.b);
    private int a = 0;

    static {
        int i = C1130q0.a;
    }

    D0() {
    }

    public static D0 C(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = inputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            D0 d0Z = i == 0 ? null : z(bArr, 0, i);
            if (d0Z == null) {
                break;
            }
            arrayList.add(d0Z);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? b : g(arrayList.iterator(), size);
    }

    static void E(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
        }
    }

    private static D0 g(Iterator it, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i)));
        }
        if (i == 1) {
            return (D0) it.next();
        }
        int i2 = i >>> 1;
        D0 d0G = g(it, i2);
        D0 d0G2 = g(it, i - i2);
        if (Integer.MAX_VALUE - d0G.h() >= d0G2.h()) {
            return C1052a2.O(d0G, d0G2);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + d0G.h() + "+" + d0G2.h());
    }

    static int w(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }

    public static D0 z(byte[] bArr, int i, int i2) {
        w(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C0(bArr2);
    }

    public final String D() {
        return h() == 0 ? "" : t(C1111m1.a);
    }

    @Deprecated
    public final void G(byte[] bArr, int i, int i2, int i3) {
        w(0, i3, h());
        w(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            i(bArr, 0, i2, i3);
        }
    }

    public final byte[] J() {
        int iH = h();
        if (iH == 0) {
            return C1111m1.b;
        }
        byte[] bArr = new byte[iH];
        i(bArr, 0, 0, iH);
        return bArr;
    }

    public abstract byte a(int i);

    abstract byte d(int i);

    public abstract boolean equals(Object obj);

    public abstract int h();

    public final int hashCode() {
        int iN = this.a;
        if (iN == 0) {
            int iH = h();
            iN = n(iH, 0, iH);
            if (iN == 0) {
                iN = 1;
            }
            this.a = iN;
        }
        return iN;
    }

    protected abstract void i(byte[] bArr, int i, int i2, int i3);

    protected abstract int j();

    protected abstract boolean k();

    protected abstract int n(int i, int i2, int i3);

    protected abstract int r(int i, int i2, int i3);

    public abstract D0 s(int i, int i2);

    protected abstract String t(Charset charset);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(h()), h() <= 50 ? C1117n2.a(this) : C1117n2.a(s(0, 47)).concat("..."));
    }

    abstract void u(C1149u0 c1149u0) throws IOException;

    public abstract boolean v();

    protected final int x() {
        return this.a;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC1174z0 iterator() {
        return new C1154v0(this);
    }
}
