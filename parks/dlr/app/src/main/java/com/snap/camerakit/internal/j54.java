package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j54 implements yd1 {
    public final wh0 a;

    public j54(wh0 wh0Var) {
        this.a = wh0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return (Consumer) vi0.a((Consumer) ((h11) this.a).m0.get());
    }
}
