package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gb0 {
    public final int a;
    public final tl4 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final qq i;
    public final bg j;
    public final z00 k;
    public final z00 l;
    public ql2 m;
    public IOException n;

    public gb0(int i, tl4 tl4Var, boolean z, boolean z2, ff ffVar) {
        vc0.j(tl4Var, "connection");
        this.a = i;
        this.b = tl4Var;
        this.f = tl4Var.q.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new qq(this, tl4Var.p.a(), z2);
        this.j = new bg(this, z);
        this.k = new z00(this);
        this.l = new z00(this);
        if (ffVar == null) {
            if (!i()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (i()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(ffVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    public final void a() {
        boolean z;
        boolean zJ;
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                qq qqVar = this.i;
                if (qqVar.b || !qqVar.e) {
                    z = false;
                } else {
                    bg bgVar = this.j;
                    if (bgVar.a || bgVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zJ = j();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            d(ql2.CANCEL, null);
        } else {
            if (zJ) {
                return;
            }
            this.b.q(this.a);
        }
    }

    public final void b(ff ffVar, boolean z) {
        boolean zJ;
        vc0.j(ffVar, "headers");
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(ffVar);
                }
                if (z) {
                    this.i.b = true;
                }
                zJ = j();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zJ) {
            return;
        }
        this.b.q(this.a);
    }

    public final synchronized void c(ql2 ql2Var) {
        vc0.j(ql2Var, "errorCode");
        if (this.m == null) {
            this.m = ql2Var;
            notifyAll();
        }
    }

    public final void d(ql2 ql2Var, IOException iOException) {
        vc0.j(ql2Var, "rstStatusCode");
        if (f(ql2Var, iOException)) {
            tl4 tl4Var = this.b;
            int i = this.a;
            tl4Var.getClass();
            tl4Var.w.b(i, ql2Var);
        }
    }

    public final void e() throws IOException {
        bg bgVar = this.j;
        if (bgVar.c) {
            throw new IOException("stream closed");
        }
        if (bgVar.a) {
            throw new IOException("stream finished");
        }
        if (this.m != null) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            ql2 ql2Var = this.m;
            vc0.d(ql2Var);
            throw new tw1(ql2Var);
        }
    }

    public final boolean f(ql2 ql2Var, IOException iOException) {
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.m != null) {
                return false;
            }
            this.m = ql2Var;
            this.n = iOException;
            notifyAll();
            if (this.i.b && this.j.a) {
                return false;
            }
            this.b.q(this.a);
            return true;
        }
    }

    public final synchronized ql2 g() {
        return this.m;
    }

    public final bg h() {
        synchronized (this) {
            if (!this.h && !i()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean i() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean j() {
        try {
            if (this.m != null) {
                return false;
            }
            qq qqVar = this.i;
            if (qqVar.b || qqVar.e) {
                bg bgVar = this.j;
                if ((bgVar.a || bgVar.c) && this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ff k() throws IOException {
        Object objRemoveFirst;
        this.k.i();
        while (this.g.isEmpty() && this.m == null) {
            try {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            } catch (Throwable th) {
                this.k.l();
                throw th;
            }
        }
        this.k.l();
        if (this.g.isEmpty()) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            ql2 ql2Var = this.m;
            vc0.d(ql2Var);
            throw new tw1(ql2Var);
        }
        objRemoveFirst = this.g.removeFirst();
        vc0.i(objRemoveFirst, "headersQueue.removeFirst()");
        return (ff) objRemoveFirst;
    }
}
