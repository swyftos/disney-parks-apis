package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xz0 extends bd4 {
    public final bd4 A0() {
        return new bp4(this, oi4.d);
    }

    public final fk1 B0() {
        return new fk1(this, 0L, TimeUnit.NANOSECONDS, null);
    }

    public abstract void C0();

    public abstract void y0(mo2 mo2Var);

    public final fk1 z0(long j, TimeUnit timeUnit, y22 y22Var) {
        s81.a(1, "observerCount");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new fk1(this, j, timeUnit, y22Var);
    }
}
