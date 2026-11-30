package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y75 implements LensesComponent.Cache.Configuration {
    public long a = 104857600;

    @Override // com.snap.camerakit.lenses.LensesComponent.Cache.Configuration
    public final long getLensContentMaxSize() {
        return this.a;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Cache.Configuration
    public final void setLensContentMaxSize(long j) {
        if (j >= 52428800) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException("lensContentMaxSize must be no less than [52428800] bytes, but value provided was [" + j + ']');
    }
}
