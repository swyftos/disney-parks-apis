package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ye0 implements j73 {
    public final p1 a;
    public final /* synthetic */ kp0 b;

    public ye0(kp0 kp0Var, p1 p1Var) {
        this.b = kp0Var;
        this.a = p1Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        this.b.getClass();
        Object obj = this.b.b;
        if (obj == null) {
            this.a.a(new NullPointerException("The value supplied is null"));
        } else {
            this.a.b(obj);
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        this.a.c(gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        this.a.a(th);
    }
}
