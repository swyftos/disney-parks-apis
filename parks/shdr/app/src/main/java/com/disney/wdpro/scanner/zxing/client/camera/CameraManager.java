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
import com.google.zxing.PlanarYUVLuminanceSource;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CameraManager {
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
                        return new Scale(cameraResolution.y / previewContainerResolution.x, cameraResolution.x / previewContainerResolution.y);
                    }
                }
            }
            return new Scale(cameraResolution.y / previewContainerResolution.x, cameraResolution.x / previewContainerResolution.y);
        }
        return new Scale(cameraResolution.x / previewContainerResolution.x, cameraResolution.y / previewContainerResolution.y);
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

    public PlanarYUVLuminanceSource buildLuminanceSource(byte[] bArr, int i, int i2) {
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
        return new PlanarYUVLuminanceSource(bArrRotate90ClockWise, i3, i4, framingRectInPreview.left, framingRectInPreview.top, framingRectInPreview.width(), framingRectInPreview.height(), false);
    }

    public synchronized void closeDriver() {
        Camera camera = this.camera;
        if (camera != null) {
            camera.setPreviewCallback(null);
            stopPreview();
            this.camera.release();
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
        String.format("adjustCameraResolution(w, h) = (%d, %d)", Integer.valueOf(i), Integer.valueOf(i2));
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
        } catch (Exception unused) {
        }
    }

    public synchronized boolean isOpen() {
        return this.camera != null;
    }

    public synchronized void openAndAdjustSetting(Context context, TextureView textureView, int i, int i2) {
        try {
            Camera camera = this.camera;
            if (camera == null) {
                Pair pairOpen = OpenCameraInterface.open(this.requestedCameraId);
                Camera camera2 = (Camera) pairOpen.first;
                this.requestedCameraId = ((Integer) pairOpen.second).intValue();
                if (camera2 == null) {
                    throw new IOException();
                }
                this.camera = camera2;
                camera = camera2;
            }
            camera.setPreviewTexture(textureView.getSurfaceTexture());
            this.configManager.updateCameraOrientation(context, camera, this.requestedCameraId);
            Camera.Parameters parameters = camera.getParameters();
            String strFlatten = parameters == null ? null : parameters.flatten();
            try {
                this.configManager.setDesiredCameraParameters(camera, false);
            } catch (RuntimeException unused) {
                if (strFlatten != null) {
                    Camera.Parameters parameters2 = camera.getParameters();
                    parameters2.unflatten(strFlatten);
                    try {
                        camera.setParameters(parameters2);
                        this.configManager.setDesiredCameraParameters(camera, true);
                    } catch (RuntimeException unused2) {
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

    public synchronized void setTorch(boolean z) {
        try {
            if (z != this.configManager.getTorchState(this.camera) && this.camera != null) {
                AutoFocusManager autoFocusManager = this.autoFocusManager;
                if (autoFocusManager != null) {
                    autoFocusManager.stop();
                }
                this.configManager.setTorch(this.camera, z);
                AutoFocusManager autoFocusManager2 = this.autoFocusManager;
                if (autoFocusManager2 != null) {
                    autoFocusManager2.start();
                }
            }
        } catch (Throwable th) {
            throw th;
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
