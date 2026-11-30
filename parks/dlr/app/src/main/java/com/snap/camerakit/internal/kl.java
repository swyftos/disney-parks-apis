package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kl extends AtomicReference implements p1 {
    public final zv a;
    public volatile Object b;

    public kl(zv zvVar) {
        this.a = zvVar;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        zv zvVar = this.a;
        if (!a0.d1.a(zvVar.d, this, (Object) null)) {
            ud0.g(th);
            return;
        }
        if (zvVar.c.e(th)) {
            zvVar.e.c();
            AtomicReference atomicReference = zvVar.d;
            kl klVar = zv.h;
            kl klVar2 = (kl) atomicReference.getAndSet(klVar);
            if (klVar2 != null && klVar2 != klVar) {
                d04.a(klVar2);
            }
            zvVar.b();
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.b = obj;
        this.a.b();
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }
}
