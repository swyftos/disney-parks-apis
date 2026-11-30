package com.snap.camerakit.internal;

import android.content.Context;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wt5 implements yd1 {
    public final mk3 a;
    public final yd1 b;

    public wt5(mk3 mk3Var, yd1 yd1Var) {
        this.a = mk3Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.get();
        LensesComponent.Processor.Configuration configuration = (LensesComponent.Processor.Configuration) this.b.get();
        vc0.j(configuration, "processorConfiguration");
        int i = ko4.a[configuration.getInputFrameRotationBehavior().ordinal()];
        if (i != 1) {
            return i != 2 ? i20.c(context, dw.a).r0().B0() : bd4.j0(0);
        }
        return lt5.a;
    }
}
