package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ah4 implements np2 {
    public final vx2 c;
    public final i63 d;
    public np2 i;
    public Socket j;
    public boolean k;
    public int l;
    public int m;
    public final Object a = new Object();
    public final ox3 b = new ox3();
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public final int e = 10000;

    public ah4(vx2 vx2Var, qk3 qk3Var) {
        this.c = (vx2) gt0.a(vx2Var, "executor");
        this.d = qk3Var;
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) throws IOException {
        if (this.h) {
            throw new IOException("closed");
        }
        l25.a.getClass();
        try {
            synchronized (this.a) {
                try {
                    this.b.Z1(j, ox3Var);
                    int i = this.m + this.l;
                    this.m = i;
                    boolean z = false;
                    this.l = 0;
                    if (this.k || i <= this.e) {
                        if (!this.f && !this.g && this.b.V() > 0) {
                            this.f = true;
                        }
                        return;
                    }
                    this.k = true;
                    z = true;
                    if (!z) {
                        this.c.execute(new hz2(this));
                        return;
                    }
                    try {
                        this.j.close();
                    } catch (IOException e) {
                        ((qk3) this.d).m(e);
                    }
                    l25.a.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                l25.a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // com.snap.camerakit.internal.np2
    public final mc3 a() {
        return mc3.d;
    }

    public final void b(ya5 ya5Var, Socket socket) {
        gt0.f("AsyncSink's becomeConnected should only be called once.", this.i == null);
        this.i = ya5Var;
        this.j = socket;
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.c.execute(new ek3(this));
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() throws IOException {
        if (this.h) {
            throw new IOException("closed");
        }
        l25.a.getClass();
        try {
            synchronized (this.a) {
                try {
                    if (this.g) {
                        return;
                    }
                    this.g = true;
                    this.c.execute(new c93(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                l25.a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
