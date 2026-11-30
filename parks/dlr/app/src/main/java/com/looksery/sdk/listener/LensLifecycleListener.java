package com.looksery.sdk.listener;

import com.looksery.sdk.domain.LensInfo;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface LensLifecycleListener {
    void onLensFirstFrameReady(LensInfo lensInfo);

    void onLensResourcesLoaded(LensInfo lensInfo);

    void onLensTurnOff(LensInfo lensInfo);

    void onLensTurnOn(LensInfo lensInfo);
}
