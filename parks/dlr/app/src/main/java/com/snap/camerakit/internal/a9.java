package com.snap.camerakit.internal;

import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a9 implements b03 {
    public final /* synthetic */ fj a;

    public a9(fj fjVar) {
        this.a = fjVar;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        Set set = (Set) obj;
        vc0.j(set, "input");
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        b03 b03VarB = this.a.a.b();
        ReentrantReadWriteLock.WriteLock writeLock = this.a.d.writeLock();
        vc0.i(writeLock, "lock.writeLock()");
        k kVar = new k(this.a);
        st stVar = rs1.a;
        return b03VarB.b(set, new r81(writeLock, ty0.b), new ui1(kVar, writeLock));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return (Set) a((Set) jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "input");
        fj fjVar = this.a;
        ReentrantReadWriteLock reentrantReadWriteLock = fjVar.d;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Set set2 = (Set) fjVar.a.b().a(set);
            fj.c(fjVar, set2);
            if (fjVar.h().isEmpty()) {
                fjVar.h.a(up0.a);
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            return set2;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
