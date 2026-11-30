package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class hf0 extends sz0 {
    public final tb0 a;

    public hf0(tb0 tb0Var) {
        this.a = tb0Var;
    }

    public final long a() {
        return TimeUnit.NANOSECONDS.toMillis(b());
    }

    public abstract long b();
}
