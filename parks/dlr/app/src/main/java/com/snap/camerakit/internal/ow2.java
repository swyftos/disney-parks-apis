package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ow2 extends AtomicReference implements ku3, at0, gc0 {
    public final mo2 a;
    public final mo2 b;
    public final jw1 c;
    public final tt3 d;

    public ow2(mo2 mo2Var, mo2 mo2Var2, tt3 tt3Var) {
        jw1 jw1Var = oi4.c;
        this.a = mo2Var;
        this.b = mo2Var2;
        this.c = jw1Var;
        this.d = tt3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (o()) {
            return;
        }
        try {
            this.a.accept(obj);
        } catch (Throwable th) {
            lc4.a(th);
            ((at0) get()).b();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        xc1.a(this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        xc1.a(this);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a((AtomicReference) this, at0Var)) {
            try {
                this.d.getClass();
                a(LongCompanionObject.MAX_VALUE);
            } catch (Throwable th) {
                lc4.a(th);
                at0Var.b();
                a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        Object obj = get();
        xc1 xc1Var = xc1.CANCELLED;
        if (obj != xc1Var) {
            lazySet(xc1Var);
            try {
                this.b.accept(th);
                return;
            } catch (Throwable th2) {
                lc4.a(th2);
                ud0.g(new xx2(Arrays.asList(th, th2)));
                return;
            }
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        Object obj = get();
        xc1 xc1Var = xc1.CANCELLED;
        if (obj != xc1Var) {
            lazySet(xc1Var);
            try {
                this.c.getClass();
            } catch (Throwable th) {
                lc4.a(th);
                ud0.g(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        ((at0) get()).a(j);
    }
}
