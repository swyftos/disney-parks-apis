package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zv extends AtomicInteger implements ik3, gc0 {
    public static final kl h = new kl(null);
    public final ik3 a;
    public final pq2 b;
    public final gu3 c = new gu3();
    public final AtomicReference d = new AtomicReference();
    public gc0 e;
    public volatile boolean f;
    public volatile boolean g;

    public zv(ik3 ik3Var, pq2 pq2Var) {
        this.a = ik3Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        kl klVar;
        kl klVar2 = (kl) this.d.get();
        if (klVar2 != null) {
            d04.a(klVar2);
        }
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null SingleSource");
            dl1 dl1Var = (dl1) objA;
            kl klVar3 = new kl(this);
            do {
                klVar = (kl) this.d.get();
                if (klVar == h) {
                    return;
                }
            } while (!a0.d1.a(this.d, klVar, klVar3));
            dl1Var.d(klVar3);
        } catch (Throwable th) {
            lc4.a(th);
            this.e.c();
            this.d.getAndSet(h);
            a(th);
        }
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        ik3 ik3Var = this.a;
        gu3 gu3Var = this.c;
        AtomicReference atomicReference = this.d;
        int iAddAndGet = 1;
        while (!this.g) {
            if (gu3Var.get() != null) {
                gu3Var.d(ik3Var);
                return;
            }
            boolean z = this.f;
            kl klVar = (kl) atomicReference.get();
            boolean z2 = klVar == null;
            if (z && z2) {
                gu3Var.d(ik3Var);
                return;
            } else if (z2 || klVar.b == null) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                a0.d1.a(atomicReference, klVar, (Object) null);
                ik3Var.a(klVar.b);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.e, gc0Var)) {
            this.e = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.g = true;
        this.e.c();
        AtomicReference atomicReference = this.d;
        kl klVar = h;
        kl klVar2 = (kl) atomicReference.getAndSet(klVar);
        if (klVar2 != null && klVar2 != klVar) {
            d04.a(klVar2);
        }
        this.c.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.c.e(th)) {
            AtomicReference atomicReference = this.d;
            kl klVar = h;
            kl klVar2 = (kl) atomicReference.getAndSet(klVar);
            if (klVar2 != null && klVar2 != klVar) {
                d04.a(klVar2);
            }
            this.f = true;
            b();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.f = true;
        b();
    }
}
