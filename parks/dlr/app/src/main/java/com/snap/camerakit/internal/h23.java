package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h23 implements fj5 {
    public final nq2 b;
    public final long c;
    public long d;
    public int f;
    public int g;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[ConstantsKt.DEFAULT_BLOCK_SIZE];

    static {
        n26.a("goog.exo.extractor");
    }

    public h23(nq2 nq2Var, long j, long j2) {
        this.b = nq2Var;
        this.d = j;
        this.c = j2;
    }

    @Override // com.snap.camerakit.internal.nq2
    public final int a(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        h23 h23Var;
        int i3 = this.g;
        int iD = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, iMin);
            j(iMin);
            iD = iMin;
        }
        if (iD == 0) {
            h23Var = this;
            iD = h23Var.d(bArr, i, i2, 0, true);
        } else {
            h23Var = this;
        }
        if (iD != -1) {
            h23Var.d += (long) iD;
        }
        return iD;
    }

    public final int d(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iA = this.b.a(bArr, i + i3, i2 - i3);
        if (iA != -1) {
            return i3 + iA;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void e(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            int i3 = up3.a;
            this.e = Arrays.copyOf(this.e, Math.max(65536 + i2, Math.min(bArr.length * 2, i2 + 524288)));
        }
    }

    public final boolean f(int i, boolean z) throws EOFException, InterruptedIOException {
        e(i);
        int iD = this.g - this.f;
        while (iD < i) {
            h23 h23Var = this;
            int i2 = i;
            boolean z2 = z;
            iD = h23Var.d(this.e, this.f, i2, iD, z2);
            if (iD == -1) {
                return false;
            }
            h23Var.g = h23Var.f + iD;
            this = h23Var;
            i = i2;
            z = z2;
        }
        this.f += i;
        return true;
    }

    public final boolean g(byte[] bArr, int i, int i2, boolean z) {
        if (!f(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    public final void h(int i) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.g, i);
        j(iMin);
        int iD = iMin;
        while (iD < i && iD != -1) {
            iD = d(this.a, -iD, Math.min(i, this.a.length + iD), iD, false);
        }
        if (iD != -1) {
            this.d += (long) iD;
        }
    }

    public final boolean i(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iD;
        int i3 = this.g;
        if (i3 == 0) {
            iD = 0;
        } else {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, iMin);
            j(iMin);
            iD = iMin;
        }
        while (iD < i2 && iD != -1) {
            iD = d(bArr, i, i2, iD, z);
        }
        if (iD != -1) {
            this.d += (long) iD;
        }
        return iD != -1;
    }

    public final void j(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }
}
