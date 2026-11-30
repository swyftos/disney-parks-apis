package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fh4 {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final t70 g = new t70(255);

    public final boolean a(fj5 fj5Var, long j) throws EOFException, InterruptedIOException {
        boolean zG;
        int iMin;
        h23 h23Var = (h23) fj5Var;
        long j2 = h23Var.d;
        if (j2 != ((long) h23Var.f) + j2) {
            throw new IllegalArgumentException();
        }
        this.g.h(4);
        while (true) {
            if (j != -1 && h23Var.d + 4 >= j) {
                break;
            }
            try {
                zG = ((h23) fj5Var).g(this.g.a, 0, 4, true);
            } catch (EOFException unused) {
                zG = false;
            }
            if (!zG) {
                break;
            }
            this.g.l(0);
            if (this.g.q() == 1332176723) {
                h23Var.f = 0;
                return true;
            }
            h23Var.h(1);
        }
        do {
            if (j != -1 && h23Var.d >= j) {
                break;
            }
            iMin = Math.min(h23Var.g, 1);
            h23Var.j(iMin);
            if (iMin == 0) {
                byte[] bArr = h23Var.a;
                iMin = h23Var.d(bArr, 0, Math.min(1, bArr.length), 0, true);
            }
            if (iMin != -1) {
                h23Var.d += (long) iMin;
            }
        } while (iMin != -1);
        return false;
    }

    public final boolean b(fj5 fj5Var, boolean z) throws z11, EOFException {
        boolean zG;
        boolean zG2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.g.h(27);
        try {
            zG = ((h23) fj5Var).g(this.g.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zG = false;
        }
        if (!zG || this.g.q() != 1332176723) {
            return false;
        }
        if (this.g.p() != 0) {
            if (z) {
                return false;
            }
            throw new z11("unsupported bit stream revision", null, false, 1);
        }
        this.a = this.g.p();
        this.b = this.g.g();
        this.g.i();
        this.g.i();
        this.g.i();
        int iP = this.g.p();
        this.c = iP;
        this.d = iP + 27;
        this.g.h(iP);
        try {
            zG2 = ((h23) fj5Var).g(this.g.a, 0, this.c, z);
        } catch (EOFException e2) {
            if (!z) {
                throw e2;
            }
            zG2 = false;
        }
        if (!zG2) {
            return false;
        }
        for (int i = 0; i < this.c; i++) {
            this.f[i] = this.g.p();
            this.e += this.f[i];
        }
        return true;
    }
}
