package androidx.camera.extensions.internal.sessionprocessor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes.dex */
public interface ImageProcessor {
    void onNextImageAvailable(int i, long j, @NonNull ImageReference imageReference, @Nullable String str);
}
