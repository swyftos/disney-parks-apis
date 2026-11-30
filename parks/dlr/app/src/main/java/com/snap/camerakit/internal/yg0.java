package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yg0 extends AtomicReference implements ku3 {
    public final /* synthetic */ lr0 a;

    public yg0(lr0 lr0Var) {
        this.a = lr0Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        xc1.a(this);
        a();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this, at0Var)) {
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        xc1.a(this.a.c);
        lr0 lr0Var = this.a;
        ku3 ku3Var = lr0Var.a;
        gu3 gu3Var = lr0Var.d;
        if (gu3Var.e(th) && lr0Var.getAndIncrement() == 0) {
            gu3Var.b(ku3Var);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        xc1.a(this.a.c);
        lr0 lr0Var = this.a;
        ku3 ku3Var = lr0Var.a;
        gu3 gu3Var = lr0Var.d;
        if (lr0Var.getAndIncrement() == 0) {
            gu3Var.b(ku3Var);
        }
    }
}
