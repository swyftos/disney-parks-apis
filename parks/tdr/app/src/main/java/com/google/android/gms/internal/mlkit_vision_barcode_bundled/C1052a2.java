package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1052a2 extends D0 {
    static final int[] h = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int c;
    private final D0 d;
    private final D0 e;
    private final int f;
    private final int g;

    static int K(int i) {
        int[] iArr = h;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    static D0 O(D0 d0, D0 d1) {
        if (d1.h() == 0) {
            return d0;
        }
        if (d0.h() == 0) {
            return d1;
        }
        int iH = d0.h() + d1.h();
        if (iH < 128) {
            return P(d0, d1);
        }
        if (d0 instanceof C1052a2) {
            C1052a2 c1052a2 = (C1052a2) d0;
            if (c1052a2.e.h() + d1.h() < 128) {
                return new C1052a2(c1052a2.d, P(c1052a2.e, d1));
            }
            if (c1052a2.d.j() > c1052a2.e.j() && c1052a2.g > d1.j()) {
                return new C1052a2(c1052a2.d, new C1052a2(c1052a2.e, d1));
            }
        }
        return iH >= K(Math.max(d0.j(), d1.j()) + 1) ? new C1052a2(d0, d1) : V1.a(new V1(null), d0, d1);
    }

    private static D0 P(D0 d0, D0 d1) {
        int iH = d0.h();
        int iH2 = d1.h();
        byte[] bArr = new byte[iH + iH2];
        d0.G(bArr, 0, 0, iH);
        d1.G(bArr, 0, iH, iH2);
        return new C0(bArr);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final byte a(int i) {
        D0.E(i, this.c);
        return d(i);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final byte d(int i) {
        int i2 = this.f;
        return i < i2 ? this.d.d(i) : this.e.d(i - i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof D0)) {
            return false;
        }
        D0 d0 = (D0) obj;
        if (this.c != d0.h()) {
            return false;
        }
        if (this.c == 0) {
            return true;
        }
        int iX = x();
        int iX2 = d0.x();
        if (iX != 0 && iX2 != 0 && iX != iX2) {
            return false;
        }
        X1 x1 = null;
        Y1 y1 = new Y1(this, x1);
        B0 b0A = y1.next();
        Y1 y2 = new Y1(d0, x1);
        B0 b0A2 = y2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iH = b0A.h() - i;
            int iH2 = b0A2.h() - i2;
            int iMin = Math.min(iH, iH2);
            if (!(i == 0 ? b0A.K(b0A2, i2, iMin) : b0A2.K(b0A, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.c;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iH) {
                b0A = y1.next();
                i = 0;
            } else {
                i += iMin;
            }
            if (iMin == iH2) {
                b0A = b0A;
                b0A2 = y2.next();
                i2 = 0;
            } else {
                b0A = b0A;
                i2 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final int h() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final void i(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i9 = this.f;
        if (i4 <= i9) {
            this.d.i(bArr, i, i2, i3);
        } else {
            if (i >= i9) {
                this.e.i(bArr, i - i9, i2, i3);
                return;
            }
            int i10 = i9 - i;
            this.d.i(bArr, i, i2, i10);
            this.e.i(bArr, 0, i2 + i10, i3 - i10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new T1(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int j() {
        return this.g;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final boolean k() {
        return this.c >= K(this.g);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int n(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i9 = this.f;
        if (i4 <= i9) {
            return this.d.n(i, i2, i3);
        }
        if (i2 >= i9) {
            return this.e.n(i, i2 - i9, i3);
        }
        int i10 = i9 - i2;
        return this.e.n(this.d.n(i, i2, i10), 0, i3 - i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int r(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i9 = this.f;
        if (i4 <= i9) {
            return this.d.r(i, i2, i3);
        }
        if (i2 >= i9) {
            return this.e.r(i, i2 - i9, i3);
        }
        int i10 = i9 - i2;
        return this.e.r(this.d.r(i, i2, i10), 0, i3 - i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final D0 s(int i, int i2) {
        int iW = D0.w(i, i2, this.c);
        if (iW == 0) {
            return D0.b;
        }
        if (iW == this.c) {
            return this;
        }
        int i3 = this.f;
        if (i2 <= i3) {
            return this.d.s(i, i2);
        }
        if (i >= i3) {
            return this.e.s(i - i3, i2 - i3);
        }
        D0 d0 = this.d;
        return new C1052a2(d0.s(i, d0.h()), this.e.s(0, i2 - this.f));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final String t(Charset charset) {
        return new String(J(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final void u(C1149u0 c1149u0) throws IOException {
        this.d.u(c1149u0);
        this.e.u(c1149u0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final boolean v() {
        D0 d0 = this.d;
        D0 d1 = this.e;
        return d1.r(d0.r(0, 0, this.f), 0, d1.h()) == 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    /* JADX INFO: renamed from: y */
    public final InterfaceC1174z0 iterator() {
        return new T1(this);
    }

    private C1052a2(D0 d0, D0 d1) {
        this.d = d0;
        this.e = d1;
        int iH = d0.h();
        this.f = iH;
        this.c = iH + d1.h();
        this.g = Math.max(d0.j(), d1.j()) + 1;
    }
}
