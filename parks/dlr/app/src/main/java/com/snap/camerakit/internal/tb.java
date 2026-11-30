package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tb extends AtomicInteger implements ku3, at0 {
    public static final b2 j = new b2(null);
    public final ku3 a;
    public final pq2 b;
    public final gu3 c = new gu3();
    public final AtomicLong d = new AtomicLong();
    public final AtomicReference e = new AtomicReference();
    public at0 f;
    public volatile boolean g;
    public volatile boolean h;
    public long i;

    public tb(ku3 ku3Var, pq2 pq2Var) {
        this.a = ku3Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        b2 b2Var;
        b2 b2Var2 = (b2) this.e.get();
        if (b2Var2 != null) {
            d04.a(b2Var2);
        }
        try {
            Object objA = this.b.a(obj);
            Objects.requireNonNull(objA, "The mapper returned a null SingleSource");
            dl1 dl1Var = (dl1) objA;
            b2 b2Var3 = new b2(this);
            do {
                b2Var = (b2) this.e.get();
                if (b2Var == j) {
                    return;
                }
            } while (!a0.d1.a(this.e, b2Var, b2Var3));
            dl1Var.d(b2Var3);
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
        b2 b2Var = j;
        b2 b2Var2 = (b2) atomicReference.getAndSet(b2Var);
        if (b2Var2 != null && b2Var2 != b2Var) {
            d04.a(b2Var2);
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
            b2 b2Var = (b2) atomicReference.get();
            boolean z2 = b2Var == null;
            if (z && z2) {
                gu3Var.b(ku3Var);
                return;
            }
            if (z2 || b2Var.b == null || j2 == atomicLong.get()) {
                this.i = j2;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                a0.d1.a(atomicReference, b2Var, (Object) null);
                ku3Var.a(b2Var.b);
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
            b2 b2Var = j;
            b2 b2Var2 = (b2) atomicReference.getAndSet(b2Var);
            if (b2Var2 != null && b2Var2 != b2Var) {
                d04.a(b2Var2);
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
