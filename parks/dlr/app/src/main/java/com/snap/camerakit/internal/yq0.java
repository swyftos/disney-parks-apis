package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yq0 implements ik3 {
    public final lg0 a;
    public final iv3 b;
    public volatile boolean c;
    public Throwable d;
    public final AtomicReference e = new AtomicReference();

    public yq0(lg0 lg0Var, int i) {
        this.a = lg0Var;
        this.b = new iv3(i);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.b.offer(obj);
        this.a.l();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this.e, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        this.d = th;
        this.c = true;
        this.a.l();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.c = true;
        this.a.l();
    }
}
