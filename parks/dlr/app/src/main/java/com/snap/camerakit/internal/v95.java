package com.snap.camerakit.internal;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v95 implements ku3, gc0 {
    public final ik3 a;
    public at0 b;

    public v95(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.b();
        this.b = xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.c(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b == xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }
}
