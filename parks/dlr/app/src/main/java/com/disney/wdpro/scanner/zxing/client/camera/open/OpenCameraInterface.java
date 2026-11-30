package com.disney.wdpro.scanner.zxing.client.camera.open;

import android.hardware.Camera;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Instrumented
public final class OpenCameraInterface {
    public static final int NO_REQUESTED_CAMERA = -1;
    private static final String TAG = "com.disney.wdpro.scanner.zxing.client.camera.open.OpenCameraInterface";

    private OpenCameraInterface() {
    }

    public static Pair<Camera, Integer> open(int i) {
        int numberOfCameras = Camera.getNumberOfCameras();
        Camera cameraOpen = null;
        if (numberOfCameras == 0) {
            LogInstrumentation.w(TAG, "No cameras!");
            return null;
        }
        boolean z = i >= 0;
        if (!z) {
            i = 0;
            while (i < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i++;
            }
        }
        if (i < numberOfCameras) {
            LogInstrumentation.i(TAG, "Opening camera #" + i);
            cameraOpen = Camera.open(i);
        } else if (z) {
            LogInstrumentation.w(TAG, "Requested camera does not exist: " + i);
        } else {
            LogInstrumentation.i(TAG, "No camera facing back; returning camera #0");
            cameraOpen = Camera.open(0);
        }
        return new Pair<>(cameraOpen, Integer.valueOf(i));
    }
}
