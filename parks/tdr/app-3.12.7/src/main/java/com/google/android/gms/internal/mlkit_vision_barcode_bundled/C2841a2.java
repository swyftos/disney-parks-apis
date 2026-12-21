package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2841a2 extends D0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[] f27921h = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D0 f27923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final D0 f27924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f27925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f27926g;

    static int K(int i10) {
        int[] iArr = f27921h;
        int length = iArr.length;
        if (i10 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    static D0 P(D0 d10, D0 d11) {
        if (d11.h() == 0) {
            return d10;
        }
        if (d10.h() == 0) {
            return d11;
        }
        int iH = d10.h() + d11.h();
        if (iH < 128) {
            return Q(d10, d11);
        }
        if (d10 instanceof C2841a2) {
            C2841a2 c2841a2 = (C2841a2) d10;
            if (c2841a2.f27924e.h() + d11.h() < 128) {
                return new C2841a2(c2841a2.f27923d, Q(c2841a2.f27924e, d11));
            }
            if (c2841a2.f27923d.j() > c2841a2.f27924e.j() && c2841a2.f27926g > d11.j()) {
                return new C2841a2(c2841a2.f27923d, new C2841a2(c2841a2.f27924e, d11));
            }
        }
        return iH >= K(Math.max(d10.j(), d11.j()) + 1) ? new C2841a2(d10, d11) : V1.a(new V1(null), d10, d11);
    }

    private static D0 Q(D0 d10, D0 d11) {
        int iH = d10.h();
        int iH2 = d11.h();
        byte[] bArr = new byte[iH + iH2];
        d10.I(bArr, 0, 0, iH);
        d11.I(bArr, 0, iH, iH2);
        return new C0(bArr);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final byte a(int i10) {
        D0.H(i10, this.f27922c);
        return d(i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final byte d(int i10) {
        int i11 = this.f27925f;
        return i10 < i11 ? this.f27923d.d(i10) : this.f27924e.d(i10 - i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof D0)) {
            return false;
        }
        D0 d10 = (D0) obj;
        if (this.f27922c != d10.h()) {
            return false;
        }
        if (this.f27922c == 0) {
            return true;
        }
        int iX = x();
        int iX2 = d10.x();
        if (iX != 0 && iX2 != 0 && iX != iX2) {
            return false;
        }
        X1 x10 = null;
        Y1 y10 = new Y1(this, x10);
        B0 b0A = y10.next();
        Y1 y11 = new Y1(d10, x10);
        B0 b0A2 = y11.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iH = b0A.h() - i10;
            int iH2 = b0A2.h() - i11;
            int iMin = Math.min(iH, iH2);
            if (!(i10 == 0 ? b0A.K(b0A2, i11, iMin) : b0A2.K(b0A, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f27922c;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iH) {
                b0A = y10.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
            if (iMin == iH2) {
                b0A = b0A;
                b0A2 = y11.next();
                i11 = 0;
            } else {
                b0A = b0A;
                i11 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final int h() {
        return this.f27922c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final void i(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f27925f;
        if (i13 <= i14) {
            this.f27923d.i(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f27924e.i(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f27923d.i(bArr, i10, i11, i15);
            this.f27924e.i(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new T1(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int j() {
        return this.f27926g;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final boolean k() {
        return this.f27922c >= K(this.f27926g);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int n(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f27925f;
        if (i13 <= i14) {
            return this.f27923d.n(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f27924e.n(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f27924e.n(this.f27923d.n(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final int r(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f27925f;
        if (i13 <= i14) {
            return this.f27923d.r(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f27924e.r(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f27924e.r(this.f27923d.r(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final D0 s(int i10, int i11) {
        int iW = D0.w(i10, i11, this.f27922c);
        if (iW == 0) {
            return D0.f27767b;
        }
        if (iW == this.f27922c) {
            return this;
        }
        int i12 = this.f27925f;
        if (i11 <= i12) {
            return this.f27923d.s(i10, i11);
        }
        if (i10 >= i12) {
            return this.f27924e.s(i10 - i12, i11 - i12);
        }
        D0 d10 = this.f27923d;
        return new C2841a2(d10.s(i10, d10.h()), this.f27924e.s(0, i11 - this.f27925f));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    protected final String t(Charset charset) {
        return new String(J(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    final void u(C2938u0 c2938u0) throws IOException {
        this.f27923d.u(c2938u0);
        this.f27924e.u(c2938u0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    public final boolean v() {
        D0 d10 = this.f27923d;
        D0 d11 = this.f27924e;
        return d11.r(d10.r(0, 0, this.f27925f), 0, d11.h()) == 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0
    /* JADX INFO: renamed from: y */
    public final InterfaceC2963z0 iterator() {
        return new T1(this);
    }

    private C2841a2(D0 d10, D0 d11) {
        this.f27923d = d10;
        this.f27924e = d11;
        int iH = d10.h();
        this.f27925f = iH;
        this.f27922c = iH + d11.h();
        this.f27926g = Math.max(d10.j(), d11.j()) + 1;
    }
}
