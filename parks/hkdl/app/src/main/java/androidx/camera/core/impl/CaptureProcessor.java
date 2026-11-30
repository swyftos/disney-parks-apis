package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface CaptureProcessor {
    void onOutputSurface(Surface surface, int i6);

    void onResolutionUpdate(Size size);

    void process(ImageProxyBundle imageProxyBundle);
}
