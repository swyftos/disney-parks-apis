package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i80 extends xi4 {
    public final rs0 a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final /* synthetic */ rs0 c;

    public i80(rs0 rs0Var, rs0 rs0Var2) {
        this.c = rs0Var;
        this.a = (rs0) gt0.a(rs0Var2, "pickFirstLeafLoadBalancer");
    }

    @Override // com.snap.camerakit.internal.xi4
    public final wv3 a(ab3 ab3Var) {
        if (this.b.compareAndSet(false, true)) {
            hj4 hj4VarD = this.c.f.d();
            final rs0 rs0Var = this.a;
            Objects.requireNonNull(rs0Var);
            hj4VarD.b(new Runnable() { // from class: com.snap.camerakit.internal.h80
                @Override // java.lang.Runnable
                public final void run() {
                    rs0Var.b();
                }
            });
            hj4VarD.a();
        }
        return wv3.d;
    }
}
