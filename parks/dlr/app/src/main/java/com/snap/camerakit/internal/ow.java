package com.snap.camerakit.internal;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ow implements oi5 {
    public final vi1 a;
    public final Executor b;
    public final vi1 c;
    public final ScheduledExecutorService d;
    public final zo5 e;
    public final SSLSocketFactory f;
    public final ny2 g;
    public final int h;
    public final boolean i;
    public final m93 j;
    public final long k;
    public final int l;
    public final int m;
    public boolean n;

    public ow(vi1 vi1Var, vi1 vi1Var2, SSLSocketFactory sSLSocketFactory, ny2 ny2Var, int i, boolean z, long j, long j2, int i2, int i3, zo5 zo5Var) {
        this.a = vi1Var;
        this.b = (Executor) vi1Var.a();
        this.c = vi1Var2;
        this.d = (ScheduledExecutorService) vi1Var2.a();
        this.f = sSLSocketFactory;
        this.g = ny2Var;
        this.h = i;
        this.i = z;
        this.j = new m93(j);
        this.k = j2;
        this.l = i2;
        this.m = i3;
        this.e = (zo5) gt0.a(zo5Var, "transportTracerFactory");
    }

    @Override // com.snap.camerakit.internal.oi5
    public final v91 a0(SocketAddress socketAddress, n85 n85Var, is isVar) {
        if (this.n) {
            throw new IllegalStateException("The transport factory is closed.");
        }
        m93 m93Var = this.j;
        long j = m93Var.b.get();
        qk3 qk3Var = new qk3(this, (InetSocketAddress) socketAddress, n85Var.a, n85Var.c, n85Var.b, n85Var.d, new zl(new oz2(m93Var, j)));
        if (this.i) {
            long j2 = this.k;
            qk3Var.G = true;
            qk3Var.H = j;
            qk3Var.I = j2;
        }
        return qk3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.a.a(this.b);
        this.c.a(this.d);
    }

    @Override // com.snap.camerakit.internal.oi5
    public final ScheduledExecutorService e() {
        return this.d;
    }
}
