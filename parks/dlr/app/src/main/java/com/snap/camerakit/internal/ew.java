package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ew extends AtomicInteger implements ku3, at0 {
    public final ku3 a;
    public at0 b;
    public volatile boolean c;
    public Throwable d;
    public volatile boolean e;
    public final AtomicLong f = new AtomicLong();
    public final AtomicReference g = new AtomicReference();

    public ew(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.g.lazySet(obj);
        c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.b.b();
        if (getAndIncrement() == 0) {
            this.g.lazySet(null);
        }
    }

    public final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        ku3 ku3Var = this.a;
        AtomicLong atomicLong = this.f;
        AtomicReference atomicReference = this.g;
        int iAddAndGet = 1;
        do {
            long j = 0;
            while (true) {
                if (j == atomicLong.get()) {
                    break;
                }
                boolean z = this.c;
                Object andSet = atomicReference.getAndSet(null);
                boolean z2 = andSet == null;
                if (this.e) {
                    atomicReference.lazySet(null);
                    return;
                }
                if (z) {
                    Throwable th = this.d;
                    if (th != null) {
                        atomicReference.lazySet(null);
                        ku3Var.a(th);
                        return;
                    } else if (z2) {
                        ku3Var.a();
                        return;
                    }
                }
                if (z2) {
                    break;
                }
                ku3Var.a(andSet);
                j++;
            }
            if (j == atomicLong.get()) {
                boolean z3 = this.c;
                boolean z4 = atomicReference.get() == null;
                if (this.e) {
                    atomicReference.lazySet(null);
                    return;
                }
                if (z3) {
                    Throwable th2 = this.d;
                    if (th2 != null) {
                        atomicReference.lazySet(null);
                        ku3Var.a(th2);
                        return;
                    } else if (z4) {
                        ku3Var.a();
                        return;
                    }
                }
            }
            if (j != 0) {
                vl3.d(atomicLong, j);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.d(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.d = th;
        this.c = true;
        c();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.c = true;
        c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this.f, j);
            c();
        }
    }
}
