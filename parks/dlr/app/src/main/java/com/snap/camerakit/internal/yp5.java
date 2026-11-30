package com.snap.camerakit.internal;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yp5 implements dv3 {
    public final dv3 a;
    public final int b;
    public final e23 c;
    public final byte[] d;
    public int e;

    public yp5(dv3 dv3Var, int i, e23 e23Var) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        this.a = dv3Var;
        this.b = i;
        this.c = e23Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // com.snap.camerakit.internal.nq2
    public final int a(byte[] bArr, int i, int i2) {
        if (this.e == 0) {
            int i3 = 0;
            if (this.a.a(this.d, 0, 1) != -1) {
                int i4 = (this.d[0] & 255) << 4;
                if (i4 != 0) {
                    byte[] bArr2 = new byte[i4];
                    int i5 = i4;
                    int i6 = 0;
                    while (i5 > 0) {
                        int iA = this.a.a(bArr2, i6, i5);
                        if (iA != -1) {
                            i6 += iA;
                            i5 -= iA;
                        }
                    }
                    int i7 = i4;
                    while (i7 > 0 && bArr2[i7 - 1] == 0) {
                        i7--;
                    }
                    if (i7 > 0) {
                        e23 e23Var = this.c;
                        long jMax = !e23Var.m ? e23Var.i : Math.max(e23Var.n.q(), e23Var.i);
                        m63 m63Var = e23Var.l;
                        m63Var.getClass();
                        gc2 gc2Var = m63Var.a;
                        int i8 = i7;
                        while (i8 > 0) {
                            int iA2 = gc2Var.a(i8);
                            i22 i22Var = gc2Var.e;
                            p73 p73Var = i22Var.d;
                            gc2 gc2Var2 = gc2Var;
                            bArr2 = bArr2;
                            System.arraycopy(bArr2, i3, p73Var.a, ((int) (gc2Var.f - i22Var.a)) + p73Var.b, iA2);
                            i3 += iA2;
                            i8 -= iA2;
                            long j = gc2Var2.f + ((long) iA2);
                            gc2Var2.f = j;
                            i22 i22Var2 = gc2Var2.e;
                            if (j == i22Var2.b) {
                                gc2Var2.e = i22Var2.e;
                            }
                            gc2Var = gc2Var2;
                        }
                        gc2Var.getClass();
                        m63Var.c(jMax, 1, i7, 0, null);
                        e23Var.m = true;
                    }
                }
                this.e = this.b;
            }
            return -1;
        }
        int iA3 = this.a.a(bArr, i, Math.min(this.e, i2));
        if (iA3 != -1) {
            this.e -= iA3;
        }
        return iA3;
    }

    @Override // com.snap.camerakit.internal.dv3
    public final long b(fi4 fi4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.snap.camerakit.internal.dv3
    public final void c(il4 il4Var) {
        il4Var.getClass();
        this.a.c(il4Var);
    }

    @Override // com.snap.camerakit.internal.dv3
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.snap.camerakit.internal.dv3
    public final Map b() {
        return this.a.b();
    }

    @Override // com.snap.camerakit.internal.dv3
    public final Uri a() {
        return this.a.a();
    }
}
