package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wb2 implements mo2 {
    public final /* synthetic */ Consumer a;

    public wb2(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        this.a.accept(bool);
    }
}
