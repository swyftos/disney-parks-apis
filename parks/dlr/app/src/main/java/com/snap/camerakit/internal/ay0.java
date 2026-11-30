package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ay0 extends q11 {
    public static final ub1 d = new ub1("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");
    public final va3 b;
    public final hj4 c;

    public ay0(cx0 cx0Var, va3 va3Var, hj4 hj4Var) {
        super(cx0Var);
        this.b = va3Var;
        this.c = hj4Var;
    }

    @Override // com.snap.camerakit.internal.q11, com.snap.camerakit.internal.t30
    public final void b(si siVar) {
        this.a.b(new wn0(this, siVar));
    }

    @Override // com.snap.camerakit.internal.q11, com.snap.camerakit.internal.t30
    public final void d() {
        this.a.d();
        this.b.c();
    }
}
