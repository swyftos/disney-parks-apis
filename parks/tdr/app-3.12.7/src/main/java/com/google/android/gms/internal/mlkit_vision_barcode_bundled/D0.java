package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D0 f27767b = new C0(C2900m1.f28630b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27768a = 0;

    static {
        int i10 = C2919q0.f28689a;
    }

    D0() {
    }

    public static D0 B(byte[] bArr, int i10, int i11) {
        w(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C0(bArr2);
    }

    public static D0 C(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                int i11 = inputStream.read(bArr, i10, iMin - i10);
                if (i11 == -1) {
                    break;
                }
                i10 += i11;
            }
            D0 d0B = i10 == 0 ? null : B(bArr, 0, i10);
            if (d0B == null) {
                break;
            }
            arrayList.add(d0B);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? f27767b : g(arrayList.iterator(), size);
    }

    static void H(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    private static D0 g(Iterator it, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i10)));
        }
        if (i10 == 1) {
            return (D0) it.next();
        }
        int i11 = i10 >>> 1;
        D0 d0G = g(it, i11);
        D0 d0G2 = g(it, i10 - i11);
        if (Integer.MAX_VALUE - d0G.h() >= d0G2.h()) {
            return C2841a2.P(d0G, d0G2);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + d0G.h() + "+" + d0G2.h());
    }

    static int w(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public final String D() {
        return h() == 0 ? "" : t(C2900m1.f28629a);
    }

    @Deprecated
    public final void I(byte[] bArr, int i10, int i11, int i12) {
        w(0, i12, h());
        w(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            i(bArr, 0, i11, i12);
        }
    }

    public final byte[] J() {
        int iH = h();
        if (iH == 0) {
            return C2900m1.f28630b;
        }
        byte[] bArr = new byte[iH];
        i(bArr, 0, 0, iH);
        return bArr;
    }

    public abstract byte a(int i10);

    abstract byte d(int i10);

    public abstract boolean equals(Object obj);

    public abstract int h();

    public final int hashCode() {
        int iN = this.f27768a;
        if (iN == 0) {
            int iH = h();
            iN = n(iH, 0, iH);
            if (iN == 0) {
                iN = 1;
            }
            this.f27768a = iN;
        }
        return iN;
    }

    protected abstract void i(byte[] bArr, int i10, int i11, int i12);

    protected abstract int j();

    protected abstract boolean k();

    protected abstract int n(int i10, int i11, int i12);

    protected abstract int r(int i10, int i11, int i12);

    public abstract D0 s(int i10, int i11);

    protected abstract String t(Charset charset);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(h()), h() <= 50 ? C2906n2.a(this) : C2906n2.a(s(0, 47)).concat("..."));
    }

    abstract void u(C2938u0 c2938u0) throws IOException;

    public abstract boolean v();

    protected final int x() {
        return this.f27768a;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC2963z0 iterator() {
        return new C2943v0(this);
    }
}
