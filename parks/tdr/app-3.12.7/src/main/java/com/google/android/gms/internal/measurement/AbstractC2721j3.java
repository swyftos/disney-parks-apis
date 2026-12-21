package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2721j3 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC2721j3 f27483b = new C2697g3(Q3.f27251d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator f27484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C2713i3 f27485d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27486a = 0;

    static {
        int i10 = U2.f27295a;
        f27485d = new C2713i3(null);
        f27484c = new C2649a3();
    }

    AbstractC2721j3() {
    }

    static int r(int i10, int i11, int i12) {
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

    public static AbstractC2721j3 t(byte[] bArr, int i10, int i11) {
        r(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C2697g3(bArr2);
    }

    public static AbstractC2721j3 u(String str) {
        return new C2697g3(str.getBytes(Q3.f27249b));
    }

    public abstract byte a(int i10);

    abstract byte d(int i10);

    public abstract boolean equals(Object obj);

    public abstract int g();

    protected abstract int h(int i10, int i11, int i12);

    public final int hashCode() {
        int iH = this.f27486a;
        if (iH == 0) {
            int iG = g();
            iH = h(iG, 0, iG);
            if (iH == 0) {
                iH = 1;
            }
            this.f27486a = iH;
        }
        return iH;
    }

    public abstract AbstractC2721j3 i(int i10, int i11);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new Z2(this);
    }

    protected abstract String j(Charset charset);

    abstract void k(Y2 y10) throws IOException;

    public abstract boolean n();

    protected final int s() {
        return this.f27486a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(g()), g() <= 50 ? O4.a(this) : O4.a(i(0, 47)).concat("..."));
    }

    public final String v(Charset charset) {
        return g() == 0 ? "" : j(charset);
    }
}
