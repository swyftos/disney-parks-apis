package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ie0 extends ec2 implements hc {
    public static final ie0 b = new ie0();

    public ie0() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        wr0 wr0Var = new wr0(new ScheduledThreadPoolExecutor(1, new n91("SINGLE_SCHEDULER", -3)), new l2("SingleScheduler"));
        et4 et4Var = ts1.a;
        y22 y22Var = l40.a;
        return new jo0(wr0Var);
    }
}
