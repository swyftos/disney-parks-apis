package com.snap.camerakit.internal;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sk2 extends ec2 implements hc {
    public final /* synthetic */ ff3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk2(ff3 ff3Var) {
        super(0);
        this.b = ff3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        this.b.getClass();
        this.b.getClass();
        return new ThreadPoolExecutor(0, IntCompanionObject.MAX_VALUE, 60L, timeUnit, synchronousQueue, new n91("camerakit-network", 10));
    }
}
