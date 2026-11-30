package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zp0 extends ae2 {
    public final bu3 I(long j, TimeUnit timeUnit, y22 y22Var) {
        s81.a(1, "subscriberCount");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new bu3(this, j, timeUnit, y22Var);
    }
}
