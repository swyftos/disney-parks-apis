package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ky4 implements np2 {
    public final np2 a;
    public final long b;
    public boolean c;
    public long d;
    public boolean e;
    public final /* synthetic */ ki5 f;

    public ky4(ki5 ki5Var, np2 np2Var, long j) {
        vc0.j(np2Var, "delegate");
        this.f = ki5Var;
        this.a = np2Var;
        this.b = j;
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) throws IOException {
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        long j2 = this.b;
        if (j2 != -1 && this.d + j > j2) {
            throw new ProtocolException("expected " + this.b + " bytes but received " + (this.d + j));
        }
        try {
            this.a.Z1(j, ox3Var);
            this.d += j;
        } catch (IOException e) {
            if (this.c) {
                throw e;
            }
            this.c = true;
            throw this.f.d(false, true, e);
        }
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.a.a();
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.e) {
            return;
        }
        this.e = true;
        long j = this.b;
        if (j != -1 && this.d != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            this.a.close();
            if (this.c) {
                return;
            }
            this.c = true;
            this.f.d(false, true, null);
        } catch (IOException e) {
            if (this.c) {
                throw e;
            }
            this.c = true;
            throw this.f.d(false, true, e);
        }
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() throws IOException {
        try {
            this.a.flush();
        } catch (IOException e) {
            if (this.c) {
                throw e;
            }
            this.c = true;
            throw this.f.d(false, true, e);
        }
    }

    public final String toString() {
        return ky4.class.getSimpleName() + '(' + this.a + ')';
    }
}
