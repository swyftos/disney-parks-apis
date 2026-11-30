package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v71 implements LensesComponent.LoadingOverlay.Configuration {
    public boolean a = true;

    @Override // com.snap.camerakit.lenses.LensesComponent.LoadingOverlay.Configuration
    public final boolean getEnabled() {
        return this.a;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.LoadingOverlay.Configuration
    public final void setEnabled(boolean z) {
        this.a = z;
    }
}
