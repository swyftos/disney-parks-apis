package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lb6 implements mo2 {
    public final /* synthetic */ Consumer a;

    public lb6(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        LensesComponent.Prefetcher.Status status = (LensesComponent.Prefetcher.Status) obj;
        vc0.j(status, "status");
        this.a.accept(status);
    }
}
