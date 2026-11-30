package com.launchdarkly.sdk.android;

import java.io.Closeable;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
interface x1 extends Closeable {
    void O1(Runnable runnable);

    ScheduledFuture<?> X1(Runnable runnable, long j);

    ScheduledFuture<?> Y0(Runnable runnable, long j, long j2);
}
