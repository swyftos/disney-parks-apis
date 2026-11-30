package com.disney.wdpro.scanner.zxing.client.camera;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.TextureView;
import com.disney.wdpro.scanner.zxing.client.camera.open.OpenCameraInterface;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager;
import com.google.zxing.n;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Instrumented
public final class CameraManager {
    private static final String TAG = "CameraManager";
    private AutoFocusManager autoFocusManager;
    private Camera camera;
    private final CameraConfigurationManager configManager;
    private Rect framingRect;
    private Rect framingRectInPreview;
    private Bundle prefs;
    private final PreviewCallback previewCallback;
    private boolean previewing;
    private int requestedCameraId = -1;
    private final ScanAreaManager scanAreaManager;

    private static class Scale {
        float x;
        float y;

        private Scale(float f, float f2) {
            this.x = f;
            this.y = f2;
        }
    }

    public CameraManager(ScanAreaManager scanAreaManager, Bundle bundle) {
        this.scanAreaManager = scanAreaManager;
        this.prefs = bundle;
        CameraConfigurationManager cameraConfigurationManager = new CameraConfigurationManager(bundle);
        this.configManager = cameraConfigurationManager;
        this.previewCallback = new PreviewCallback(cameraConfigurationManager);
    }

    private Scale getPreviewScale() {
        Point cameraResolution = this.configManager.getCameraResolution();
        Point previewContainerResolution = this.configManager.getPreviewContainerResolution();
        if (cameraResolution == null || previewContainerResolution == null) {
            return null;
        }
        int screenOrientation = this.configManager.getScreenOrientation();
        if (screenOrientation != 0) {
            if (screenOrientation != 1) {
                if (screenOrientation != 8) {
                    if (screenOrientation != 9) {
                        LogInstrumentation.e(TAG, "Unknown screen orientation. Defaulting to portrait.");
                        return new Scale(cameraResolution.y / previewContainerResolution.x, cameraResolution.x / previewContainerResolution.y);
                    }
                }
            }
            return new Scale(cameraResolution.y / previewContainerResolution.x, cameraResolution.x / previewContainerResolution.y);
        }
        return new Scale(cameraResolution.x / previewContainerResolution.x, cameraResolution.y / previewContainerResolution.y);
    }

