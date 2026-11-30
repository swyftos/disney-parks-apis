package io.flutter.plugins.camera;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Handler;
import android.view.Surface;
import io.flutter.Build;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
interface CameraDeviceWrapper {
    void close();

    CaptureRequest.Builder createCaptureRequest(int i) throws CameraAccessException;

    @SuppressLint({"UseRequiresApi"})
    @TargetApi(Build.API_LEVELS.API_28)
    void createCaptureSession(SessionConfiguration sessionConfiguration) throws CameraAccessException;

    void createCaptureSession(List<Surface> list, CameraCaptureSession.StateCallback stateCallback, Handler handler) throws CameraAccessException;
}
