package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t36 extends AtomicInteger implements ik3, gc0 {
    public static final Object h = new Object();
    public final ik3 a;
    public final pq2 b;
    public final ra3 c;
    public final int d;
    public final ConcurrentHashMap e;
    public gc0 f;
    public final AtomicBoolean g;

    public t36(ik3 ik3Var, pq2 pq2Var, int i) {
        ra3 ra3Var = oi4.a;
        this.g = new AtomicBoolean();
        this.a = ik3Var;
        this.b = pq2Var;
        this.c = ra3Var;
        this.d = i;
        this.e = new ConcurrentHashMap();
        lazySet(1);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        boolean z;
        try {
            Object objA = this.b.a(obj);
            Object obj2 = objA != null ? objA : h;
            n0 n0Var = (n0) this.e.get(obj2);
            if (n0Var != null) {
                z = false;
            } else {
                if (this.g.get()) {
                    return;
                }
                n0Var = new n0(objA, new ea(this.d, this, objA));
                this.e.put(obj2, n0Var);
                getAndIncrement();
                z = true;
            }
            try {
                this.c.getClass();
                Objects.requireNonNull(obj, "The value supplied is null");
                ea eaVar = n0Var.b;
                eaVar.b.offer(obj);
                eaVar.a();
                if (z) {
                    this.a.a(n0Var);
                    ea eaVar2 = n0Var.b;
                    if (eaVar2.h.get() == 0 && eaVar2.h.compareAndSet(0, 2)) {
                        if (objA == null) {
                            objA = h;
                        }
                        this.e.remove(objA);
                        if (decrementAndGet() == 0) {
                            this.f.c();
                        }
                        ea eaVar3 = n0Var.b;
                        eaVar3.d = true;
                        eaVar3.a();
                    }
                }
            } catch (Throwable th) {
                lc4.a(th);
                this.f.c();
                if (z) {
                    this.a.a(n0Var);
                }
                a(th);
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            this.f.c();
            a(th2);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.f, gc0Var)) {
            this.f = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.g.get();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.g.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.f.c();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        ArrayList arrayList = new ArrayList(this.e.values());
        this.e.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ea eaVar = ((n0) it.next()).b;
            eaVar.e = th;
            eaVar.d = true;
            eaVar.a();
        }
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        ArrayList arrayList = new ArrayList(this.e.values());
        this.e.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ea eaVar = ((n0) it.next()).b;
            eaVar.d = true;
            eaVar.a();
        }
        this.a.a();
    }
}
