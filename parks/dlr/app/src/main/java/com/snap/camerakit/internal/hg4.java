package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hg4 implements yd1 {
    public final yd1 a;

    public hg4(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        LensesComponent.Processor.Configuration configuration = (LensesComponent.Processor.Configuration) this.a.get();
        vc0.j(configuration, "processorConfiguration");
        return new ap1(true, true, false, false, false, false, true, configuration.getUseDeviceOrientationForFaceDetection());
    }
}
