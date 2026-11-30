package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vh implements au4 {
    public final hh5 a;
    public boolean b = false;
    public final /* synthetic */ x20 c;

    public vh(x20 x20Var, hh5 hh5Var) {
        this.c = x20Var;
        this.a = hh5Var;
    }

    @Override // com.snap.camerakit.internal.au4
    public final void a(boolean z) {
        x20 x20Var = this.c;
        hh5 hh5Var = this.a;
        hj4 hj4Var = x20Var.l;
        hj4Var.b.add((Runnable) gt0.a(new mn4(x20Var, hh5Var, z), "runnable is null"));
        hj4Var.a();
    }

    @Override // com.snap.camerakit.internal.au4
    public final am1 b(am1 am1Var) {
        Iterator it = this.c.k.iterator();
        if (!it.hasNext()) {
            return am1Var;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // com.snap.camerakit.internal.au4
    public final void d(lg2 lg2Var) {
        iq3 iq3Var = this.c.j;
        uf3 uf3Var = uf3.INFO;
        w61 w61VarA = this.a.e().a();
        this.c.getClass();
        iq3Var.b(uf3Var, "{0} SHUTDOWN with {1}", w61VarA, x20.h(lg2Var));
        this.b = true;
        hj4 hj4Var = this.c.l;
        hj4Var.b.add((Runnable) gt0.a(new za6(this, lg2Var), "runnable is null"));
        hj4Var.a();
    }

    @Override // com.snap.camerakit.internal.au4
    public final void a() {
        gt0.f("transportShutdown() must be called before transportTerminated().", this.b);
        this.c.j.b(uf3.INFO, "{0} Terminated", this.a.e().a());
        lh lhVar = this.c.h;
        lh.a(lhVar.c, this.a);
        x20 x20Var = this.c;
        hh5 hh5Var = this.a;
        hj4 hj4Var = x20Var.l;
        hj4Var.b.add((Runnable) gt0.a(new mn4(x20Var, hh5Var, false), "runnable is null"));
        hj4Var.a();
        Iterator it = this.c.k.iterator();
        if (!it.hasNext()) {
            hj4 hj4Var2 = this.c.l;
            hj4Var2.b.add((Runnable) gt0.a(new s7(this), "runnable is null"));
            hj4Var2.a();
            return;
        }
        if (it.next() == null) {
            this.a.e().b();
            throw null;
        }
        throw new ClassCastException();
    }

    @Override // com.snap.camerakit.internal.au4
    public final void b() {
        this.c.j.a(uf3.INFO, "READY");
        hj4 hj4Var = this.c.l;
        hj4Var.b.add((Runnable) gt0.a(new h16(this), "runnable is null"));
        hj4Var.a();
    }
}
