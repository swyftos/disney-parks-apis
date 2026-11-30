package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mp4 implements yd1 {
    public final yd1 a;

    public mp4(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return (Consumer) vi0.c(u24.a((gy) this.a.get()));
    }
}
