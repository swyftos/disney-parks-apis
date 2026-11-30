package com.snap.camerakit.internal;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ui1 extends ec2 implements hx {
    public final /* synthetic */ hx b;
    public final /* synthetic */ ReentrantReadWriteLock.WriteLock c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui1(hx hxVar, ReentrantReadWriteLock.WriteLock writeLock) {
        super(1);
        this.b = hxVar;
        this.c = writeLock;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j(obj, "it");
        this.b.a(obj);
        this.c.unlock();
        return u92.a;
    }
}
