package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y71 implements mo2 {
    public final /* synthetic */ Consumer a;

    public y71(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "error");
        fu0.a.d("DefaultLensRepository", th, "Failure while querying available lenses", new Object[0]);
        this.a.accept(LensesComponent.Repository.Result.None.INSTANCE);
    }
}
