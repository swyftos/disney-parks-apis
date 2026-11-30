package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lo extends m53 {
    public final String b;
    public final /* synthetic */ wn1 d;
    public final AtomicReference a = new AtomicReference(wn1.i0);
    public final rt4 c = new rt4(this);

    public lo(wn1 wn1Var, String str) {
        this.d = wn1Var;
        this.b = (String) gt0.a(str, "authority");
    }

    @Override // com.snap.camerakit.internal.m53
    public final nd0 e(rp3 rp3Var, v41 v41Var) {
        Object obj = this.a.get();
        in5 in5Var = wn1.i0;
        if (obj != in5Var) {
            return h(rp3Var, v41Var);
        }
        hj4 hj4Var = this.d.o;
        hj4Var.b.add((Runnable) gt0.a(new rd5(this), "runnable is null"));
        hj4Var.a();
        if (this.a.get() != in5Var) {
            return h(rp3Var, v41Var);
        }
        if (this.d.I.get()) {
            return new pn5();
        }
        ee eeVar = new ee(this, x42.c(), rp3Var, v41Var);
        hj4 hj4Var2 = this.d.o;
        hj4Var2.b.add((Runnable) gt0.a(new ux5(this, eeVar), "runnable is null"));
        hj4Var2.a();
        return eeVar;
    }

    @Override // com.snap.camerakit.internal.m53
    public final String f() {
        return this.b;
    }

    public final void g(r20 r20Var) {
        LinkedHashSet linkedHashSet;
        r20 r20Var2 = (r20) this.a.get();
        this.a.set(r20Var);
        if (r20Var2 != wn1.i0 || (linkedHashSet = this.d.D) == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((ee) it.next()).i();
        }
    }

    public final nd0 h(rp3 rp3Var, v41 v41Var) {
        r20 r20Var = (r20) this.a.get();
        if (r20Var == null) {
            return this.c.e(rp3Var, v41Var);
        }
        if (!(r20Var instanceof w74)) {
            return new on1(r20Var, this.c, this.d.j, rp3Var, v41Var);
        }
        dk4 dk4Var = ((w74) r20Var).b;
        dx3 dx3Var = (dx3) dk4Var.b.get(rp3Var.b);
        if (dx3Var == null) {
            dx3Var = (dx3) dk4Var.c.get(rp3Var.c);
        }
        if (dx3Var == null) {
            dx3Var = dk4Var.a;
        }
        if (dx3Var != null) {
            v41Var = v41Var.b(dx3.g, dx3Var);
        }
        return this.c.e(rp3Var, v41Var);
    }
}
