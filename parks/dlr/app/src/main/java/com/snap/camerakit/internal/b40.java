package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b40 implements Runnable {
    public final lu a;
    public final Runnable b;
    public final /* synthetic */ yd0 c;

    public b40(yd0 yd0Var, lu luVar, Runnable runnable) {
        this.c = yd0Var;
        this.a = luVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d04.a((AtomicReference) this.a, this.c.c(this.b));
    }
}
