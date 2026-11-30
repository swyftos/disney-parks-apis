package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class t2 {
    private byte[] a = new byte[4096];
    private int b;
    private long c;
    private long d;
    private int e;
    private int f;
    private int g;
    private boolean h;
    private String i;

    public t2() {
        d();
    }

    private final int e(int i, byte[] bArr, int i2, int i3) {
        int i4 = this.b;
        if (i4 >= i) {
            return 0;
        }
        int iMin = Math.min(i3, i - i4);
        System.arraycopy(bArr, i2, this.a, this.b, iMin);
        int i5 = this.b + iMin;
        this.b = i5;
        if (i5 < i) {
            return -1;
        }
        return iMin;
    }

    public final int a() {
        return this.f;
    }

    public final int b(byte[] bArr, int i, int i2) {
        int iE = e(30, bArr, i, i2);
        if (iE == -1) {
            return -1;
        }
        if (this.c == -1) {
            long jB = w0.b(this.a, 0);
            this.c = jB;
            if (jB == 67324752) {
                this.h = false;
                this.d = w0.b(this.a, 18);
                this.g = w0.a(this.a, 8);
                this.e = w0.a(this.a, 26);
                int iA = this.e + 30 + w0.a(this.a, 28);
                this.f = iA;
                int length = this.a.length;
                if (length < iA) {
                    do {
                        length += length;
                    } while (length < iA);
                    this.a = Arrays.copyOf(this.a, length);
                }
            } else {
                this.h = true;
            }
        }
        int iE2 = e(this.f, bArr, i + iE, i2 - iE);
        if (iE2 == -1) {
            return -1;
        }
        int i3 = iE + iE2;
        if (!this.h && this.i == null) {
            this.i = new String(this.a, 30, this.e);
        }
        return i3;
    }

    public final u3 c() {
        int i = this.b;
        int i2 = this.f;
        if (i < i2) {
            return new v0(this.i, this.d, this.g, true, this.h, Arrays.copyOf(this.a, i));
        }
        v0 v0Var = new v0(this.i, this.d, this.g, false, this.h, Arrays.copyOf(this.a, i2));
        d();
        return v0Var;
    }

    public final void d() {
        this.b = 0;
        this.e = -1;
        this.c = -1L;
        this.h = false;
        this.f = 30;
        this.d = -1L;
        this.g = -1;
        this.i = null;
    }
}
