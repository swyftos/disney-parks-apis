package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.view.Surface;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class ImageWriterCompat {
    private ImageWriterCompat() {
    }

    public static ImageWriter newInstance(Surface surface, int i6, int i7) {
        return ImageWriterCompatApi26Impl.newInstance(surface, i6, i7);
    }
}
