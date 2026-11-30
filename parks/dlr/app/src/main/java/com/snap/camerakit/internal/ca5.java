package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ca5 implements ik3 {
    public final ik3 a;
    public final rl3 b;
    public final lu c = new lu();
    public boolean d;
    public boolean e;

    public ca5(ik3 ik3Var, rl3 rl3Var) {
        this.a = ik3Var;
        this.b = rl3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        lu luVar = this.c;
        luVar.getClass();
        d04.a((AtomicReference) luVar, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.d) {
            if (this.e) {
                ud0.g(th);
                return;
            } else {
                this.a.a(th);
                return;
            }
        }
        this.d = true;
        try {
            qo2 qo2Var = (qo2) this.b.a;
            if (qo2Var == null) {
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.a.a((Throwable) nullPointerException);
                return;
            }
            qo2Var.d(this);
        } catch (Throwable th2) {
            lc4.a(th2);
            this.a.a((Throwable) new xx2(Arrays.asList(th, th2)));
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.d = true;
        this.a.a();
    }
}
