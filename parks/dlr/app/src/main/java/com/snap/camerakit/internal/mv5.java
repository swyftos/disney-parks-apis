package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mv5 extends AtomicInteger implements ku3, at0 {
    public static final kl5 j = new kl5(null);
    public final ku3 a;
    public final su5 b;
    public final gu3 c = new gu3();
    public final AtomicLong d = new AtomicLong();
    public final AtomicReference e = new AtomicReference();
    public at0 f;
    public volatile boolean g;
    public volatile boolean h;
    public long i;

    public mv5(ku3 ku3Var, su5 su5Var) {
        this.a = ku3Var;
        this.b = su5Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        kl5 kl5Var;
        kl5 kl5Var2 = (kl5) this.e.get();
        if (kl5Var2 != null) {
            d04.a(kl5Var2);
        }
        try {
            at2 at2Var = (at2) this.b.a(obj);
            kl5 kl5Var3 = new kl5(this);
            do {
                kl5Var = (kl5) this.e.get();
                if (kl5Var == j) {
                    return;
                }
            } while (!a0.d1.a(this.e, kl5Var, kl5Var3));
            ((wj0) at2Var).i(kl5Var3);
        } catch (Throwable th) {
            lc4.a(th);
            this.f.b();
            this.e.getAndSet(j);
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.h = true;
        this.f.b();
        AtomicReference atomicReference = this.e;
        kl5 kl5Var = j;
        kl5 kl5Var2 = (kl5) atomicReference.getAndSet(kl5Var);
        if (kl5Var2 != null && kl5Var2 != kl5Var) {
            d04.a(kl5Var2);
        }
        this.c.a();
    }

    public final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        ku3 ku3Var = this.a;
        gu3 gu3Var = this.c;
        AtomicReference atomicReference = this.e;
        AtomicLong atomicLong = this.d;
        long j2 = this.i;
        int iAddAndGet = 1;
        while (!this.h) {
            if (gu3Var.get() != null) {
                gu3Var.b(ku3Var);
                return;
            }
            boolean z = this.g;
            kl5 kl5Var = (kl5) atomicReference.get();
            boolean z2 = kl5Var == null;
            if (z && z2) {
                gu3Var.b(ku3Var);
                return;
            }
            if (z2 || kl5Var.b == null || j2 == atomicLong.get()) {
                this.i = j2;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                a0.d1.a(atomicReference, kl5Var, (Object) null);
                ku3Var.a(kl5Var.b);
                j2++;
            }
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.f, at0Var)) {
            this.f = at0Var;
            this.a.d(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.c.e(th)) {
            AtomicReference atomicReference = this.e;
            kl5 kl5Var = j;
            kl5 kl5Var2 = (kl5) atomicReference.getAndSet(kl5Var);
            if (kl5Var2 != null && kl5Var2 != kl5Var) {
                d04.a(kl5Var2);
            }
            this.g = true;
            c();
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.g = true;
        c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j2) {
        vl3.b(this.d, j2);
        c();
    }
}
