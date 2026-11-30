package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qq implements f25 {
    public final long a;
    public boolean b;
    public final ox3 c = new ox3();
    public final ox3 d = new ox3();
    public boolean e;
    public final /* synthetic */ gb0 f;

    public qq(gb0 gb0Var, long j, boolean z) {
        this.f = gb0Var;
        this.a = j;
        this.b = z;
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.f.k;
    }

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws Throwable {
        Throwable tw1Var;
        long j2;
        long jC2;
        boolean z;
        vc0.j(ox3Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        do {
            gb0 gb0Var = this.f;
            synchronized (gb0Var) {
                gb0Var.k.i();
                try {
                    if (gb0Var.g() == null || this.b) {
                        tw1Var = null;
                    } else {
                        tw1Var = gb0Var.n;
                        if (tw1Var == null) {
                            ql2 ql2VarG = gb0Var.g();
                            vc0.d(ql2VarG);
                            tw1Var = new tw1(ql2VarG);
                        }
                    }
                    if (this.e) {
                        throw new IOException("stream closed");
                    }
                    ox3 ox3Var2 = this.d;
                    long j3 = ox3Var2.b;
                    if (j3 > 0) {
                        jC2 = ox3Var2.c2(Math.min(j, j3), ox3Var);
                        long j4 = gb0Var.c + jC2;
                        gb0Var.c = j4;
                        j2 = -1;
                        long j5 = j4 - gb0Var.d;
                        if (tw1Var == null && j5 >= gb0Var.b.p.a() / 2) {
                            tl4 tl4Var = gb0Var.b;
                            int i = gb0Var.a;
                            tl4Var.h.b(new n94(tl4Var.c + '[' + i + "] windowUpdate", tl4Var, i, j5), 0L);
                            gb0Var.d = gb0Var.c;
                        }
                    } else {
                        j2 = -1;
                        if (this.b || tw1Var != null) {
                            jC2 = -1;
                        } else {
                            try {
                                gb0Var.wait();
                                z = true;
                                jC2 = -1;
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        gb0Var.k.l();
                    }
                    z = false;
                    gb0Var.k.l();
                } catch (Throwable th) {
                    gb0Var.k.l();
                    throw th;
                }
            }
        } while (z);
        if (jC2 != j2) {
            return jC2;
        }
        if (tw1Var == null) {
            return j2;
        }
        throw tw1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        gb0 gb0Var = this.f;
        synchronized (gb0Var) {
            this.e = true;
            ox3 ox3Var = this.d;
            j = ox3Var.b;
            ox3Var.v0(j);
            gb0Var.notifyAll();
        }
        if (j > 0) {
            gb0 gb0Var2 = this.f;
            if (bf3.f && Thread.holdsLock(gb0Var2)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gb0Var2);
            }
            this.f.b.w(j);
        }
        this.f.a();
    }
}
