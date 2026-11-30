package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a53 extends ec2 implements hc {
    public final /* synthetic */ ff3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a53(ff3 ff3Var) {
        super(0);
        this.b = ff3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return new ScheduledThreadPoolExecutor(this.b.d, new n91("camerakit-ui-bg", -2));
    }
}
