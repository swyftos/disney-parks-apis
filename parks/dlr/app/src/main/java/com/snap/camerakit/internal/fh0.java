package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fh0 implements v91 {
    @Override // com.snap.camerakit.internal.b45
    public final Runnable a(au4 au4Var) {
        return e().a(au4Var);
    }

    @Override // com.snap.camerakit.internal.b45
    public void b(lg2 lg2Var) {
        e().b(lg2Var);
    }

    @Override // com.snap.camerakit.internal.b45
    public void d(lg2 lg2Var) {
        e().d(lg2Var);
    }

    public abstract v91 e();

    public final String toString() {
        return new lx0(getClass().getSimpleName()).a(e(), "delegate").toString();
    }

    @Override // com.snap.camerakit.internal.dx0
    public final w61 a() {
        return e().a();
    }

    @Override // com.snap.camerakit.internal.v91
    public final am1 b() {
        return e().b();
    }
}
