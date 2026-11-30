package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ph0 {
    public final byte[] a;
    public final int b;
    public int c;
    public int d = 0;

    public ph0(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.c = i;
        this.b = i2;
        b();
    }

    public final int a(int i) {
        int i2;
        this.d += i;
        int i3 = 0;
        while (true) {
            i2 = this.d;
            int i4 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.d = i5;
            byte[] bArr = this.a;
            int i6 = this.c;
            i3 |= (bArr[i6] & UByte.MAX_VALUE) << i5;
            if (!d(i6 + 1)) {
                i4 = 1;
            }
            this.c = i6 + i4;
        }
        byte[] bArr2 = this.a;
        int i7 = this.c;
        int i8 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i7] & UByte.MAX_VALUE) >> (8 - i2)));
        if (i2 == 8) {
            this.d = 0;
            this.c = i7 + (d(i7 + 1) ? 2 : 1);
        }
        b();
        return i8;
    }

    public final void b() {
        int i = this.c;
        if (i >= 0) {
            int i2 = this.b;
            if (i < i2) {
                return;
            }
            if (i == i2 && this.d == 0) {
                return;
            }
        }
        throw new IllegalStateException();
    }

    public final boolean c() {
        boolean z = (this.a[this.c] & (n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER >> this.d)) != 0;
        h();
        return z;
    }

    public final boolean d(int i) {
        if (2 > i || i >= this.b) {
            return false;
        }
        byte[] bArr = this.a;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i - 1] == 0;
    }

    public final int e() {
        int i = 0;
        while (!c()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? a(i) : 0);
    }

    public final void f(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.c = i4;
        int i5 = (i - (i3 * 8)) + this.d;
        this.d = i5;
        if (i5 > 7) {
            this.c = i4 + 1;
            this.d = i5 - 8;
        }
        while (true) {
            int i6 = i2 + 1;
            if (i6 > this.c) {
                b();
                return;
            } else if (d(i6)) {
                this.c++;
                i2 += 3;
            } else {
                i2 = i6;
            }
        }
    }

    public final int g() {
        int iE = e();
        return ((iE + 1) / 2) * (iE % 2 == 0 ? -1 : 1);
    }

    public final void h() {
        int i = this.d + 1;
        this.d = i;
        if (i == 8) {
            this.d = 0;
            int i2 = this.c;
            this.c = i2 + (d(i2 + 1) ? 2 : 1);
        }
        b();
    }
}
