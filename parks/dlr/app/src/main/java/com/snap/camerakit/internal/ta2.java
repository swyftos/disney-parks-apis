package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ta2 extends ec2 implements hc {
    public final /* synthetic */ ff3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta2(ff3 ff3Var) {
        super(0);
        this.b = ff3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(this.b.c, new n91("camerakit-io", 10));
        scheduledThreadPoolExecutor.setKeepAliveTime(1L, TimeUnit.MINUTES);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }
}
