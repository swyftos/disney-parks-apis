package androidx.camera.core;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface ImageCaptureCapabilities {
    @ExperimentalImageCaptureOutputFormat
    Set<Integer> getSupportedOutputFormats();

    boolean isCaptureProcessProgressSupported();

    boolean isPostviewSupported();
}
