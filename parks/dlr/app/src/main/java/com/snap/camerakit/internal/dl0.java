package com.snap.camerakit.internal;

import com.looksery.sdk.DisplayRotationProvider;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dl0 implements mo2 {
    public final /* synthetic */ DisplayRotationProvider.DisplayRotationListener a;

    public dl0(DisplayRotationProvider.DisplayRotationListener displayRotationListener) {
        this.a = displayRotationListener;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        this.a.onDisplayRotationChanged(((Number) obj).intValue());
    }
}
