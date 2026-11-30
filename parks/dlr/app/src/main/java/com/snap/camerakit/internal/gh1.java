package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gh1 implements nx0 {
    public final ct5 a;
    public final m63 b;
    public final m12 c;
    public final th4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public gh1(ct5 ct5Var, m63 m63Var, m12 m12Var, String str, int i) throws z11 {
        this.a = ct5Var;
        this.b = m63Var;
        this.c = m12Var;
        int i2 = (m12Var.a * m12Var.d) / 8;
        if (m12Var.c != i2) {
            StringBuilder sbA = k71.a("Expected block size: ", i2, "; got: ");
            sbA.append(m12Var.c);
            throw new z11(sbA.toString(), null, true, 1);
        }
        int i3 = m12Var.b * i2;
        int i4 = i3 * 8;
        int iMax = Math.max(i2, i3 / 10);
        this.e = iMax;
        s54 s54Var = new s54();
        s54Var.k = str;
        s54Var.f = i4;
        s54Var.g = i4;
        s54Var.l = iMax;
        s54Var.x = m12Var.a;
        s54Var.y = m12Var.b;
        s54Var.z = i;
        this.d = new th4(s54Var);
    }

    @Override // com.snap.camerakit.internal.nx0
    public final void a(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // com.snap.camerakit.internal.nx0
    public final void d(int i, long j) {
        ((a84) this.a).m(new xv2(this.c, 1, i, j));
        this.b.a(this.d);
    }

    @Override // com.snap.camerakit.internal.nx0
    public final boolean e(fj5 fj5Var, long j) throws EOFException, InterruptedIOException {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int iB = this.b.b(fj5Var, (int) Math.min(i2 - i, j2), true);
            if (iB == -1) {
                j2 = 0;
            } else {
                this.g += iB;
                j2 -= (long) iB;
            }
        }
        m12 m12Var = this.c;
        int i3 = m12Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long jF = this.f + up3.f(this.h, 1000000L, m12Var.b);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.c(jF, 1, i5, i6, null);
            this.h += (long) i4;
            this.g = i6;
        }
        return j2 <= 0;
    }
}
