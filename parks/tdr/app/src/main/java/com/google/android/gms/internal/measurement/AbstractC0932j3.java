package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0932j3 implements Iterable, Serializable {
    public static final AbstractC0932j3 b = new C0908g3(Q3.d);
    private static final Comparator c;
    private static final C0924i3 d;
    private int a = 0;

    static {
        int i = U2.a;
        d = new C0924i3(null);
        c = new C0860a3();
    }

    AbstractC0932j3() {
    }

    static int r(int i, int i2, int i3) {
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

    public static AbstractC0932j3 t(byte[] bArr, int i, int i2) {
        r(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C0908g3(bArr2);
    }

    public static AbstractC0932j3 u(String str) {
        return new C0908g3(str.getBytes(Q3.b));
    }

    public abstract byte a(int i);

    abstract byte d(int i);

    public abstract boolean equals(Object obj);

    public abstract int g();

    protected abstract int h(int i, int i2, int i3);

    public final int hashCode() {
        int iH = this.a;
        if (iH == 0) {
            int iG = g();
            iH = h(iG, 0, iG);
            if (iH == 0) {
                iH = 1;
            }
            this.a = iH;
        }
        return iH;
    }

    public abstract AbstractC0932j3 i(int i, int i2);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new Z2(this);
    }

    protected abstract String j(Charset charset);

    abstract void k(Y2 y2) throws IOException;

    public abstract boolean n();

    protected final int s() {
        return this.a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(g()), g() <= 50 ? O4.a(this) : O4.a(i(0, 47)).concat("..."));
    }

    public final String v(Charset charset) {
        return g() == 0 ? "" : j(charset);
    }
}
