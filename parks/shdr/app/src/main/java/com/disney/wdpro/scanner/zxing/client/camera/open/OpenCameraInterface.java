package com.disney.wdpro.scanner.zxing.client.camera.open;

import android.hardware.Camera;
import android.util.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class OpenCameraInterface {
    public static Pair open(int i) {
        int numberOfCameras = Camera.getNumberOfCameras();
        Camera cameraOpen = null;
        if (numberOfCameras == 0) {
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
            cameraOpen = Camera.open(i);
        } else if (!z) {
            cameraOpen = Camera.open(0);
        }
        return new Pair(cameraOpen, Integer.valueOf(i));
    }
}
