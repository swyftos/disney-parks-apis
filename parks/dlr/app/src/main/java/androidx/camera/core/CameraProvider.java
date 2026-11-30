package androidx.camera.core;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface CameraProvider {
    List<CameraInfo> getAvailableCameraInfos();

    @ExperimentalCameraInfo
    default CameraInfo getCameraInfo(CameraSelector cameraSelector) {
        throw new UnsupportedOperationException("The camera provider is not implemented properly.");
    }

    boolean hasCamera(CameraSelector cameraSelector) throws CameraInfoUnavailableException;
}
