package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ku implements ik3, gc0 {
    public final ik3 a;
    public final long b;
    public final TimeUnit c;
    public final ms1 d;
    public gc0 e;

    public ku(ik3 ik3Var, long j, TimeUnit timeUnit, ms1 ms1Var) {
        this.a = ik3Var;
        this.b = j;
        this.c = timeUnit;
        this.d = ms1Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.d.b(new uj(this, obj), this.b, this.c);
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
        return this.d.o();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.d.b(new q9(this, th), 0L, this.c);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.d.b(new z(this), this.b, this.c);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.e.c();
        this.d.c();
    }
}
