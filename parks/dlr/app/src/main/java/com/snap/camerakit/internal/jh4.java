package com.snap.camerakit.internal;

import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jh4 implements yd1 {
    public final wh0 a;

    public jh4(wh0 wh0Var) {
        this.a = wh0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return (Extension.Registry) ((h11) this.a).m.get();
    }
}
