package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x83 implements ku3, at0 {
    public final ku3 a;
    public at0 b;

    public x83(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        this.b.a(j);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.b.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.d(this);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.a.a();
    }
}
