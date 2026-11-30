package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface gc0 {
    static ti a(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new ti(runnable);
    }

    static ti d() {
        return new ti(oi4.b);
    }

    static j95 i(jz4 jz4Var) {
        Objects.requireNonNull(jz4Var, "action is null");
        return new j95(jz4Var);
    }

    void c();

    boolean o();
}
