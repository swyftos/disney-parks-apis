package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b2 extends AtomicReference implements p1 {
    public final tb a;
    public volatile Object b;

    public b2(tb tbVar) {
        this.a = tbVar;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        tb tbVar = this.a;
        if (!a0.d1.a(tbVar.e, this, (Object) null)) {
            ud0.g(th);
            return;
        }
        if (tbVar.c.e(th)) {
            tbVar.f.b();
            AtomicReference atomicReference = tbVar.e;
            b2 b2Var = tb.j;
            b2 b2Var2 = (b2) atomicReference.getAndSet(b2Var);
            if (b2Var2 != null && b2Var2 != b2Var) {
                d04.a(b2Var2);
            }
            tbVar.c();
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.b = obj;
        this.a.c();
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }
}
