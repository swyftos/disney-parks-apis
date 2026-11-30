package com.snap.camerakit.internal;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface oi5 extends Closeable {
    v91 a0(SocketAddress socketAddress, n85 n85Var, is isVar);

    ScheduledExecutorService e();
}
