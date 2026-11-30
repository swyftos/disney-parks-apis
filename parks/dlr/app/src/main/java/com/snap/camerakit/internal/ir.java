package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ir implements mo2 {
    public final /* synthetic */ Consumer a;
    public final /* synthetic */ com.snap.camerakit.c.a.c b;

    public ir(Consumer consumer, com.snap.camerakit.c.a.c cVar) {
        this.a = consumer;
        this.b = cVar;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((gc0) obj, "it");
        this.a.accept(this.b);
    }
}
