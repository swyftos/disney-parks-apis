package com.snap.camerakit.internal;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes31.dex */
public interface oi5 extends Closeable {
    v91 Z(SocketAddress socketAddress, n85 n85Var, is isVar);

    ScheduledExecutorService e();
}
