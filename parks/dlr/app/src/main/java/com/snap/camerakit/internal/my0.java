package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class my0 implements b03 {
    public final /* synthetic */ fj a;

    public my0(fj fjVar) {
        this.a = fjVar;
    }

    public static final dl1 d(fj fjVar, my0 my0Var, List list) {
        vc0.j(fjVar, "this$0");
        vc0.j(my0Var, "this$1");
        vc0.j(list, "$input");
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
            ArrayList arrayListJ = my0Var.j(list);
            b03 b03VarD = fjVar.a.d();
            ArrayList arrayList = new ArrayList(arrayListJ.size());
            Iterator it = arrayListJ.iterator();
            while (it.hasNext()) {
                arrayList.add(((so0) it.next()).a());
            }
            ReentrantReadWriteLock.WriteLock writeLock2 = fjVar.d.writeLock();
            vc0.i(writeLock2, "lock.writeLock()");
            c40 c40Var = new c40(my0Var, arrayListJ);
            zd0 zd0Var = new zd0(my0Var, arrayListJ);
            st stVar = rs1.a;
            return b03VarD.b(arrayList, new r81(writeLock2, c40Var), new ui1(zd0Var, writeLock2)).C(new ko0(my0Var, list));
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static ArrayList f(List list, List list2) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((st1) it.next()).a);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            st1 st1VarA = ((so0) it2.next()).a();
            if (!hashSet.contains(st1VarA.a)) {
                st1VarA = null;
            }
            if (st1VarA != null) {
                arrayList.add(st1VarA);
            }
        }
        return arrayList;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return a((List) jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final wj3 b(final List list, hc hcVar, hx hxVar) {
        vc0.j(list, "input");
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        final fj fjVar = this.a;
        return wj3.p(new f72() { // from class: com.snap.camerakit.internal.ly0
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return my0.d(fjVar, this, list);
            }
        });
    }

    @Override // com.snap.camerakit.internal.b03
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final List a(List list) {
        vc0.j(list, "input");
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
            ArrayList arrayListJ = j(list);
            h(arrayListJ);
            b03 b03VarD = fjVar.a.d();
            ArrayList arrayList = new ArrayList(arrayListJ.size());
            Iterator it = arrayListJ.iterator();
            while (it.hasNext()) {
                arrayList.add(((so0) it.next()).a());
            }
            List list2 = (List) b03VarD.a(arrayList);
            i(arrayListJ, list2);
            return f(list2, list);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ge0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            st1 st1Var = ((ge0) it.next()).b;
            if (!(st1Var.b instanceof i06)) {
                st1Var = null;
            }
            if (st1Var != null) {
                arrayList3.add(st1Var);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        lj1 lj1Var = this.a.h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        this.a.getClass();
        lj1Var.a(new ca(arrayList3, ec6.a.a(TimeUnit.NANOSECONDS), jConvert));
    }

    public final void i(ArrayList arrayList, List list) {
        fj fjVar = this.a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((so0) it.next()).a);
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet.add(((st1) it2.next()).a);
        }
        fj.c(fjVar, wy4.q(arrayList2, hashSet));
    }

    public final ArrayList j(List list) {
        Set setG;
        so0 j40Var;
        ReentrantReadWriteLock.ReadLock lock;
        if ((list instanceof Collection) && list.isEmpty()) {
            fj fjVar = this.a;
            lock = fjVar.d.readLock();
            lock.lock();
            setG = bu5.b(fjVar.h(), fjVar.g());
            lock.unlock();
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fj fjVar2 = this.a;
                    lock = fjVar2.d.readLock();
                    lock.lock();
                    try {
                        setG = bu5.b(fjVar2.h(), fjVar2.g());
                        lock.unlock();
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (((so0) it.next()) instanceof ge0) {
                    setG = this.a.g();
                }
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(bu5.b(setG, list));
        fj fjVar3 = this.a;
        Iterator it2 = linkedHashSet.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            so0 so0Var = (so0) it2.next();
            vc0.j(so0Var, "it");
            if ((so0Var instanceof ge0) && fjVar3.g.contains(so0Var.a)) {
                it2.remove();
                z = true;
            }
        }
        if (z) {
            fu0.a.a("LensLayerLensCoreTransformer", "Cannot apply lenses as they were detected as layers. Original: " + list + "; filtered: " + linkedHashSet, new Object[0]);
        }
        List listN = wy4.n(linkedHashSet, fd4.b(yi.b, lt.b));
        ArrayList arrayList = new ArrayList(listN.size());
        int i = 0;
        for (Object obj : listN) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            so0 so0Var2 = (so0) obj;
            st1 st1VarA = st1.a(so0Var2.a(), null, t95.ASYNC, null, new td2(Integer.valueOf(i), 0, 1), 3519);
            if (so0Var2 instanceof ge0) {
                j40Var = new ge0(st1VarA);
            } else {
                if (!(so0Var2 instanceof j40)) {
                    throw new vh3();
                }
                j40Var = new j40(st1VarA, ((j40) so0Var2).c);
            }
            arrayList.add(j40Var);
            i = i2;
        }
        fj.b(this.a, arrayList);
        return arrayList;
    }
}
