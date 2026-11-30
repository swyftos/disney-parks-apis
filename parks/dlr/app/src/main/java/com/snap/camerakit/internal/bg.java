package com.snap.camerakit.internal;

import java.io.InterruptedIOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bg implements np2 {
    public final boolean a;
    public final ox3 b = new ox3();
    public boolean c;
    public final /* synthetic */ gb0 d;

    public bg(gb0 gb0Var, boolean z) {
        this.d = gb0Var;
        this.a = z;
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) {
        gb0 gb0Var = this.d;
        if (!bf3.f || !Thread.holdsLock(gb0Var)) {
            this.b.Z1(j, ox3Var);
            while (this.b.b >= 16384) {
                b(false);
            }
        } else {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gb0Var);
        }
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return this.d.l;
    }

    public final void b(boolean z) {
        long jMin;
        boolean z2;
        gb0 gb0Var = this.d;
        synchronized (gb0Var) {
            gb0Var.l.i();
            while (gb0Var.e >= gb0Var.f && !this.a && !this.c && gb0Var.g() == null) {
                try {
                    try {
                        gb0Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    gb0Var.l.l();
                    throw th;
                }
            }
            gb0Var.l.l();
            gb0Var.e();
            jMin = Math.min(gb0Var.f - gb0Var.e, this.b.b);
            gb0Var.e += jMin;
            z2 = z && jMin == this.b.b;
        }
        this.d.l.i();
        try {
            gb0 gb0Var2 = this.d;
            gb0Var2.b.c(gb0Var2.a, z2, this.b, jMin);
        } finally {
            this.d.l.l();
        }
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        gb0 gb0Var = this.d;
        if (bf3.f && Thread.holdsLock(gb0Var)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gb0Var);
        }
        gb0 gb0Var2 = this.d;
        synchronized (gb0Var2) {
            if (this.c) {
                return;
            }
            boolean z = gb0Var2.g() == null;
            gb0 gb0Var3 = this.d;
            if (!gb0Var3.j.a) {
                if (this.b.b > 0) {
                    while (this.b.b > 0) {
                        b(true);
                    }
                } else if (z) {
                    gb0Var3.b.c(gb0Var3.a, true, null, 0L);
                }
            }
            synchronized (this.d) {
                this.c = true;
            }
            this.d.b.w.flush();
            this.d.a();
        }
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() {
        gb0 gb0Var = this.d;
        if (bf3.f && Thread.holdsLock(gb0Var)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gb0Var);
        }
        gb0 gb0Var2 = this.d;
        synchronized (gb0Var2) {
            gb0Var2.e();
        }
        while (this.b.b > 0) {
            b(false);
            this.d.b.w.flush();
        }
    }
}
