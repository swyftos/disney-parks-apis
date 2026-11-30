package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oj1 implements yd1 {
    public final j54 a;

    public oj1(j54 j54Var) {
        this.a = j54Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return new u00((Consumer) this.a.get());
    }
}
