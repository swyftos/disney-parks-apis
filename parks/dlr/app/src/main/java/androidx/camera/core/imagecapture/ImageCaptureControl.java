package androidx.camera.core.imagecapture;

import androidx.camera.core.impl.CaptureConfig;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface ImageCaptureControl {
    void lockFlashMode();

    com.google.common.util.concurrent.p<Void> submitStillCaptureRequests(List<CaptureConfig> list);

    void unlockFlashMode();
}
