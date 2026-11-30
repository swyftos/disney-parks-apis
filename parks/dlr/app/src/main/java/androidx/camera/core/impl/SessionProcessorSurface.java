package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.utils.futures.Futures;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class SessionProcessorSurface extends DeferrableSurface {
    private final int mOutputConfigId;
    private final Surface mSurface;

    public SessionProcessorSurface(Surface surface, int i6) {
        this.mSurface = surface;
        this.mOutputConfigId = i6;
    }

    public int getOutputConfigId() {
        return this.mOutputConfigId;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public com.google.common.util.concurrent.p<Surface> provideSurface() {
        return Futures.immediateFuture(this.mSurface);
    }
}
