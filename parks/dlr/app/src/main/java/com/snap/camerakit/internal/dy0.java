package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dy0 implements mo2 {
    public final /* synthetic */ Consumer a;

    public dy0(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        LensesComponent.Repository.Result result = (LensesComponent.Repository.Result) obj;
        vc0.j(result, "result");
        this.a.accept(result);
    }
}
