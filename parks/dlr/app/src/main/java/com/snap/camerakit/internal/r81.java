package com.snap.camerakit.internal;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r81 extends ec2 implements hc {
    public final /* synthetic */ ReentrantReadWriteLock.WriteLock b;
    public final /* synthetic */ hc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r81(ReentrantReadWriteLock.WriteLock writeLock, hc hcVar) {
        super(0);
        this.b = writeLock;
        this.c = hcVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        this.b.lock();
        this.c.a();
        return u92.a;
    }
}
