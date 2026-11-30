package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fj implements ao2, zq4 {
    public final ao2 a;
    public final b56 b;
    public final my0 c;
    public final ReentrantReadWriteLock d;
    public final LinkedHashSet e;
    public final LinkedHashSet f;
    public final Set g;
    public final lj1 h;
    public final fk1 i;
    public final h24 j;

    public fj(ao2 ao2Var, b56 b56Var, y22 y22Var) {
        vc0.j(ao2Var, "delegate");
        vc0.j(y22Var, "lifecycleScheduler");
        this.a = ao2Var;
        this.b = b56Var;
        this.c = new my0(this);
        this.d = new ReentrantReadWriteLock(true);
        this.e = new LinkedHashSet();
        this.f = new LinkedHashSet();
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        vc0.i(setNewSetFromMap, "newSetFromMap(ConcurrentHashMap())");
        this.g = setNewSetFromMap;
        lj1 lj1VarA = l15.a();
        this.h = lj1VarA;
        this.i = ao2Var.c().e(new tc4(this)).w(lj1VarA.I(y22Var)).f0().r0().B0();
        this.j = new h24(this);
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "actions");
        return bd4Var.y(new xw2(this));
    }

    @Override // com.snap.camerakit.internal.ao2
    public final b03 b() {
        return new a9(this);
    }

    @Override // com.snap.camerakit.internal.ao2
    public final bd4 c() {
        return this.i;
    }

    @Override // com.snap.camerakit.internal.ao2
    public final b03 d() {
        return this.j;
    }

    @Override // com.snap.camerakit.internal.ao2
    public final b03 e() {
        return new p26(this);
    }

    @Override // com.snap.camerakit.internal.ao2
    public final b03 f() {
        return new mr3(this);
    }

    public final Set g() {
        ReentrantReadWriteLock.ReadLock lock = this.d.readLock();
        lock.lock();
        try {
            return wy4.r(this.e);
        } finally {
            lock.unlock();
        }
    }

    public final Set h() {
        ReentrantReadWriteLock.ReadLock lock = this.d.readLock();
        lock.lock();
        try {
            return wy4.r(this.f);
        } finally {
            lock.unlock();
        }
    }

    public static final void b(fj fjVar, ArrayList arrayList) {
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
            fjVar.e.clear();
            fjVar.f.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                so0 so0Var = (so0) it.next();
                if (so0Var instanceof ge0) {
                    fjVar.f.add(so0Var);
                } else if (so0Var instanceof j40) {
                    fjVar.e.add(so0Var);
                }
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static final boolean c(fj fjVar, Collection collection) {
        boolean z;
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
            Set setR = wy4.r(collection);
            LinkedHashSet linkedHashSet = fjVar.e;
            vc0.j(linkedHashSet, "<this>");
            Iterator it = linkedHashSet.iterator();
            boolean z2 = false;
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                j40 j40Var = (j40) it.next();
                vc0.j(j40Var, "it");
                if (setR.contains(j40Var.b.a)) {
                    it.remove();
                    z2 = true;
                }
            }
            LinkedHashSet linkedHashSet2 = fjVar.f;
            vc0.j(linkedHashSet2, "<this>");
            Iterator it2 = linkedHashSet2.iterator();
            boolean z3 = false;
            while (it2.hasNext()) {
                ge0 ge0Var = (ge0) it2.next();
                vc0.j(ge0Var, "it");
                if (setR.contains(ge0Var.b.a)) {
                    it2.remove();
                    z3 = true;
                }
            }
            if (!z2 && !z3) {
                z = false;
            }
            return z;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.snap.camerakit.internal.ao2
    public final b03 a() {
        return new s85(this);
    }
}
