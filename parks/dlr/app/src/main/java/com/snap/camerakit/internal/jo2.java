package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class jo2 extends AtomicReference implements gt3 {
    public lj3 a;
    public int b;

    public jo2() {
        lj3 lj3Var = new lj3(null);
        this.a = lj3Var;
        set(lj3Var);
    }

    @Override // com.snap.camerakit.internal.gt3
    public final void a() {
        lj3 lj3Var = new lj3(l.COMPLETE);
        this.a.set(lj3Var);
        this.a = lj3Var;
        this.b++;
        lj3 lj3Var2 = (lj3) get();
        if (lj3Var2.a != null) {
            lj3 lj3Var3 = new lj3(null);
            lj3Var3.lazySet(lj3Var2.get());
            set(lj3Var3);
        }
    }

    @Override // com.snap.camerakit.internal.gt3
    public final void b(k83 k83Var) {
        if (k83Var.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        do {
            lj3 lj3Var = (lj3) k83Var.c;
            if (lj3Var == null) {
                lj3Var = (lj3) get();
                k83Var.c = lj3Var;
            }
            while (true) {
                if (k83Var.d) {
                    k83Var.c = null;
                    return;
                }
                lj3 lj3Var2 = (lj3) lj3Var.get();
                if (lj3Var2 != null) {
                    Object obj = lj3Var2.a;
                    ik3 ik3Var = k83Var.b;
                    if (obj == l.COMPLETE) {
                        ik3Var.a();
                    } else if (obj instanceof ps5) {
                        ik3Var.a(((ps5) obj).a);
                    } else {
                        ik3Var.a(obj);
                        lj3Var = lj3Var2;
                    }
                    k83Var.c = null;
                    return;
                }
            }
            k83Var.c = lj3Var;
            iAddAndGet = k83Var.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.snap.camerakit.internal.gt3
    public final void a(Throwable th) {
        lj3 lj3Var = new lj3(new ps5(th));
        this.a.set(lj3Var);
        this.a = lj3Var;
        this.b++;
        lj3 lj3Var2 = (lj3) get();
        if (lj3Var2.a != null) {
            lj3 lj3Var3 = new lj3(null);
            lj3Var3.lazySet(lj3Var2.get());
            set(lj3Var3);
        }
    }

    @Override // com.snap.camerakit.internal.gt3
    public final void a(Object obj) {
        lj3 lj3Var = new lj3(obj);
        this.a.set(lj3Var);
        this.a = lj3Var;
        this.b++;
        j05 j05Var = (j05) this;
        if (j05Var.b > j05Var.c) {
            lj3 lj3Var2 = (lj3) ((lj3) j05Var.get()).get();
            j05Var.b--;
            j05Var.set(lj3Var2);
        }
    }
}
