package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v75 implements mo2 {
    public final /* synthetic */ Consumer a;

    public v75(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((Throwable) obj, "it");
        this.a.accept(Boolean.FALSE);
    }
}
