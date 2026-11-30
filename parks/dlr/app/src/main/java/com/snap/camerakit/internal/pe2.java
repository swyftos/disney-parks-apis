package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pe2 implements ik3, at0 {
    public final ku3 a;
    public gc0 b;

    public pe2(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        this.b = gc0Var;
        this.a.d(this);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }
}
