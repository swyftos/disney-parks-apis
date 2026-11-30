package androidx.camera.core;

import android.media.ImageReader;
import androidx.camera.core.impl.ImageReaderProxy;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class ImageReaderProxys {
    private ImageReaderProxys() {
    }

    public static ImageReaderProxy createIsolatedReader(int i6, int i7, int i8, int i9) {
        return new AndroidImageReaderProxy(ImageReader.newInstance(i6, i7, i8, i9));
    }
}
