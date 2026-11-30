package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class OutputSurface {
    public static OutputSurface create(Surface surface, Size size, int i6) {
        return new AutoValue_OutputSurface(surface, size, i6);
    }

    public abstract int getImageFormat();

    public abstract Size getSize();

    public abstract Surface getSurface();
}
