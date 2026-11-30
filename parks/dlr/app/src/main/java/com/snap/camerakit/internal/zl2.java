package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zl2 implements mo2 {
    public final /* synthetic */ LensesComponent.Lens a;
    public final /* synthetic */ Consumer b;

    public zl2(LensesComponent.Lens lens, Consumer consumer) {
        this.a = lens;
        this.b = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "error");
        fu0.a.d("DefaultLensProcessor", th, "Failure while applying " + this.a, new Object[0]);
        this.b.accept(Boolean.FALSE);
    }
}
