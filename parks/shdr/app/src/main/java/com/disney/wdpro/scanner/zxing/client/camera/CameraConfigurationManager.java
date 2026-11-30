package com.disney.wdpro.scanner.zxing.client.camera;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.google.zxing.client.android.camera.CameraConfigurationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class CameraConfigurationManager {
    private Point cameraResolution;
    private Bundle prefs;
    private Point previewContainerResolution;
    private int screenOrientation;

    CameraConfigurationManager(Bundle bundle) {
        this.prefs = bundle;
    }

    private void doSetTorch(Camera.Parameters parameters, boolean z, boolean z2) {
        CameraConfigurationUtils.setTorch(parameters, z);
        if (z2 || this.prefs.getBoolean("preferences_disable_exposure", true)) {
            return;
        }
        CameraConfigurationUtils.setBestExposure(parameters, z);
    }

    public static Point findBestPreviewSizeValue(Camera.Parameters parameters, Point point) {
        double d;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                return new Point(previewSize.width, previewSize.height);
            }
            throw new IllegalStateException("Parameters contained no preview size!");
        }
        ArrayList<Camera.Size> arrayList = new ArrayList(supportedPreviewSizes);
        Collections.sort(arrayList, new Comparator() { // from class: com.disney.wdpro.scanner.zxing.client.camera.CameraConfigurationManager.1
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
        if (Log.isLoggable("CameraConfiguration", 4)) {
            StringBuilder sb = new StringBuilder();
            for (Camera.Size size : arrayList) {
                sb.append(size.width);
                sb.append('x');
                sb.append(size.height);
                sb.append(' ');
            }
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
                    point2.toString();
                    return point2;
                }
                Camera.Size previewSize2 = parameters.getPreviewSize();
                if (previewSize2 == null) {
                    throw new IllegalStateException("Parameters contained no preview size!");
                }
                Point point3 = new Point(previewSize2.width, previewSize2.height);
                point3.toString();
                return point3;
            }
            Camera.Size size4 = (Camera.Size) it.next();
            int i = size4.width;
            int i2 = size4.height;
            if (i * i2 < 153600) {
                it.remove();
                d = d2;
            } else {
                boolean z = i < i2;
                int i3 = z ? i2 : i;
                int i4 = z ? i : i2;
                d = d2;
                double dAbs = Math.abs((((double) i3) / ((double) i4)) - d);
                if (dAbs > 0.15d) {
                    it.remove();
                } else {
                    if (i3 == point.x && i4 == point.y) {
                        Point point4 = new Point(i, i2);
                        point4.toString();
                        return point4;
                    }
                    if (d3 > dAbs) {
                        d3 = dAbs;
                        size2 = size4;
                    }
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
            if (rotation != 2) {
                return rotation != 3 ? 1 : 8;
            }
            return 9;
        }
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 1;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 9;
        }
        return 8;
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
        camera.setDisplayOrientation(cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + screenRotation) % FacialPassConstants.AngleDegree.DEGREE_360)) % FacialPassConstants.AngleDegree.DEGREE_360 : ((cameraInfo.orientation - screenRotation) + FacialPassConstants.AngleDegree.DEGREE_360) % FacialPassConstants.AngleDegree.DEGREE_360);
    }

    private static void setCameraRotation(Context context, Camera camera, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int screenRotation = ((getScreenRotation(context) + 45) / 90) * 90;
        camera.getParameters().setRotation(cameraInfo.facing == 1 ? ((cameraInfo.orientation - screenRotation) + FacialPassConstants.AngleDegree.DEGREE_360) % FacialPassConstants.AngleDegree.DEGREE_360 : (cameraInfo.orientation + screenRotation) % FacialPassConstants.AngleDegree.DEGREE_360);
    }

    void adjustCameraResolution(Camera camera, int i, int i2) {
        Point point;
        if (camera == null) {
            camera = Camera.open(0);
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
            int size = supportedPictureSizes == null ? 0 : supportedPictureSizes.size();
            if (size > 0) {
                Camera.Size size2 = supportedPictureSizes.get(0);
                for (int i3 = 0; i3 < size; i3++) {
                    if (supportedPictureSizes.get(i3).width > size2.width) {
                        size2 = supportedPictureSizes.get(i3);
                    }
                }
                parameters.setPictureSize(size2.width, size2.height);
            }
            this.previewContainerResolution = new Point(i, i2);
            int screenOrientation = getScreenOrientation();
            if (screenOrientation == 1 || screenOrientation == 9) {
                Point point2 = this.previewContainerResolution;
                point = new Point(point2.y, point2.x);
            } else {
                point = this.previewContainerResolution;
            }
            this.cameraResolution = findBestPreviewSizeValue(parameters, point);
            Objects.toString(this.cameraResolution);
            Point point3 = this.cameraResolution;
            parameters.setPreviewSize(point3.x, point3.y);
            camera.setParameters(parameters);
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            if (previewSize != null) {
                Point point4 = this.cameraResolution;
                if (point4.x == previewSize.width && point4.y == previewSize.height) {
                    return;
                }
                Point point5 = this.cameraResolution;
                int i4 = point5.x;
                int i5 = point5.y;
                Point point6 = this.cameraResolution;
                point6.x = previewSize.width;
                point6.y = previewSize.height;
            }
        } catch (RuntimeException e) {
            e.getMessage();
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
            return;
        }
        parameters.flatten();
        initializeTorch(parameters, this.prefs, z);
        CameraConfigurationUtils.setFocus(parameters, this.prefs.getBoolean("preferences_auto_focus", true), this.prefs.getBoolean("preferences_disable_continuous_focus", true), z);
        if (!z) {
            if (this.prefs.getBoolean("preferences_invert_scan", false)) {
                CameraConfigurationUtils.setInvertColor(parameters);
            }
            if (!this.prefs.getBoolean("preferences_disable_barcode_scene_mode", true)) {
                CameraConfigurationUtils.setBarcodeSceneMode(parameters);
            }
            if (!this.prefs.getBoolean("preferences_disable_metering", true)) {
                CameraConfigurationUtils.setVideoStabilization(parameters);
                CameraConfigurationUtils.setFocusArea(parameters);
                CameraConfigurationUtils.setMetering(parameters);
            }
        }
        parameters.flatten();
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
