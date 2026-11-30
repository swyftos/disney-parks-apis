package com.disney.wdpro.scanner.zxing.client.camera;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import gd0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Instrumented
final class CameraConfigurationManager {
    private static final double MAX_ASPECT_DISTORTION = 0.15d;
    private static final int MIN_PREVIEW_PIXELS = 153600;
    private static final String TAG = "CameraConfiguration";
    private Point cameraResolution;
    private Bundle prefs;
    private Point previewContainerResolution;
    private int screenOrientation;

    CameraConfigurationManager(Bundle bundle) {
        this.prefs = bundle;
    }

    private void doSetTorch(Camera.Parameters parameters, boolean z, boolean z2) {
        a.i(parameters, z);
        if (z2 || this.prefs.getBoolean(Constants.KEY_DISABLE_EXPOSURE, true)) {
            return;
        }
        a.d(parameters, z);
    }

    public static Point findBestPreviewSizeValue(Camera.Parameters parameters, Point point) {
        double d;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            LogInstrumentation.w(TAG, "Device returned no supported preview sizes; using default");
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                return new Point(previewSize.width, previewSize.height);
            }
            throw new IllegalStateException("Parameters contained no preview size!");
        }
        ArrayList<Camera.Size> arrayList = new ArrayList(supportedPreviewSizes);
        Collections.sort(arrayList, new Comparator<Camera.Size>() { // from class: com.disney.wdpro.scanner.zxing.client.camera.CameraConfigurationManager.1
            @Override // java.util.Comparator
            public int compare(Camera.Size size, Camera.Size size2) {
                int i = size.height * size.width;
                int i2 = size2.height * size2.width;
                if (i2 < i) {
                    return -1;
                }
                return i2 > i ? 1 : 0;
            }
        });
        if (Log.isLoggable(TAG, 4)) {
            StringBuilder sb = new StringBuilder();
            for (Camera.Size size : arrayList) {
                sb.append(size.width);
                sb.append('x');
                sb.append(size.height);
                sb.append(' ');
            }
            LogInstrumentation.i(TAG, "Supported preview sizes: " + ((Object) sb));
        }
        double d2 = ((double) point.x) / ((double) point.y);
        Iterator it = arrayList.iterator();
        double d3 = Double.MAX_VALUE;
        Camera.Size size2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (size2 != null) {
                    return new Point(size2.width, size2.height);
                }
                if (!arrayList.isEmpty()) {
                    Camera.Size size3 = (Camera.Size) arrayList.get(0);
                    Point point2 = new Point(size3.width, size3.height);
                    LogInstrumentation.i(TAG, "Using largest suitable preview size: " + point2);
                    return point2;
                }
                Camera.Size previewSize2 = parameters.getPreviewSize();
                if (previewSize2 == null) {
                    throw new IllegalStateException("Parameters contained no preview size!");
                }
                Point point3 = new Point(previewSize2.width, previewSize2.height);
                LogInstrumentation.i(TAG, "No suitable preview sizes, using default: " + point3);
                return point3;
            }
            Camera.Size size4 = (Camera.Size) it.next();
            int i = size4.width;
            int i2 = size4.height;
            if (i * i2 < MIN_PREVIEW_PIXELS) {
                it.remove();
                d = d2;
            } else {
                boolean z = i < i2;
                int i3 = z ? i2 : i;
                int i4 = z ? i : i2;
                d = d2;
                double dAbs = Math.abs((((double) i3) / ((double) i4)) - d);
                if (dAbs > MAX_ASPECT_DISTORTION) {
                    it.remove();
                } else {
                    Iterator it2 = it;
                    if (i3 == point.x && i4 == point.y) {
                        Point point4 = new Point(i, i2);
                        LogInstrumentation.i(TAG, "Found preview size exactly matching screen size: " + point4);
                        return point4;
                    }
                    if (d3 > dAbs) {
                        d3 = dAbs;
                        size2 = size4;
                    }
                    d2 = d;
                    it = it2;
                }
            }
            d2 = d;
        }
    }

    private int findScreenOrientation(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int rotation = defaultDisplay.getRotation();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (((rotation == 0 || rotation == 2) && i2 > i) || ((rotation == 1 || rotation == 3) && i > i2)) {
            if (rotation == 0) {
                return 1;
            }
            if (rotation == 1) {
                return 0;
            }
            if (rotation == 2) {
                return 9;
            }
            if (rotation == 3) {
                return 8;
            }
            LogInstrumentation.e(TAG, "Unknown screen orientation. Defaulting to portrait.");
            return 1;
        }
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 1;
        }
        if (rotation == 2) {
            return 8;
        }
        if (rotation == 3) {
            return 9;
        }
        LogInstrumentation.e(TAG, "Unknown screen orientation. Defaulting to Landscape.");
        return 0;
    }

    private static int getScreenRotation(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    private void initializeTorch(Camera.Parameters parameters, Bundle bundle, boolean z) {
        doSetTorch(parameters, FrontLightMode.readPref(bundle) == FrontLightMode.ON, z);
    }

    public static void setCameraDisplayOrientation(Context context, Camera camera, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int screenRotation = getScreenRotation(context);
        camera.setDisplayOrientation(cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + screenRotation) % 360)) % 360 : ((cameraInfo.orientation - screenRotation) + 360) % 360);
    }

    private static void setCameraRotation(Context context, Camera camera, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int screenRotation = ((getScreenRotation(context) + 45) / 90) * 90;
        camera.getParameters().setRotation(cameraInfo.facing == 1 ? ((cameraInfo.orientation - screenRotation) + 360) % 360 : (cameraInfo.orientation + screenRotation) % 360);
    }

    void adjustCameraResolution(Camera camera, int i, int i2) {
        Point point;
        Camera.Parameters parameters = camera.getParameters();
        this.previewContainerResolution = new Point(i, i2);
        int screenOrientation = getScreenOrientation();
        if (screenOrientation == 1 || screenOrientation == 9) {
            Point point2 = this.previewContainerResolution;
            point = new Point(point2.y, point2.x);
        } else {
            point = this.previewContainerResolution;
        }
        this.cameraResolution = findBestPreviewSizeValue(parameters, point);
        LogInstrumentation.i(TAG, "Camera resolution on basis of container w/h: " + this.cameraResolution);
        Point point3 = this.cameraResolution;
        parameters.setPreviewSize(point3.x, point3.y);
        camera.setParameters(parameters);
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        if (previewSize != null) {
            Point point4 = this.cameraResolution;
            if (point4.x == previewSize.width && point4.y == previewSize.height) {
                return;
            }
            LogInstrumentation.w(TAG, "Camera said it supported preview size " + this.cameraResolution.x + 'x' + this.cameraResolution.y + ", but after setting it, preview size is " + previewSize.width + 'x' + previewSize.height);
            Point point5 = this.cameraResolution;
            point5.x = previewSize.width;
            point5.y = previewSize.height;
        }
    }

    Point getCameraResolution() {
        return this.cameraResolution;
    }

    Point getPreviewContainerResolution() {
        return this.previewContainerResolution;
    }

    public int getScreenOrientation() {
        return this.screenOrientation;
    }

    boolean getTorchState(Camera camera) {
        Camera.Parameters parameters;
        String flashMode;
        if (camera == null || (parameters = camera.getParameters()) == null || (flashMode = parameters.getFlashMode()) == null) {
            return false;
        }
        return "on".equals(flashMode) || "torch".equals(flashMode);
    }

    void setDesiredCameraParameters(Camera camera, boolean z) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters == null) {
            LogInstrumentation.w(TAG, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        LogInstrumentation.i(TAG, "Initial camera parameters: " + parameters.flatten());
        if (z) {
            LogInstrumentation.w(TAG, "In camera config safe mode -- most settings will not be honored");
        }
        initializeTorch(parameters, this.prefs, z);
        a.e(parameters, this.prefs.getBoolean(Constants.KEY_AUTO_FOCUS, true), this.prefs.getBoolean(Constants.KEY_DISABLE_CONTINUOUS_FOCUS, true), z);
        if (!z) {
            if (this.prefs.getBoolean(Constants.KEY_INVERT_SCAN, false)) {
                a.g(parameters);
            }
            if (!this.prefs.getBoolean(Constants.KEY_DISABLE_BARCODE_SCENE_MODE, true)) {
                a.c(parameters);
            }
            if (!this.prefs.getBoolean(Constants.KEY_DISABLE_METERING, true)) {
                a.j(parameters);
                a.f(parameters);
                a.h(parameters);
            }
        }
        LogInstrumentation.i(TAG, "Final camera parameters: " + parameters.flatten());
        camera.setParameters(parameters);
    }

    void setTorch(Camera camera, boolean z) {
        Camera.Parameters parameters = camera.getParameters();
        doSetTorch(parameters, z, false);
        camera.setParameters(parameters);
    }

    void updateCameraOrientation(Context context, Camera camera, int i) {
        this.screenOrientation = findScreenOrientation(context);
        setCameraDisplayOrientation(context, camera, i);
        setCameraRotation(context, camera, i);
    }
}
