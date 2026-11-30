package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xh1 implements LensesComponent.MediaPicker.Configuration {
    public boolean a = true;
    public LensesComponent.MediaPicker.View b;

    @Override // com.snap.camerakit.lenses.LensesComponent.MediaPicker.Configuration
    public final boolean getEnabled() {
        return this.a;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.MediaPicker.Configuration
    public final LensesComponent.MediaPicker.View getView() {
        return this.b;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.MediaPicker.Configuration
    public final void setEnabled(boolean z) {
        this.a = z;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.MediaPicker.Configuration
    public final void setView(LensesComponent.MediaPicker.View view) {
        this.b = view;
    }
}
