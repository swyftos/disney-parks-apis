package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tl4 implements Closeable {
    public static final a46 z;
    public final lv0 a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final String c;
    public int d;
    public int e;
    public boolean f;
    public final m72 g;
    public final dd1 h;
    public final dd1 i;
    public final dd1 j;
    public final r23 k;
    public long l;
    public long m;
    public long n;
    public long o;
    public final a46 p;
    public a46 q;
    public long r;
    public long s;
    public long t;
    public long u;
    public final Socket v;
    public final el0 w;
    public final l92 x;
    public final LinkedHashSet y;

    static {
        a46 a46Var = new a46();
        a46Var.b(7, 65535);
        a46Var.b(5, 16384);
        z = a46Var;
    }

    public tl4(za0 za0Var) {
        this.a = za0Var.f;
        String str = za0Var.c;
        if (str == null) {
            vc0.h("connectionName");
            throw null;
        }
        this.c = str;
        this.e = 3;
        m72 m72Var = za0Var.a;
        this.g = m72Var;
        this.h = m72Var.f();
        this.i = m72Var.f();
        this.j = m72Var.f();
        this.k = r23.a;
        a46 a46Var = new a46();
        a46Var.b(7, 16777216);
        this.p = a46Var;
        a46 a46Var2 = z;
        this.q = a46Var2;
        this.u = a46Var2.a();
        Socket socket = za0Var.b;
        if (socket == null) {
            vc0.h("socket");
            throw null;
        }
        this.v = socket;
        lk0 lk0Var = za0Var.e;
        if (lk0Var == null) {
            vc0.h("sink");
            throw null;
        }
        this.w = new el0(lk0Var);
        t41 t41Var = za0Var.d;
        if (t41Var == null) {
            vc0.h("source");
            throw null;
        }
        this.x = new l92(this, new a6(t41Var));
        this.y = new LinkedHashSet();
    }

    public final synchronized gb0 a(int i) {
        return (gb0) this.b.get(Integer.valueOf(i));
    }

    public final void b(int i, ql2 ql2Var) {
        vc0.j(ql2Var, "errorCode");
        this.h.b(new vy3(this.c + '[' + i + "] writeSynReset", this, i, ql2Var), 0L);
    }

    public final void c(int i, boolean z2, ox3 ox3Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.w.M0(z2, i, ox3Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.t;
                            j3 = this.u;
                            if (j2 >= j3) {
                                if (!this.b.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.w.c);
                j4 = iMin;
                this.t += j4;
            }
            j -= j4;
            this.w.M0(z2 && j == 0, i, ox3Var, iMin);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        n(ql2.NO_ERROR, ql2.CANCEL, null);
    }

    public final void m(ql2 ql2Var) {
        vc0.j(ql2Var, "statusCode");
        synchronized (this.w) {
            synchronized (this) {
                if (this.f) {
                    return;
                }
                this.f = true;
                this.w.c(this.d, ql2Var, bf3.a);
            }
        }
    }

    public final void n(ql2 ql2Var, ql2 ql2Var2, IOException iOException) {
        int i;
        Object[] array;
        vc0.j(ql2Var, "connectionCode");
        vc0.j(ql2Var2, "streamCode");
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            m(ql2Var);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.b.isEmpty()) {
                array = null;
            } else {
                array = this.b.values().toArray(new gb0[0]);
                this.b.clear();
            }
        }
        gb0[] gb0VarArr = (gb0[]) array;
        if (gb0VarArr != null) {
            for (gb0 gb0Var : gb0VarArr) {
                try {
                    gb0Var.d(ql2Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.w.close();
        } catch (IOException unused3) {
        }
        try {
            this.v.close();
        } catch (IOException unused4) {
        }
        this.h.e();
        this.i.e();
        this.j.e();
    }

    public final synchronized gb0 q(int i) {
        gb0 gb0Var;
        gb0Var = (gb0) this.b.remove(Integer.valueOf(i));
        notifyAll();
        return gb0Var;
    }

    public final synchronized boolean u(long j) {
        if (this.f) {
            return false;
        }
        return this.n >= this.m || j < this.o;
    }

    public final synchronized void w(long j) {
        tl4 tl4Var;
        try {
            try {
                long j2 = this.r + j;
                this.r = j2;
                long j3 = j2 - this.s;
                if (j3 >= this.p.a() / 2) {
                    tl4Var = this;
                    this.h.b(new n94(ej1.a(new StringBuilder(), this.c, "[0] windowUpdate"), tl4Var, 0, j3), 0L);
                    tl4Var.s += j3;
                } else {
                    tl4Var = this;
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }
}
