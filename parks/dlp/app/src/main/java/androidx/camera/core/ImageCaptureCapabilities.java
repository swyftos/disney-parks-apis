package androidx.camera.core;

import androidx.annotation.NonNull;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes.dex */
public interface ImageCaptureCapabilities {
    @NonNull
    @ExperimentalImageCaptureOutputFormat
    Set<Integer> getSupportedOutputFormats();

    boolean isCaptureProcessProgressSupported();

    boolean isPostviewSupported();
}
