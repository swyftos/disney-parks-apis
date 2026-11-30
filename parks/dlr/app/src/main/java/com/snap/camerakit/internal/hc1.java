package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hc1 {
    public final d24[] a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    static {
        new hc1(new d24[0]);
    }

    public hc1(d24[] d24VarArr) {
        this.a = d24VarArr;
    }

    public final void a() {
        for (d24 d24Var : this.a) {
            d24Var.getClass();
        }
    }
}
