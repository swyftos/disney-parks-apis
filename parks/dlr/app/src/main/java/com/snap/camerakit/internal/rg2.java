package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rg2 extends xi4 {
    public final o31 a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final /* synthetic */ er2 c;

    public rg2(er2 er2Var, o31 o31Var) {
        this.c = er2Var;
        this.a = (o31) gt0.a(o31Var, "subchannel");
    }

    @Override // com.snap.camerakit.internal.xi4
    public final wv3 a(ab3 ab3Var) {
        if (this.b.compareAndSet(false, true)) {
            hj4 hj4VarD = this.c.f.d();
            hj4VarD.b.add((Runnable) gt0.a(new w62(this), "runnable is null"));
            hj4VarD.a();
        }
        return wv3.d;
    }
}
