package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s85 implements b03 {
    public final /* synthetic */ fj a;

    public s85(fj fjVar) {
        this.a = fjVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0090 A[LOOP:1: B:22:0x008e->B:23:0x0090, LOOP_END] */
    public static final dl1 d(fj fjVar, tb0 tb0Var, hc hcVar, hx hxVar) {
        wj3 wj3VarB;
        vc0.j(fjVar, "this$0");
        vc0.j(tb0Var, "$input");
        vc0.j(hcVar, "$onStarted");
        vc0.j(hxVar, "$onFinished");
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
            if (!setH.isEmpty()) {
                Iterator it = setH.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (vc0.f(((ge0) it.next()).a, tb0Var)) {
                            b03 b03VarA = fjVar.a.a();
                            ReentrantReadWriteLock.WriteLock writeLock2 = fjVar.d.writeLock();
                            vc0.i(writeLock2, "lock.writeLock()");
                            to4 to4Var = new to4(hcVar);
                            sy4 sy4Var = new sy4(fjVar, tb0Var, hxVar);
                            st stVar = rs1.a;
                            wj3VarB = b03VarA.b(tb0Var, new r81(writeLock2, to4Var), new ui1(sy4Var, writeLock2));
                            break;
                        }
                    }
                }
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                return wj3VarB;
            }
            wj3VarB = wj3.m(u92.a);
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            return wj3VarB;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        a((tb0) jfVar);
        return u92.a;
    }

    @Override // com.snap.camerakit.internal.b03
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final qa5 b(final tb0 tb0Var, final hc hcVar, final hx hxVar) {
        vc0.j(tb0Var, "input");
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        final fj fjVar = this.a;
        return wj3.p(new f72() { // from class: com.snap.camerakit.internal.r85
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return s85.d(fjVar, tb0Var, hcVar, hxVar);
            }
        });
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        tb0 tb0Var = (tb0) obj;
        vc0.j(tb0Var, "input");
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
            if (!setH.isEmpty()) {
                Iterator it = setH.iterator();
                while (it.hasNext()) {
                    if (vc0.f(((ge0) it.next()).a, tb0Var)) {
                        Set setSingleton = Collections.singleton(tb0Var);
                        vc0.i(setSingleton, "singleton(element)");
                        fj.c(fjVar, setSingleton);
                        fjVar.a.a().a(tb0Var);
                        if (!fjVar.h().isEmpty()) {
                            break;
                        }
                        fjVar.h.a(up0.a);
                        break;
                    }
                }
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            return u92.a;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
