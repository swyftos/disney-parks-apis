package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ax extends nd0 {
    @Override // com.snap.camerakit.internal.nd0
    public final void a() {
        f().a();
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void b(int i) {
        f().b(i);
    }

    @Override // com.snap.camerakit.internal.nd0
    public void c(p30 p30Var, jg1 jg1Var) {
        f().c(p30Var, jg1Var);
    }

    @Override // com.snap.camerakit.internal.nd0
    public void d(Object obj) {
        f().d(obj);
    }

    @Override // com.snap.camerakit.internal.nd0
    public void e(String str, Throwable th) {
        f().e(str, th);
    }

    public abstract nd0 f();

    public final String toString() {
        return new lx0(getClass().getSimpleName()).a(f(), "delegate").toString();
    }
}
