package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qf {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(m63 m63Var, long j, int i, int i2, int i3, z23 z23Var) {
        if (!(this.g <= i2 + i3)) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        }
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            int i6 = this.f + i2;
            this.f = i6;
            this.g = i3;
            if (i5 < 16 || i5 <= 0) {
                return;
            }
            m63Var.c(this.d, this.e, i6, i3, z23Var);
            this.c = 0;
        }
    }

    public final void b(fj5 fj5Var) {
        if (this.b) {
            return;
        }
        h23 h23Var = (h23) fj5Var;
        int i = 0;
        h23Var.g(this.a, 0, 10, false);
        h23Var.f = 0;
        byte[] bArr = this.a;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[((b & UByte.MAX_VALUE) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }
}
