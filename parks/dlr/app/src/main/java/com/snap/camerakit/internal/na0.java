package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class na0 implements oi5 {
    public final oi5 a;
    public final Executor b;

    public na0(ow owVar, r72 r72Var) {
        this.a = owVar;
        this.b = r72Var;
    }

    @Override // com.snap.camerakit.internal.oi5
    public final v91 a0(SocketAddress socketAddress, n85 n85Var, is isVar) {
        return new j00(this, this.a.a0(socketAddress, n85Var, isVar), n85Var.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // com.snap.camerakit.internal.oi5
    public final ScheduledExecutorService e() {
        return this.a.e();
    }
}
