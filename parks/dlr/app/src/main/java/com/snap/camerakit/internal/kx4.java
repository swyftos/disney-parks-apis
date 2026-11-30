package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kx4 implements hc, Consumer {
    public volatile Object a = null;

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return this.a;
    }

    public final void accept(Object obj) {
        vc0.j(obj, "arg");
        this.a = obj;
    }
}
