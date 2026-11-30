package androidx.camera.core.processing;

import androidx.camera.core.SurfaceProcessor;
import androidx.camera.core.impl.utils.futures.Futures;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface SurfaceProcessorInternal extends SurfaceProcessor {
    void release();

    default com.google.common.util.concurrent.p<Void> snapshot(int i6, int i7) {
        return Futures.immediateFuture(null);
    }
}