    public static boolean isRearCameraPresent() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing == 0) {
                LogInstrumentation.i(TAG, "This Phone has a Rear Camera.");
                return true;
            }
        }
        return false;
    }

    private byte[] rotate90ClockWise(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
            }
        }
        return bArr2;
    }

    private Rect rotate90ReverseClockWise(Rect rect, int i, int i2) {
        int iHeight = rect.height();
        int iWidth = rect.width();
        int i3 = rect.top;
        int i4 = i - rect.right;
        return new Rect(i3, i4, iHeight + i3, iWidth + i4);
    }

    public n buildLuminanceSource(byte[] bArr, int i, int i2) {
        byte[] bArrRotate90ClockWise;
        int i3;
        int i4;
        Rect framingRectInPreview = getFramingRectInPreview();
        if (framingRectInPreview == null) {
            return null;
        }
        int screenOrientation = this.configManager.getScreenOrientation();
        if (screenOrientation == 0 || screenOrientation == 8) {
            bArrRotate90ClockWise = bArr;
            i3 = i;
            i4 = i2;
        } else if (this.scanAreaManager.isScanAreaOrientationAware()) {
            bArrRotate90ClockWise = rotate90ClockWise(bArr, i, i2);
            i4 = i;
            i3 = i2;
        } else {
            framingRectInPreview = rotate90ReverseClockWise(framingRectInPreview, i2, i);
            bArrRotate90ClockWise = bArr;
            i3 = i;
            i4 = i2;
        }
        return new n(bArrRotate90ClockWise, i3, i4, framingRectInPreview.left, framingRectInPreview.top, framingRectInPreview.width(), framingRectInPreview.height(), false);
    }

    public synchronized void closeDriver() {
        Camera camera = this.camera;
        if (camera != null) {
            camera.release();
            this.camera = null;
            this.framingRect = null;
            this.framingRectInPreview = null;
        }
    }

    public synchronized Rect getFramingRect() {
        try {
            if (this.framingRect == null) {
                if (this.camera == null) {
                    return null;
                }
                this.framingRect = this.scanAreaManager.setAndGetScanAreaRect(this.configManager.getPreviewContainerResolution());
            }
            return this.framingRect;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Rect getFramingRectInPreview() {
        try {
            if (this.framingRectInPreview == null) {
                Rect framingRect = getFramingRect();
                if (framingRect == null) {
                    return null;
                }
                Rect rect = new Rect(framingRect);
                Scale previewScale = getPreviewScale();
                if (previewScale == null) {
                    return null;
                }
                float f = rect.left;
                float f2 = previewScale.x;
                rect.left = (int) (f * f2);
                rect.right = (int) (rect.right * f2);
                float f3 = rect.top;
                float f4 = previewScale.y;
                rect.top = (int) (f3 * f4);
                rect.bottom = (int) (rect.bottom * f4);
                this.framingRectInPreview = rect;
            }
            return this.framingRectInPreview;
        } catch (Throwable th) {
            throw th;
        }
    }

    public Matrix getPreviewCropMatrix(int i, int i2) {
        int i3;
        int i4;
        float f;
        float f2;
        Camera camera = this.camera;
        if (camera == null) {
            return null;
        }
        this.configManager.adjustCameraResolution(camera, i, i2);
        LogInstrumentation.i(TAG, String.format("adjustCameraResolution(w, h) = (%d, %d)", Integer.valueOf(i), Integer.valueOf(i2)));
        Camera.Size previewSize = this.camera.getParameters().getPreviewSize();
        int screenOrientation = this.configManager.getScreenOrientation();
        if (screenOrientation == 1 || screenOrientation == 9) {
            i3 = previewSize.height;
            i4 = previewSize.width;
        } else {
            i3 = previewSize.width;
            i4 = previewSize.height;
        }
        float f3 = i;
        float f4 = i2;
        float f5 = f3 / f4;
        float f6 = i3 / i4;
        float f7 = 0.0f;
        float f8 = 1.0f;
        if (f5 > f6) {
            f2 = f5 / f6;
            f = (f4 - (f4 * f2)) / 2.0f;
        } else {
            float f9 = f6 / f5;
            f = 0.0f;
            f2 = 1.0f;
            f8 = f9;
            f7 = (f3 - (f3 * f9)) / 2.0f;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f8, f2);
        matrix.postTranslate(f7, f);
        return matrix;
    }

    public boolean hasFlash() {
        List<String> supportedFlashModes;
        Camera camera = this.camera;
        if (camera == null) {
            return false;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            return (parameters.getFlashMode() == null || (supportedFlashModes = parameters.getSupportedFlashModes()) == null || supportedFlashModes.isEmpty() || (supportedFlashModes.size() == 1 && supportedFlashModes.get(0).equals("off"))) ? false : true;
        } catch (RuntimeException unused) {
        }
    }

    public synchronized boolean isOpen() {
        return this.camera != null;
    }

    public synchronized void openAndAdjustSetting(Context context, TextureView textureView, int i, int i2) throws IOException {
        try {
            Camera camera = this.camera;
            if (camera == null) {
                Pair<Camera, Integer> pairOpen = OpenCameraInterface.open(this.requestedCameraId);
                Camera camera2 = (Camera) pairOpen.first;
                this.requestedCameraId = ((Integer) pairOpen.second).intValue();
                if (camera2 == null) {
                    throw new IOException();
                }
                this.camera = camera2;
                camera = camera2;
            }
            camera.setPreviewTexture(textureView.getSurfaceTexture());
            String strFlatten = null;
            try {
                this.configManager.updateCameraOrientation(context, camera, this.requestedCameraId);
                Camera.Parameters parameters = camera.getParameters();
                if (parameters != null) {
                    strFlatten = parameters.flatten();
                }
                this.configManager.setDesiredCameraParameters(camera, false);
            } catch (RuntimeException unused) {
                String str = TAG;
                LogInstrumentation.w(str, "Camera rejected parameters. Setting only minimal safe-mode parameters.");
                LogInstrumentation.i(str, "Resetting to saved camera params: " + strFlatten);
                if (strFlatten != null) {
                    try {
                        Camera.Parameters parameters2 = camera.getParameters();
                        parameters2.unflatten(strFlatten);
                        camera.setParameters(parameters2);
                        this.configManager.setDesiredCameraParameters(camera, true);
                    } catch (RuntimeException unused2) {
                        LogInstrumentation.w(TAG, "Camera rejected even safe-mode parameters! No configuration");
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void requestPreviewFrame(Handler handler, int i) {
        Camera camera = this.camera;
        if (camera != null && this.previewing) {
            this.previewCallback.setHandler(handler, i);
            camera.setOneShotPreviewCallback(this.previewCallback);
        }
    }

    public synchronized void setManualCameraId(int i) {
        this.requestedCameraId = i;
    }

    public synchronized void setTorch(boolean z) {
        Camera camera;
        if (z != this.configManager.getTorchState(this.camera) && (camera = this.camera) != null) {
            this.configManager.setTorch(camera, z);
        }
    }

    public synchronized void startPreview() {
        Camera camera = this.camera;
        if (camera != null && !this.previewing) {
            camera.startPreview();
            this.previewing = true;
            this.autoFocusManager = new AutoFocusManager(this.camera, this.prefs);
        }
    }

    public synchronized void stopPreview() {
        try {
            AutoFocusManager autoFocusManager = this.autoFocusManager;
            if (autoFocusManager != null) {
                autoFocusManager.stop();
                this.autoFocusManager = null;
            }
            Camera camera = this.camera;
            if (camera != null && this.previewing) {
                try {
                    camera.stopPreview();
                    this.previewCallback.setHandler(null, 0);
                    this.previewing = false;
                } catch (Throwable th) {
                    this.previewCallback.setHandler(null, 0);
                    this.previewing = false;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
