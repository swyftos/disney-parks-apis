package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e7 implements f25 {
    public final t41 a;
    public final Inflater b;
    public int c;
    public boolean d;

    public e7(t41 t41Var, Inflater inflater) {
        this.a = t41Var;
        this.b = inflater;
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a.a.a();
    }

    public final long b(long j, ox3 ox3Var) throws IOException {
        vc0.j(ox3Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        try {
            kd4 kd4VarY = ox3Var.Y(1);
            int iMin = (int) Math.min(j, 8192 - kd4VarY.c);
            if (this.b.needsInput() && !this.a.n()) {
                kd4 kd4Var = this.a.b.a;
                vc0.d(kd4Var);
                int i = kd4Var.c;
                int i2 = kd4Var.b;
                int i3 = i - i2;
                this.c = i3;
                this.b.setInput(kd4Var.a, i2, i3);
            }
            int iInflate = this.b.inflate(kd4VarY.a, kd4VarY.c, iMin);
            int i4 = this.c;
            if (i4 != 0) {
                int remaining = i4 - this.b.getRemaining();
                this.c -= remaining;
                this.a.D(remaining);
            }
            if (iInflate > 0) {
                kd4VarY.c += iInflate;
                long j2 = iInflate;
                ox3Var.b += j2;
                return j2;
            }
            if (kd4VarY.b == kd4VarY.c) {
                ox3Var.a = kd4VarY.a();
                jp4.b(kd4VarY);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws IOException {
        vc0.j(ox3Var, "sink");
        do {
            long jB = b(j, ox3Var);
            if (jB > 0) {
                return jB;
            }
            if (this.b.finished() || this.b.needsDictionary()) {
                return -1L;
            }
        } while (!this.a.n());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    public e7(ox3 ox3Var, Inflater inflater) {
        this.a = new t41(ox3Var);
        this.b = inflater;
    }
}
