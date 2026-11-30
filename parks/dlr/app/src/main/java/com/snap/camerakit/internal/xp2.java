package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xp2 extends ec2 implements hc {
    public final /* synthetic */ AtomicLong b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp2(AtomicLong atomicLong) {
        super(0);
        this.b = atomicLong;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return Long.valueOf(this.b.getAndIncrement());
    }
}
