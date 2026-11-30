package com.launchdarkly.sdk.android;

import java.io.Closeable;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
interface x1 extends Closeable {
    void K1(Runnable runnable);

    ScheduledFuture<?> S1(Runnable runnable, long j);

    ScheduledFuture<?> Z0(Runnable runnable, long j, long j2);
}
