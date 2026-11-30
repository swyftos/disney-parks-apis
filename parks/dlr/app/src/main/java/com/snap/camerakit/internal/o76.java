package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o76 implements Runnable {
    public final /* synthetic */ wp a;
    public final /* synthetic */ ee b;

    public o76(ee eeVar, wp wpVar) {
        this.b = eeVar;
        this.a = wpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
        ee eeVar = this.b;
        hj4 hj4Var = eeVar.n.d.o;
        hj4Var.b.add((Runnable) gt0.a(new f4(eeVar), "runnable is null"));
        hj4Var.a();
    }
}
