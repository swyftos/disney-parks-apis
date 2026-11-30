package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.view.Surface;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class ImageWriterCompatApi29Impl {
    private ImageWriterCompatApi29Impl() {
    }

    static ImageWriter newInstance(Surface surface, int i6, int i7) {
        return ImageWriter.newInstance(surface, i6, i7);
    }
}
