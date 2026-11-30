package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class um {
    public byte[] a;
    public int b;
    public int c;
    public int d;

    public um() {
        this.a = up3.f;
    }

    public final int a(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.c += i;
        int i3 = 0;
        while (true) {
            i2 = this.c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.c = i4;
            byte[] bArr = this.a;
            int i5 = this.b;
            this.b = i5 + 1;
            i3 |= (bArr[i5] & UByte.MAX_VALUE) << i4;
        }
        byte[] bArr2 = this.a;
        int i6 = this.b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & UByte.MAX_VALUE) >> (8 - i2)));
        if (i2 == 8) {
            this.c = 0;
            this.b = i6 + 1;
        }
        b();
        return i7;
    }

    public final void b() {
        int i = this.b;
        if (i >= 0) {
            int i2 = this.d;
            if (i < i2) {
                return;
            }
            if (i == i2 && this.c == 0) {
                return;
            }
        }
        throw new IllegalStateException();
    }

    public final boolean c() {
        byte[] bArr = this.a;
        int i = this.b;
        byte b = bArr[i];
        int i2 = this.c;
        boolean z = (b & (n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER >> i2)) != 0;
        int i3 = i2 + 1;
        this.c = i3;
        if (i3 == 8) {
            this.c = 0;
            this.b = i + 1;
        }
        b();
        return z;
    }

    public um(byte[] bArr) {
        int length = bArr.length;
        this.a = bArr;
        this.d = length;
    }
}
