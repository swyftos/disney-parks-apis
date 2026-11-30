package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f54 {
    public final fh4 a = new fh4();
    public final t70 b = new t70(new byte[65025], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final void a() {
        t70 t70Var = this.b;
        byte[] bArr = t70Var.a;
        if (bArr.length == 65025) {
            return;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, Math.max(65025, t70Var.c));
        int i = this.b.c;
        t70Var.a = bArrCopyOf;
        t70Var.c = i;
        t70Var.b = 0;
    }

    public final boolean b(fj5 fj5Var) throws InterruptedIOException {
        int i;
        int i2;
        int i3;
        if (fj5Var == null) {
            throw new IllegalStateException();
        }
        if (this.e) {
            this.e = false;
            this.b.h(0);
        }
        while (true) {
            if (this.e) {
                return true;
            }
            if (this.c < 0) {
                if (this.a.a(fj5Var, -1L) && this.a.b(fj5Var, true)) {
                    fh4 fh4Var = this.a;
                    int i4 = fh4Var.d;
                    if ((fh4Var.a & 1) == 1 && this.b.c == 0) {
                        this.d = 0;
                        int i5 = 0;
                        do {
                            int i6 = this.d;
                            fh4 fh4Var2 = this.a;
                            if (i6 >= fh4Var2.c) {
                                break;
                            }
                            int[] iArr = fh4Var2.f;
                            this.d = i6 + 1;
                            i3 = iArr[i6];
                            i5 += i3;
                        } while (i3 == 255);
                        i4 += i5;
                        i2 = this.d;
                    } else {
                        i2 = 0;
                    }
                    try {
                        ((h23) fj5Var).h(i4);
                        this.c = i2;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int i7 = this.c;
            this.d = 0;
            int i8 = 0;
            do {
                int i9 = this.d;
                int i10 = i7 + i9;
                fh4 fh4Var3 = this.a;
                if (i10 >= fh4Var3.c) {
                    break;
                }
                int[] iArr2 = fh4Var3.f;
                this.d = i9 + 1;
                i = iArr2[i10];
                i8 += i;
            } while (i == 255);
            int i11 = this.c + this.d;
            if (i8 > 0) {
                t70 t70Var = this.b;
                t70Var.c(t70Var.c + i8);
                t70 t70Var2 = this.b;
                try {
                    ((h23) fj5Var).i(t70Var2.a, t70Var2.c, i8, false);
                    t70 t70Var3 = this.b;
                    t70Var3.j(t70Var3.c + i8);
                    this.e = this.a.f[i11 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i11 == this.a.c) {
                i11 = -1;
            }
            this.c = i11;
        }
    }
}
