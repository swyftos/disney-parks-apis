package com.snap.camerakit.internal;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p26 implements b03 {
    public final /* synthetic */ fj a;

    public p26(fj fjVar) {
        this.a = fjVar;
    }

    public static final dl1 d(fj fjVar, hx hxVar) {
        vc0.j(fjVar, "this$0");
        vc0.j(hxVar, "$onFinished");
        Set setH = fjVar.h();
        HashSet hashSet = new HashSet();
        Iterator it = setH.iterator();
        while (it.hasNext()) {
            hashSet.add(((ge0) it.next()).a);
        }
        b03 b03VarB = fjVar.a.b();
        ReentrantReadWriteLock.WriteLock writeLock = fjVar.d.writeLock();
        vc0.i(writeLock, "lock.writeLock()");
        si5 si5Var = new si5(fjVar, hxVar);
        st stVar = rs1.a;
        return b03VarB.b(hashSet, new r81(writeLock, ty0.b), new ui1(si5Var, writeLock)).C(os5.a);
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, final hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        final fj fjVar = this.a;
        return wj3.p(new f72() { // from class: com.snap.camerakit.internal.o26
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return p26.d(fjVar, hxVar);
            }
        });
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return (Boolean) a(jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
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
            Set setH = fjVar.h();
            HashSet hashSet = new HashSet();
            Iterator it = setH.iterator();
            while (it.hasNext()) {
                hashSet.add(((ge0) it.next()).a);
            }
            Set set = (Set) fjVar.a.b().a(hashSet);
            fj.c(fjVar, set);
            if (fjVar.h().isEmpty()) {
                fjVar.h.a(up0.a);
            }
            return Boolean.valueOf(!set.isEmpty());
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
