package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zb2 implements LensesComponent.Processor.Configuration {
    public boolean a;
    public LensesComponent.Processor.InputFrameRotationBehavior b = LensesComponent.Processor.InputFrameRotationBehavior.USE_SCREEN_ORIENTATION;

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor.Configuration
    public final LensesComponent.Processor.InputFrameRotationBehavior getInputFrameRotationBehavior() {
        return this.b;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor.Configuration
    public final boolean getUseDeviceOrientationForFaceDetection() {
        return this.a;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor.Configuration
    public final void setInputFrameRotationBehavior(LensesComponent.Processor.InputFrameRotationBehavior inputFrameRotationBehavior) {
        vc0.j(inputFrameRotationBehavior, "<set-?>");
        this.b = inputFrameRotationBehavior;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Processor.Configuration
    public final void setUseDeviceOrientationForFaceDetection(boolean z) {
        this.a = z;
    }
}
