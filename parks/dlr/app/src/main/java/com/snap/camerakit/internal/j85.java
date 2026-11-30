package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j85 implements f25 {
    public final f25 a;
    public final long b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ki5 g;

    public j85(ki5 ki5Var, f25 f25Var, long j) {
        vc0.j(f25Var, "delegate");
        this.g = ki5Var;
        this.a = f25Var;
        this.b = j;
        this.d = true;
        if (j == 0) {
            b(null);
        }
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a.a();
    }

    public final IOException b(IOException iOException) {
        if (this.e) {
            return iOException;
        }
        this.e = true;
        if (iOException == null && this.d) {
            this.d = false;
            ki5 ki5Var = this.g;
            di5 di5Var = ki5Var.b;
            z82 z82Var = ki5Var.a;
            di5Var.getClass();
            vc0.j(z82Var, "call");
        }
        return this.g.d(true, false, iOException);
    }

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws IOException {
        vc0.j(ox3Var, "sink");
        if (this.f) {
            throw new IllegalStateException("closed");
        }
        try {
            long jC2 = this.a.c2(j, ox3Var);
            if (this.d) {
                this.d = false;
                ki5 ki5Var = this.g;
                di5 di5Var = ki5Var.b;
                z82 z82Var = ki5Var.a;
                di5Var.getClass();
                vc0.j(z82Var, "call");
            }
            if (jC2 == -1) {
                b(null);
                return -1L;
            }
            long j2 = this.c + jC2;
            long j3 = this.b;
            if (j3 != -1 && j2 > j3) {
                throw new ProtocolException("expected " + this.b + " bytes but received " + j2);
            }
            this.c = j2;
            if (j2 == j3) {
                b(null);
            }
            return jC2;
        } catch (IOException e) {
            throw b(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        try {
            this.a.close();
            b(null);
        } catch (IOException e) {
            throw b(e);
        }
    }

    public final String toString() {
        return j85.class.getSimpleName() + '(' + this.a + ')';
    }
}
