package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ov extends AtomicReference implements ku3 {
    public final /* synthetic */ x50 a;

    public ov(x50 x50Var) {
        this.a = x50Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        at0 at0Var = (at0) get();
        xc1 xc1Var = xc1.CANCELLED;
        if (at0Var != xc1Var) {
            lazySet(xc1Var);
            at0Var.b();
            x50 x50Var = this.a;
            x50Var.b.b(x50Var);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this, at0Var)) {
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (((at0) get()) != xc1.CANCELLED) {
            this.a.a.a(th);
        } else {
            ud0.g(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (((at0) get()) != xc1.CANCELLED) {
            x50 x50Var = this.a;
            x50Var.b.b(x50Var);
        }
    }
}
