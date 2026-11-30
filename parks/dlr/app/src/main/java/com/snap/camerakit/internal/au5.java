package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class au5 implements ik3, gc0 {
    public final ik3 a;
    public final pq2 b;
    public gc0 c;

    public au5(ik3 ik3Var, pq2 pq2Var) {
        this.a = ik3Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        try {
            Object objA = this.b.a(th);
            if (objA != null) {
                this.a.a(objA);
                this.a.a();
            } else {
                NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                nullPointerException.initCause(th);
                this.a.a((Throwable) nullPointerException);
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            this.a.a((Throwable) new xx2(Arrays.asList(th, th2)));
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.a.a();
    }
}
