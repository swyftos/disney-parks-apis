package com.launchdarkly.sdk.android;

import java.io.Closeable;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes3.dex */
interface x1 extends Closeable {
    void D1(Runnable runnable);

    ScheduledFuture<?> M1(Runnable runnable, long j);

    ScheduledFuture<?> W0(Runnable runnable, long j, long j2);
}
