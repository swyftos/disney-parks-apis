package androidx.camera.core.internal.compat;

import android.hardware.Camera;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes.dex */
abstract class MediaActionSoundCompatBaseImpl {
    static boolean mustPlayShutterSound() {
        if (Camera.getNumberOfCameras() < 1) {
            return false;
        }
        try {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(0, cameraInfo);
            return !cameraInfo.canDisableShutterSound;
        } catch (RuntimeException unused) {
            return false;
        }
    }
}
