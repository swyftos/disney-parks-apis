package com.vuforia.ar.pl;

import android.app.Activity;
import android.graphics.PixelFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class Camera1_Preview implements Camera.PreviewCallback {
    private static final int AR_CAMERA_DIRECTION_BACK = 268443665;
    private static final int AR_CAMERA_DIRECTION_FRONT = 268443666;
    private static final int AR_CAMERA_DIRECTION_UNKNOWN = 268443664;
    private static final int AR_CAMERA_EXPOSUREMODE_AUTO = 805314560;
    private static final int AR_CAMERA_EXPOSUREMODE_CONTINUOUSAUTO = 805322752;
    private static final int AR_CAMERA_EXPOSUREMODE_LOCKED = 805310464;
    private static final int AR_CAMERA_FOCUSMODE_AUTO = 805306400;
    private static final int AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO = 805306432;
    private static final int AR_CAMERA_FOCUSMODE_FIXED = 805306880;
    private static final int AR_CAMERA_FOCUSMODE_INFINITY = 805306624;
    private static final int AR_CAMERA_FOCUSMODE_MACRO = 805306496;
    private static final int AR_CAMERA_IMAGE_FORMAT_ARGB32 = 268439813;
    private static final int AR_CAMERA_IMAGE_FORMAT_ARGB8888 = 268439813;
    private static final int AR_CAMERA_IMAGE_FORMAT_BGR24 = 268439822;
    private static final int AR_CAMERA_IMAGE_FORMAT_BGR888 = 268439822;
    private static final int AR_CAMERA_IMAGE_FORMAT_BGRA32 = 268439814;
    private static final int AR_CAMERA_IMAGE_FORMAT_BGRA8888 = 268439814;
    private static final int AR_CAMERA_IMAGE_FORMAT_LUM = 268439809;
    private static final int AR_CAMERA_IMAGE_FORMAT_NV12 = 268439815;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGB24 = 268439811;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGB888 = 268439811;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGBA32 = 268439812;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGBA4444 = 268439821;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGBA5551 = 268439820;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGBA8888 = 268439812;
    private static final int AR_CAMERA_IMAGE_FORMAT_UNKNOWN = 268439808;
    private static final int AR_CAMERA_IMAGE_FORMAT_YV16 = 268439819;
    private static final int AR_CAMERA_PARAMTYPE_BASE = 536870912;
    private static final int AR_CAMERA_PARAMTYPE_BRIGHTNESSRANGE = 537133056;
    private static final int AR_CAMERA_PARAMTYPE_BRIGHTNESSVALUE = 537001984;
    private static final int AR_CAMERA_PARAMTYPE_CONTRASTRANGE = 537919488;
    private static final int AR_CAMERA_PARAMTYPE_CONTRASTVALUE = 537395200;
    private static final int AR_CAMERA_PARAMTYPE_EXPOSUREMODE = 536870944;
    private static final int AR_CAMERA_PARAMTYPE_EXPOSURETIME = 536871168;
    private static final int AR_CAMERA_PARAMTYPE_EXPOSURETIMERANGE = 536871424;
    private static final int AR_CAMERA_PARAMTYPE_EXPOSUREVALUE = 536871936;
    private static final int AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE = 536872960;
    private static final int AR_CAMERA_PARAMTYPE_FOCUSMODE = 536870914;
    private static final int AR_CAMERA_PARAMTYPE_FOCUSRANGE = 536870920;
    private static final int AR_CAMERA_PARAMTYPE_FOCUSVALUE = 536870916;
    private static final int AR_CAMERA_PARAMTYPE_ISO = 536870976;
    private static final int AR_CAMERA_PARAMTYPE_ISORANGE = 536871040;
    private static final int AR_CAMERA_PARAMTYPE_LENS_IS_ADJUSTING = 545259520;
    private static final int AR_CAMERA_PARAMTYPE_RECORDING_HINT = 541065216;
    private static final int AR_CAMERA_PARAMTYPE_ROTATION = 538968064;
    private static final int AR_CAMERA_PARAMTYPE_TORCHMODE = 536870913;
    private static final int AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION = 553648128;
    private static final int AR_CAMERA_PARAMTYPE_WHITEBALANCEMODE = 536875008;
    private static final int AR_CAMERA_PARAMTYPE_WHITEBALANCERANGE = 536887296;
    private static final int AR_CAMERA_PARAMTYPE_WHITEBALANCEVALUE = 536879104;
    private static final int AR_CAMERA_PARAMTYPE_ZOOMRANGE = 536936448;
    private static final int AR_CAMERA_PARAMTYPE_ZOOMVALUE = 536903680;
    private static final int AR_CAMERA_PARAMVALUE_BASE = 805306368;
    private static final int AR_CAMERA_STATUS_CAPTURE_RUNNING = 268443651;
    private static final int AR_CAMERA_STATUS_OPENED = 268443650;
    private static final int AR_CAMERA_STATUS_UNINITIALIZED = 268443649;
    private static final int AR_CAMERA_STATUS_UNKNOWN = 268443648;
    private static final int AR_CAMERA_TORCHMODE_AUTO = 805306372;
    private static final int AR_CAMERA_TORCHMODE_CONTINUOUSAUTO = 805306376;
    private static final int AR_CAMERA_TORCHMODE_OFF = 805306369;
    private static final int AR_CAMERA_TORCHMODE_ON = 805306370;
    private static final int AR_CAMERA_TYPE_MONO = 268447761;
    private static final int AR_CAMERA_TYPE_STEREO = 268447762;
    private static final int AR_CAMERA_TYPE_UNKNOWN = 268447760;
    private static final int AR_CAMERA_WHITEBALANCEMODE_AUTO = 807403520;
    private static final int AR_CAMERA_WHITEBALANCEMODE_CONTINUOUSAUTO = 809500672;
    private static final int AR_CAMERA_WHITEBALANCEMODE_LOCKED = 806354944;
    private static final int CAMERA_CAPSINFO_VALUE_NUM_SUPPORTED_FRAMERATES = 4;
    private static final int CAMERA_CAPSINFO_VALUE_NUM_SUPPORTED_IMAGEFORMATS = 5;
    private static final int CAMERA_CAPSINFO_VALUE_NUM_SUPPORTED_IMAGESIZES = 3;
    private static final int CAMERA_CAPSINFO_VALUE_SUPPORTED_PARAMVALUES = 2;
    private static final int CAMERA_CAPSINFO_VALUE_SUPPORTED_QUERYABLE_PARAMS = 0;
    private static final int CAMERA_CAPSINFO_VALUE_SUPPORTED_SETTABLE_PARAMS = 1;
    private static final int CAMERA_CAPTUREINFO_VALUE_FORMAT = 2;
    private static final int CAMERA_CAPTUREINFO_VALUE_FRAMERATE = 3;
    private static final int CAMERA_CAPTUREINFO_VALUE_HEIGHT = 1;
    private static final int CAMERA_CAPTUREINFO_VALUE_PREVIEWSURFACEENABLED = 4;
    private static final int CAMERA_CAPTUREINFO_VALUE_WIDTH = 0;
    private static final String MODULENAME = "Camera1_Preview";
    private static final int NUM_CAPTURE_BUFFERS = 2;
    private static final int NUM_CAPTURE_BUFFERS_TO_ADD = 2;
    private static final int NUM_MAX_CAMERAOPEN_RETRY = 10;
    private static final String SAMSUNG_PARAM_FAST_FPS_MODE = "fast-fps-mode";
    private static final String SAMSUNG_PARAM_VRMODE = "vrmode";
    private static final String SAMSUNG_PARAM_VRMODE_SUPPORTED = "vrmode-supported";
    private static final int TIME_CAMERAOPEN_RETRY_DELAY_MS = 250;
    private static final int _NUM_CAMERA_CAPSINFO_VALUE_ = 6;
    private static final int _NUM_CAMERA_CAPTUREINFO_VALUE_ = 5;
    private static final int AR_CAMERA_IMAGE_FORMAT_NV16 = 268439816;
    private static final int AR_CAMERA_IMAGE_FORMAT_NV21 = 268439817;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGB565 = 268439810;
    private static final int AR_CAMERA_IMAGE_FORMAT_YV12 = 268439818;
    private static final int[] CAMERA_IMAGE_FORMAT_CONVERSIONTABLE = {16, AR_CAMERA_IMAGE_FORMAT_NV16, 17, AR_CAMERA_IMAGE_FORMAT_NV21, 4, AR_CAMERA_IMAGE_FORMAT_RGB565, 842094169, AR_CAMERA_IMAGE_FORMAT_YV12};
    private static boolean CONVERT_FORMAT_TO_PL = true;
    private static boolean CONVERT_FORMAT_TO_ANDROID = false;
    private SurfaceManager surfaceManager = null;
    private Vector<CameraCacheInfo> cameraCacheInfo = null;
    private HashMap<Camera, Integer> cameraCacheInfoIndexCache = null;

    public class CameraCacheInfo {
        byte[][] buffer;
        int bufferFormatPL;
        int bufferHeight;
        int bufferSize;
        int bufferWidth;
        Camera camera;
        int[] caps;
        long deviceHandle;
        int deviceID;
        boolean isAutoFocusing;
        int overrideFormatAndroid;
        int overrideHeight;
        int overrideWidth;
        int requestFormatAndroid;
        int requestHeight;
        int requestWidth;
        int status;
        CameraSurface surface;
        SurfaceTexture surfaceTexture;

        public CameraCacheInfo() {
        }
    }

    private boolean checkPermission() {
        try {
            Activity activityFromNative = SystemTools.getActivityFromNative();
            return activityFromNative != null && activityFromNative.getPackageManager().checkPermission("android.permission.CAMERA", activityFromNative.getPackageName()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean checkSamsungHighFPS(CameraCacheInfo cameraCacheInfo) {
        Camera.Parameters cameraParameters = getCameraParameters(cameraCacheInfo.camera);
        if (cameraParameters == null) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
        if (!"true".equalsIgnoreCase(cameraParameters.get(SAMSUNG_PARAM_VRMODE_SUPPORTED)) || cameraCacheInfo.requestWidth <= 0 || cameraCacheInfo.requestHeight <= 0 || cameraParameters.get(SAMSUNG_PARAM_FAST_FPS_MODE) == null || cameraParameters.getInt(SAMSUNG_PARAM_FAST_FPS_MODE) == 0) {
            return true;
        }
        if (cameraCacheInfo.requestWidth == cameraParameters.getPreviewSize().width && cameraCacheInfo.requestHeight == cameraParameters.getPreviewSize().height) {
            return true;
        }
        DebugLog.LOGW(MODULENAME, "Detected Samsung high fps camera driver bug.");
        DebugLog.LOGW(MODULENAME, "Preview size doesn't match request; width " + cameraCacheInfo.requestWidth + "!=" + cameraParameters.getPreviewSize().width + " or height " + cameraCacheInfo.requestHeight + "!=" + cameraParameters.getPreviewSize().height);
        setCameraPreviewFps(30, cameraParameters);
        cameraParameters.setPreviewSize(cameraCacheInfo.requestWidth, cameraCacheInfo.requestHeight);
        try {
            cameraCacheInfo.camera.setParameters(cameraParameters);
            Camera.Parameters cameraParameters2 = getCameraParameters(cameraCacheInfo.camera);
            if (cameraCacheInfo.requestWidth == cameraParameters2.getPreviewSize().width && cameraCacheInfo.requestHeight == cameraParameters2.getPreviewSize().height) {
                return true;
            }
            DebugLog.LOGE(MODULENAME, "Unable to workaround Samsung high fps camera driver bug.");
            DebugLog.LOGE(MODULENAME, "Preview size doesn't match request; width " + cameraCacheInfo.requestWidth + "!=" + cameraParameters2.getPreviewSize().width + " or height " + cameraCacheInfo.requestHeight + "!=" + cameraParameters2.getPreviewSize().height);
            return false;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraCacheInfo getCameraCacheInfo(int i) {
        if (i < 0 || i >= this.cameraCacheInfo.size()) {
            return null;
        }
        return this.cameraCacheInfo.get(i);
    }

    private int getCameraDeviceIndex(int i, int i2, int i3) {
        int i4 = 1;
        if (!SystemTools.checkMinimumApiLevel(9)) {
            if (i3 == AR_CAMERA_DIRECTION_FRONT) {
                SystemTools.setSystemErrorCode(2);
                return -1;
            }
            if (i < 1) {
                return 0;
            }
            SystemTools.setSystemErrorCode(2);
            return -1;
        }
        switch (i3) {
            case AR_CAMERA_DIRECTION_UNKNOWN /* 268443664 */:
                i4 = -1;
                break;
            case AR_CAMERA_DIRECTION_BACK /* 268443665 */:
                i4 = 0;
                break;
            case AR_CAMERA_DIRECTION_FRONT /* 268443666 */:
                break;
            default:
                SystemTools.setSystemErrorCode(2);
                return -1;
        }
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i5 = 0; i5 < numberOfCameras; i5++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            try {
                Camera.getCameraInfo(i5, cameraInfo);
                if ((i4 < 0 || i4 == cameraInfo.facing) && (i < 0 || i == i5)) {
                    return i5;
                }
            } catch (Exception unused) {
            }
        }
        SystemTools.setSystemErrorCode(6);
        return -1;
    }

    private Camera.Parameters getCameraParameters(Camera camera) {
        try {
            return camera.getParameters();
        } catch (Exception unused) {
            return null;
        }
    }

    private native void newFrameAvailable(long j, int i, int i2, int i3, int i4, byte[] bArr, long j2);

    private void setCameraCapsBit(CameraCacheInfo cameraCacheInfo, int i, int i2, boolean z) {
        int i3;
        if (i == 0 || i == 1) {
            i3 = AR_CAMERA_PARAMTYPE_BASE;
        } else if (i != 2) {
            return;
        } else {
            i3 = AR_CAMERA_PARAMVALUE_BASE;
        }
        int iLog = (int) (Math.log(i2 & (~i3)) / Math.log(2.0d));
        if (z) {
            int[] iArr = cameraCacheInfo.caps;
            iArr[i] = (1 << iLog) | iArr[i];
        } else {
            int[] iArr2 = cameraCacheInfo.caps;
            iArr2[i] = (~(1 << iLog)) & iArr2[i];
        }
    }

    private boolean setCameraCaptureParams(CameraCacheInfo cameraCacheInfo, Camera.Parameters parameters, int[] iArr, int[] iArr2) {
        int i;
        if (iArr != null || iArr2 != null) {
            cameraCacheInfo.overrideWidth = iArr2 != null ? iArr2[0] : iArr[0];
            cameraCacheInfo.overrideHeight = iArr2 != null ? iArr2[1] : iArr[1];
            cameraCacheInfo.overrideFormatAndroid = translateImageFormat(iArr2 != null ? iArr2[2] : iArr[2], CONVERT_FORMAT_TO_ANDROID);
        }
        if (iArr == null) {
            return true;
        }
        cameraCacheInfo.requestWidth = iArr[0];
        cameraCacheInfo.requestHeight = iArr[1];
        cameraCacheInfo.requestFormatAndroid = translateImageFormat(iArr[2], CONVERT_FORMAT_TO_ANDROID);
        int i2 = iArr[3];
        try {
            int i3 = cameraCacheInfo.requestWidth;
            if (i3 > 0 && (i = cameraCacheInfo.requestHeight) > 0) {
                parameters.setPreviewSize(i3, i);
            }
            if (i2 > 0 && (!SystemTools.checkMinimumApiLevel(8) || !setCameraPreviewFps(i2, parameters))) {
                parameters.setPreviewFrameRate(i2);
            }
            int i4 = cameraCacheInfo.requestFormatAndroid;
            if (i4 != 0) {
                parameters.setPreviewFormat(i4);
            }
            if (iArr[4] > 0) {
                if (SystemTools.checkMinimumApiLevel(11)) {
                    try {
                        SurfaceTexture surfaceTexture = new SurfaceTexture(-1);
                        cameraCacheInfo.surfaceTexture = surfaceTexture;
                        try {
                            cameraCacheInfo.camera.setPreviewTexture(surfaceTexture);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        return false;
                    }
                } else {
                    SurfaceManager surfaceManager = this.surfaceManager;
                    if (surfaceManager == null || !surfaceManager.addCameraSurface(cameraCacheInfo)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception unused3) {
            return false;
        }
    }

    private boolean setCameraPreviewFps(int i, Camera.Parameters parameters) {
        int[] iArr;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        int i2 = i * 1000;
        if ((i == 60 || i == 120) && "true".equalsIgnoreCase(parameters.get(SAMSUNG_PARAM_VRMODE_SUPPORTED))) {
            iArr = new int[2];
            parameters.set(SAMSUNG_PARAM_VRMODE, 1);
            parameters.setRecordingHint(true);
            parameters.set("focus-mode", "continuous-video");
            if (i == 60) {
                parameters.set(SAMSUNG_PARAM_FAST_FPS_MODE, 1);
                iArr[0] = 60000;
                iArr[1] = 60000;
            }
            if (i == 120) {
                parameters.set(SAMSUNG_PARAM_FAST_FPS_MODE, 2);
                iArr[0] = 120000;
                iArr[1] = 120000;
            }
        } else {
            if ("true".equalsIgnoreCase(parameters.get(SAMSUNG_PARAM_VRMODE_SUPPORTED)) && parameters.get(SAMSUNG_PARAM_FAST_FPS_MODE) != null && parameters.getInt(SAMSUNG_PARAM_FAST_FPS_MODE) != 0) {
                parameters.set(SAMSUNG_PARAM_VRMODE, 0);
                parameters.set(SAMSUNG_PARAM_FAST_FPS_MODE, 0);
            }
            int[] iArr2 = null;
            for (int[] iArr3 : supportedPreviewFpsRange) {
                int i3 = iArr3[0];
                if (i3 == i2 && iArr3[1] - i3 < Integer.MAX_VALUE) {
                    iArr2 = iArr3;
                }
            }
            iArr = iArr2;
        }
        if (iArr == null) {
            return false;
        }
        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
        return true;
    }

    private boolean setCustomCameraParams(Camera.Parameters parameters, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj = jSONObject.get(next);
                    if (obj.getClass() == String.class) {
                        parameters.set(next, (String) obj);
                    } else {
                        if (obj.getClass() != Integer.class) {
                            return false;
                        }
                        parameters.set(next, ((Integer) obj).intValue());
                    }
                } catch (JSONException unused) {
                }
            }
            return true;
        } catch (JSONException unused2) {
            return false;
        }
    }

    private boolean setupPreviewBuffer(CameraCacheInfo cameraCacheInfo) {
        int bitsPerPixel;
        Camera.Parameters cameraParameters = getCameraParameters(cameraCacheInfo.camera);
        if (cameraParameters == null) {
            return false;
        }
        try {
            int i = cameraCacheInfo.requestWidth;
            int i2 = cameraCacheInfo.overrideWidth;
            if (i == i2) {
                i2 = cameraParameters.getPreviewSize().width;
            }
            cameraCacheInfo.bufferWidth = i2;
            int i3 = cameraCacheInfo.requestHeight;
            int i4 = cameraCacheInfo.overrideHeight;
            if (i3 == i4) {
                i4 = cameraParameters.getPreviewSize().height;
            }
            cameraCacheInfo.bufferHeight = i4;
            int i5 = cameraCacheInfo.requestFormatAndroid;
            int previewFormat = cameraCacheInfo.overrideFormatAndroid;
            if (i5 == previewFormat) {
                previewFormat = cameraParameters.getPreviewFormat();
            }
            cameraCacheInfo.bufferFormatPL = translateImageFormat(previewFormat, CONVERT_FORMAT_TO_PL);
            try {
                PixelFormat pixelFormat = new PixelFormat();
                PixelFormat.getPixelFormatInfo(previewFormat, pixelFormat);
                bitsPerPixel = pixelFormat.bitsPerPixel;
            } catch (Exception unused) {
                bitsPerPixel = getBitsPerPixel(previewFormat);
                if (bitsPerPixel == 0) {
                    return false;
                }
            }
            int i6 = (((cameraCacheInfo.bufferWidth * cameraCacheInfo.bufferHeight) * bitsPerPixel) / 8) + 4096;
            if (i6 <= cameraCacheInfo.bufferSize) {
                cameraCacheInfo.camera.setPreviewCallbackWithBuffer(this);
                return true;
            }
            cameraCacheInfo.buffer = new byte[2][];
            for (int i7 = 0; i7 < 2; i7++) {
                byte[] bArr = new byte[i6];
                cameraCacheInfo.buffer[i7] = bArr;
                if (i7 < 2) {
                    cameraCacheInfo.camera.addCallbackBuffer(bArr);
                }
            }
            cameraCacheInfo.bufferSize = i6;
            cameraCacheInfo.camera.setPreviewCallbackWithBuffer(this);
            System.gc();
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    private int translateImageFormat(int i, boolean z) {
        int i2 = 0;
        while (true) {
            int[] iArr = CAMERA_IMAGE_FORMAT_CONVERSIONTABLE;
            if (i2 >= iArr.length / 2) {
                if (z == CONVERT_FORMAT_TO_PL) {
                    return AR_CAMERA_IMAGE_FORMAT_UNKNOWN;
                }
                return 0;
            }
            boolean z2 = CONVERT_FORMAT_TO_PL;
            if (i == (z == z2 ? iArr[i2 * 2] : iArr[(i2 * 2) + 1])) {
                return z == z2 ? iArr[(i2 * 2) + 1] : iArr[i2 * 2];
            }
            i2++;
        }
    }

    public boolean close(int i) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        boolean z = false;
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        this.cameraCacheInfoIndexCache.remove(cameraCacheInfo.camera);
        try {
            cameraCacheInfo.camera.release();
            z = true;
        } catch (Exception unused) {
        }
        cameraCacheInfo.camera = null;
        cameraCacheInfo.buffer = null;
        cameraCacheInfo.status = AR_CAMERA_STATUS_UNINITIALIZED;
        System.gc();
        return z;
    }

    int getBitsPerPixel(int i) {
        if (i == 4) {
            return 16;
        }
        if (i == 842094169) {
            return 12;
        }
        if (i != 16) {
            return i != 17 ? 0 : 12;
        }
        return 16;
    }

    public int[] getCameraCapabilities(int i) {
        int i2;
        boolean z;
        int i3;
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return null;
        }
        int[] iArr = cameraCacheInfo.caps;
        if (iArr != null) {
            return iArr;
        }
        Camera.Parameters cameraParameters = getCameraParameters(cameraCacheInfo.camera);
        if (cameraParameters == null) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
        List<Camera.Size> supportedPreviewSizes = cameraParameters.getSupportedPreviewSizes();
        List<Integer> supportedPreviewFrameRates = cameraParameters.getSupportedPreviewFrameRates();
        List<Integer> supportedPreviewFormats = cameraParameters.getSupportedPreviewFormats();
        List<String> supportedFlashModes = cameraParameters.getSupportedFlashModes();
        List<String> supportedFocusModes = cameraParameters.getSupportedFocusModes();
        int size = supportedPreviewSizes != null ? supportedPreviewSizes.size() : 0;
        int size2 = supportedPreviewFrameRates != null ? supportedPreviewFrameRates.size() : 0;
        int size3 = supportedPreviewFormats != null ? supportedPreviewFormats.size() : 0;
        int[] iArr2 = new int[(size * 2) + 6 + size2 + size3];
        cameraCacheInfo.caps = iArr2;
        iArr2[0] = AR_CAMERA_PARAMTYPE_BASE;
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_TORCHMODE, supportedFlashModes != null && (supportedFlashModes.contains("torch") || supportedFlashModes.contains("on")));
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_FOCUSMODE, true);
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_FOCUSVALUE, SystemTools.checkMinimumApiLevel(8));
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREVALUE, SystemTools.checkMinimumApiLevel(8));
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE, SystemTools.checkMinimumApiLevel(8));
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ZOOMVALUE, SystemTools.checkMinimumApiLevel(8) && cameraParameters.isZoomSupported());
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ZOOMRANGE, SystemTools.checkMinimumApiLevel(8) && cameraParameters.isZoomSupported());
        setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION, SystemTools.checkMinimumApiLevel(15));
        cameraCacheInfo.caps[1] = AR_CAMERA_PARAMTYPE_BASE;
        if (supportedFlashModes == null || !(supportedFlashModes.contains("torch") || supportedFlashModes.contains("on"))) {
            i2 = AR_CAMERA_PARAMTYPE_TORCHMODE;
            z = false;
        } else {
            z = true;
            i2 = AR_CAMERA_PARAMTYPE_TORCHMODE;
        }
        setCameraCapsBit(cameraCacheInfo, 1, i2, z);
        setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_FOCUSMODE, true);
        setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_EXPOSUREVALUE, SystemTools.checkMinimumApiLevel(8));
        setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_ZOOMVALUE, SystemTools.checkMinimumApiLevel(8) && cameraParameters.isZoomSupported());
        setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION, SystemTools.checkMinimumApiLevel(15));
        cameraCacheInfo.caps[2] = AR_CAMERA_PARAMVALUE_BASE;
        if (supportedFlashModes != null && (supportedFlashModes.contains("torch") || supportedFlashModes.contains("on"))) {
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_TORCHMODE_OFF, true);
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_TORCHMODE_ON, true);
        }
        if (supportedFocusModes != null) {
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_AUTO, supportedFocusModes.contains("auto"));
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO, supportedFocusModes.contains("continuous-video"));
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_MACRO, supportedFocusModes.contains("macro"));
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_INFINITY, supportedFocusModes.contains("infinity"));
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_FIXED, supportedFocusModes.contains("fixed"));
        }
        int[] iArr3 = cameraCacheInfo.caps;
        iArr3[3] = size;
        iArr3[4] = size2;
        iArr3[5] = size3;
        if (size > 0) {
            ListIterator<Camera.Size> listIterator = supportedPreviewSizes.listIterator();
            i3 = 6;
            while (listIterator.hasNext()) {
                Camera.Size next = listIterator.next();
                int[] iArr4 = cameraCacheInfo.caps;
                iArr4[i3] = next.width;
                iArr4[i3 + 1] = next.height;
                i3 += 2;
            }
        } else {
            i3 = 6;
        }
        if (size2 > 0) {
            ListIterator<Integer> listIterator2 = supportedPreviewFrameRates.listIterator();
            while (listIterator2.hasNext()) {
                cameraCacheInfo.caps[i3] = listIterator2.next().intValue();
                i3++;
            }
        }
        if (size3 > 0) {
            ListIterator<Integer> listIterator3 = supportedPreviewFormats.listIterator();
            while (listIterator3.hasNext()) {
                cameraCacheInfo.caps[i3] = translateImageFormat(listIterator3.next().intValue(), true);
                i3++;
            }
        }
        return cameraCacheInfo.caps;
    }

    public int[] getCaptureInfo(int i) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return null;
        }
        Camera.Parameters cameraParameters = getCameraParameters(cameraCacheInfo.camera);
        if (cameraParameters == null) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
        try {
            return new int[]{cameraParameters.getPreviewSize().width, cameraParameters.getPreviewSize().height, translateImageFormat(cameraParameters.getPreviewFormat(), CONVERT_FORMAT_TO_PL), cameraParameters.getPreviewFrameRate(), (cameraCacheInfo.surface == null && cameraCacheInfo.surfaceTexture == null) ? 0 : 1};
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
    }

    public int getDeviceID(int i) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo != null) {
            return cameraCacheInfo.deviceID;
        }
        SystemTools.setSystemErrorCode(4);
        return -1;
    }

    public int getDirection(int i) {
        if (!checkPermission()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (!SystemTools.checkMinimumApiLevel(9)) {
            return AR_CAMERA_DIRECTION_BACK;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            int i2 = cameraInfo.facing;
            if (i2 != 0) {
                return i2 != 1 ? AR_CAMERA_DIRECTION_UNKNOWN : AR_CAMERA_DIRECTION_FRONT;
            }
            return AR_CAMERA_DIRECTION_BACK;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
    }

    public int getNumberOfCameras() {
        if (!checkPermission()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (SystemTools.checkMinimumApiLevel(9)) {
            try {
                return Camera.getNumberOfCameras();
            } catch (Exception unused) {
                SystemTools.setSystemErrorCode(6);
                return -1;
            }
        }
        try {
            return SystemTools.getActivityFromNative().getPackageManager().hasSystemFeature("android.hardware.camera") ? 1 : 0;
        } catch (Exception unused2) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
    }

    public int getOrientation(int i) {
        if (!checkPermission()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (!SystemTools.checkMinimumApiLevel(9)) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo.orientation;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
    }

    int getStatus(int i) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo != null) {
            return cameraCacheInfo.status;
        }
        SystemTools.setSystemErrorCode(4);
        return AR_CAMERA_STATUS_UNKNOWN;
    }

    Object getTypedCameraParameter(int i, int i2) {
        Camera camera;
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null || (camera = cameraCacheInfo.camera) == null) {
            SystemTools.setSystemErrorCode(4);
            return null;
        }
        Camera.Parameters cameraParameters = getCameraParameters(camera);
        if (cameraParameters == null) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
        try {
            switch (i2) {
                case AR_CAMERA_PARAMTYPE_TORCHMODE /* 536870913 */:
                    String flashMode = cameraParameters.getFlashMode();
                    if (!flashMode.equals("torch") && !flashMode.equals("on")) {
                        if (flashMode.equals("off")) {
                            return Integer.valueOf(AR_CAMERA_TORCHMODE_OFF);
                        }
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    return Integer.valueOf(AR_CAMERA_TORCHMODE_ON);
                case AR_CAMERA_PARAMTYPE_FOCUSMODE /* 536870914 */:
                    String focusMode = cameraParameters.getFocusMode();
                    boolean zEquals = focusMode.equals("auto");
                    int i3 = AR_CAMERA_FOCUSMODE_FIXED;
                    if (zEquals) {
                        if (cameraCacheInfo.isAutoFocusing) {
                            i3 = AR_CAMERA_FOCUSMODE_AUTO;
                        }
                        return Integer.valueOf(i3);
                    }
                    if (!focusMode.equals("continuous-video") && !focusMode.equals("continuous-picture")) {
                        if (focusMode.equals("infinity")) {
                            return Integer.valueOf(AR_CAMERA_FOCUSMODE_INFINITY);
                        }
                        if (focusMode.equals("macro")) {
                            return Integer.valueOf(AR_CAMERA_FOCUSMODE_MACRO);
                        }
                        if (focusMode.equals("fixed")) {
                            return Integer.valueOf(AR_CAMERA_FOCUSMODE_FIXED);
                        }
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    return Integer.valueOf(AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO);
                case AR_CAMERA_PARAMTYPE_FOCUSVALUE /* 536870916 */:
                    if (SystemTools.checkMinimumApiLevel(8)) {
                        return Float.valueOf(cameraParameters.getFocalLength());
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_FOCUSRANGE /* 536870920 */:
                    if (!SystemTools.checkMinimumApiLevel(9)) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    float[] fArr = new float[3];
                    cameraParameters.getFocusDistances(fArr);
                    return new float[]{fArr[0], fArr[2]};
                case AR_CAMERA_PARAMTYPE_EXPOSUREMODE /* 536870944 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUE /* 536871936 */:
                    if (SystemTools.checkMinimumApiLevel(8)) {
                        return Float.valueOf(cameraParameters.getExposureCompensationStep() * cameraParameters.getExposureCompensation());
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE /* 536872960 */:
                    if (SystemTools.checkMinimumApiLevel(8)) {
                        return new float[]{cameraParameters.getExposureCompensationStep() * cameraParameters.getMinExposureCompensation(), cameraParameters.getExposureCompensationStep() * cameraParameters.getMaxExposureCompensation()};
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCEMODE /* 536875008 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCEVALUE /* 536879104 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCERANGE /* 536887296 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_ZOOMVALUE /* 536903680 */:
                    if (SystemTools.checkMinimumApiLevel(8) && cameraParameters.isZoomSupported()) {
                        return Integer.valueOf(cameraParameters.getZoom());
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_ZOOMRANGE /* 536936448 */:
                    if (SystemTools.checkMinimumApiLevel(8) && cameraParameters.isZoomSupported()) {
                        return new int[]{0, cameraParameters.getMaxZoom()};
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_BRIGHTNESSVALUE /* 537001984 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_BRIGHTNESSRANGE /* 537133056 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_CONTRASTVALUE /* 537395200 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_CONTRASTRANGE /* 537919488 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_ROTATION /* 538968064 */:
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION /* 553648128 */:
                    return cameraParameters.getVideoStabilization() ? Boolean.TRUE : Boolean.FALSE;
                default:
                    return null;
            }
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
    }

    public boolean init() {
        this.cameraCacheInfo = new Vector<>();
        this.cameraCacheInfoIndexCache = new HashMap<>();
        return true;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        long jNanoTime = System.nanoTime();
        SystemTools.checkMinimumApiLevel(18);
        Integer num = this.cameraCacheInfoIndexCache.get(camera);
        if (num == null) {
            SystemTools.checkMinimumApiLevel(18);
            return;
        }
        int iIntValue = num.intValue();
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(iIntValue);
        if (cameraCacheInfo == null) {
            SystemTools.checkMinimumApiLevel(18);
            return;
        }
        newFrameAvailable(cameraCacheInfo.deviceHandle, iIntValue, cameraCacheInfo.bufferWidth, cameraCacheInfo.bufferHeight, cameraCacheInfo.bufferFormatPL, bArr, jNanoTime);
        camera.addCallbackBuffer(bArr);
        SystemTools.checkMinimumApiLevel(18);
    }

    public int open(long j, int i, int i2, int i3, String str, int[] iArr, int[] iArr2) {
        if (!checkPermission()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        int cameraDeviceIndex = getCameraDeviceIndex(i, i2, i3);
        if (cameraDeviceIndex < 0) {
            return -1;
        }
        int size = this.cameraCacheInfo.size();
        boolean z = false;
        CameraCacheInfo cameraCacheInfo = null;
        int size2 = 0;
        while (true) {
            if (size2 >= size) {
                size2 = -1;
                break;
            }
            cameraCacheInfo = this.cameraCacheInfo.get(size2);
            if (cameraCacheInfo.deviceID == cameraDeviceIndex) {
                break;
            }
            size2++;
        }
        if (size2 < 0) {
            cameraCacheInfo = new CameraCacheInfo();
            cameraCacheInfo.deviceID = cameraDeviceIndex;
            cameraCacheInfo.deviceHandle = j;
            cameraCacheInfo.camera = null;
            cameraCacheInfo.surface = null;
            cameraCacheInfo.buffer = null;
            cameraCacheInfo.overrideWidth = 0;
            cameraCacheInfo.requestWidth = 0;
            cameraCacheInfo.bufferWidth = 0;
            cameraCacheInfo.overrideHeight = 0;
            cameraCacheInfo.requestHeight = 0;
            cameraCacheInfo.bufferHeight = 0;
            cameraCacheInfo.bufferFormatPL = AR_CAMERA_IMAGE_FORMAT_UNKNOWN;
            cameraCacheInfo.overrideFormatAndroid = 0;
            cameraCacheInfo.requestFormatAndroid = 0;
            cameraCacheInfo.caps = null;
            cameraCacheInfo.status = AR_CAMERA_STATUS_UNINITIALIZED;
            cameraCacheInfo.isAutoFocusing = false;
        }
        cameraCacheInfo.bufferSize = 0;
        int i4 = 10;
        boolean z2 = false;
        while (true) {
            try {
                if (SystemTools.checkMinimumApiLevel(9)) {
                    cameraCacheInfo.camera = Camera.open(cameraCacheInfo.deviceID);
                } else if (cameraCacheInfo.deviceID == 0) {
                    cameraCacheInfo.camera = Camera.open();
                }
                z2 = cameraCacheInfo.camera != null;
            } catch (Exception unused) {
            }
            if (!z2 && i4 > 0) {
                try {
                    synchronized (this) {
                        try {
                            wait(250L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            if (z2) {
                break;
            }
            int i5 = i4 - 1;
            if (i4 <= 0) {
                break;
            }
            i4 = i5;
        }
        if (cameraCacheInfo.camera == null) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        boolean z3 = (iArr != null && iArr.length > 0) || (iArr2 != null && iArr2.length > 0);
        if (str != null && str.length() > 0) {
            z = true;
        }
        if (z3 || z) {
            Camera.Parameters cameraParameters = getCameraParameters(cameraCacheInfo.camera);
            if (cameraParameters == null) {
                SystemTools.setSystemErrorCode(6);
                return -1;
            }
            if (z3) {
                if (iArr != null && iArr.length != 5) {
                    SystemTools.setSystemErrorCode(2);
                    return -1;
                }
                if (!setCameraCaptureParams(cameraCacheInfo, cameraParameters, iArr, iArr2)) {
                    SystemTools.setSystemErrorCode(6);
                    return -1;
                }
            }
            if (z && !setCustomCameraParams(cameraParameters, str)) {
                SystemTools.setSystemErrorCode(2);
                return -1;
            }
            try {
                cameraCacheInfo.camera.setParameters(cameraParameters);
                if (!checkSamsungHighFPS(cameraCacheInfo)) {
                    return -1;
                }
            } catch (Exception unused3) {
                SystemTools.setSystemErrorCode(6);
                return -1;
            }
        }
        cameraCacheInfo.status = AR_CAMERA_STATUS_OPENED;
        if (size2 < 0) {
            this.cameraCacheInfo.add(cameraCacheInfo);
            size2 = this.cameraCacheInfo.size() - 1;
        }
        this.cameraCacheInfoIndexCache.put(cameraCacheInfo.camera, Integer.valueOf(size2));
        return size2;
    }

    public boolean setCaptureInfo(int i, int[] iArr, int[] iArr2) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        if (iArr.length != 5) {
            SystemTools.setSystemErrorCode(2);
            return false;
        }
        Camera.Parameters cameraParameters = getCameraParameters(cameraCacheInfo.camera);
        if (cameraParameters == null) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
        if (!setCameraCaptureParams(cameraCacheInfo, cameraParameters, iArr, iArr2)) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
        try {
            cameraCacheInfo.camera.setParameters(cameraParameters);
            return checkSamsungHighFPS(cameraCacheInfo);
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
    }

    public void setSurfaceManager(SurfaceManager surfaceManager) {
        this.surfaceManager = surfaceManager;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01dd  */
    boolean setTypedCameraParameter(int i, int i2, Object obj) {
        Camera camera;
        boolean z;
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null || (camera = cameraCacheInfo.camera) == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        Camera.Parameters cameraParameters = getCameraParameters(camera);
        if (cameraParameters == null) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
        try {
            switch (i2) {
                case AR_CAMERA_PARAMTYPE_TORCHMODE /* 536870913 */:
                    switch (((Number) obj).intValue()) {
                        case AR_CAMERA_TORCHMODE_OFF /* 805306369 */:
                            cameraParameters.setFlashMode("off");
                            break;
                        case AR_CAMERA_TORCHMODE_ON /* 805306370 */:
                            if (cameraParameters.getSupportedFlashModes().contains("torch")) {
                                cameraParameters.setFlashMode("torch");
                            } else {
                                cameraParameters.setFlashMode("on");
                            }
                            break;
                        case 805306371:
                        default:
                            SystemTools.setSystemErrorCode(3);
                            return false;
                        case AR_CAMERA_TORCHMODE_AUTO /* 805306372 */:
                            SystemTools.setSystemErrorCode(3);
                            return false;
                    }
                    z = false;
                    try {
                        cameraCacheInfo.camera.setParameters(cameraParameters);
                        if (z && i2 == AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                            try {
                                cameraCacheInfo.isAutoFocusing = true;
                                cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean z2, Camera camera2) {
                                        Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                        if (obj2 == null) {
                                            return;
                                        }
                                        CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                        if (cameraCacheInfo2 == null) {
                                            return;
                                        }
                                        cameraCacheInfo2.isAutoFocusing = false;
                                    }
                                });
                            } catch (Exception unused) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            break;
                        }
                        return true;
                    } catch (Exception unused2) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                case AR_CAMERA_PARAMTYPE_FOCUSMODE /* 536870914 */:
                    cameraCacheInfo.camera.cancelAutoFocus();
                    switch (((Number) obj).intValue()) {
                        case AR_CAMERA_FOCUSMODE_AUTO /* 805306400 */:
                            cameraParameters.setFocusMode("auto");
                            z = true;
                            cameraCacheInfo.camera.setParameters(cameraParameters);
                            if (z) {
                                cameraCacheInfo.isAutoFocusing = true;
                                cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean z2, Camera camera2) {
                                        Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                        if (obj2 == null) {
                                            return;
                                        }
                                        CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                        if (cameraCacheInfo2 == null) {
                                            return;
                                        }
                                        cameraCacheInfo2.isAutoFocusing = false;
                                    }
                                });
                                break;
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO /* 805306432 */:
                            if (!cameraParameters.getSupportedFocusModes().contains("continuous-video")) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            cameraParameters.setFocusMode("continuous-video");
                            z = false;
                            cameraCacheInfo.camera.setParameters(cameraParameters);
                            if (z) {
                                cameraCacheInfo.isAutoFocusing = true;
                                cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean z2, Camera camera2) {
                                        Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                        if (obj2 == null) {
                                            return;
                                        }
                                        CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                        if (cameraCacheInfo2 == null) {
                                            return;
                                        }
                                        cameraCacheInfo2.isAutoFocusing = false;
                                    }
                                });
                                break;
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_MACRO /* 805306496 */:
                            cameraParameters.setFocusMode("macro");
                            z = false;
                            cameraCacheInfo.camera.setParameters(cameraParameters);
                            if (z) {
                                cameraCacheInfo.isAutoFocusing = true;
                                cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean z2, Camera camera2) {
                                        Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                        if (obj2 == null) {
                                            return;
                                        }
                                        CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                        if (cameraCacheInfo2 == null) {
                                            return;
                                        }
                                        cameraCacheInfo2.isAutoFocusing = false;
                                    }
                                });
                                break;
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_INFINITY /* 805306624 */:
                            cameraParameters.setFocusMode("infinity");
                            z = false;
                            cameraCacheInfo.camera.setParameters(cameraParameters);
                            if (z) {
                                cameraCacheInfo.isAutoFocusing = true;
                                cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean z2, Camera camera2) {
                                        Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                        if (obj2 == null) {
                                            return;
                                        }
                                        CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                        if (cameraCacheInfo2 == null) {
                                            return;
                                        }
                                        cameraCacheInfo2.isAutoFocusing = false;
                                    }
                                });
                                break;
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_FIXED /* 805306880 */:
                            cameraParameters.setFocusMode("fixed");
                            z = false;
                            cameraCacheInfo.camera.setParameters(cameraParameters);
                            if (z) {
                                cameraCacheInfo.isAutoFocusing = true;
                                cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean z2, Camera camera2) {
                                        Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                        if (obj2 == null) {
                                            return;
                                        }
                                        CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                        if (cameraCacheInfo2 == null) {
                                            return;
                                        }
                                        cameraCacheInfo2.isAutoFocusing = false;
                                    }
                                });
                                break;
                            }
                            return true;
                        default:
                            SystemTools.setSystemErrorCode(3);
                            return false;
                    }
                case AR_CAMERA_PARAMTYPE_FOCUSVALUE /* 536870916 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_FOCUSRANGE /* 536870920 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_EXPOSUREMODE /* 536870944 */:
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue != AR_CAMERA_EXPOSUREMODE_LOCKED) {
                        if (iIntValue != AR_CAMERA_EXPOSUREMODE_CONTINUOUSAUTO) {
                            SystemTools.setSystemErrorCode(3);
                            return false;
                        }
                        if (cameraParameters.isAutoExposureLockSupported()) {
                            cameraParameters.setAutoExposureLock(false);
                        }
                    } else if (cameraParameters.isAutoExposureLockSupported()) {
                        cameraParameters.setAutoExposureLock(true);
                    }
                    z = false;
                    cameraCacheInfo.camera.setParameters(cameraParameters);
                    if (z) {
                        cameraCacheInfo.isAutoFocusing = true;
                        cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                            @Override // android.hardware.Camera.AutoFocusCallback
                            public void onAutoFocus(boolean z2, Camera camera2) {
                                Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                if (obj2 == null) {
                                    return;
                                }
                                CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                if (cameraCacheInfo2 == null) {
                                    return;
                                }
                                cameraCacheInfo2.isAutoFocusing = false;
                            }
                        });
                        break;
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_ISO /* 536870976 */:
                    String string = Integer.toString(((Number) obj).intValue());
                    String str = cameraParameters.get("iso-values");
                    if (str != null) {
                        String[] strArrSplit = str.split(",");
                        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                            if (strArrSplit[i3].toLowerCase().contains(string.toLowerCase())) {
                                string = strArrSplit[i3];
                            }
                        }
                    }
                    cameraParameters.set("iso", string);
                    z = false;
                    cameraCacheInfo.camera.setParameters(cameraParameters);
                    if (z) {
                        cameraCacheInfo.isAutoFocusing = true;
                        cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                            @Override // android.hardware.Camera.AutoFocusCallback
                            public void onAutoFocus(boolean z2, Camera camera2) {
                                Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                if (obj2 == null) {
                                    return;
                                }
                                CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                if (cameraCacheInfo2 == null) {
                                    return;
                                }
                                cameraCacheInfo2.isAutoFocusing = false;
                            }
                        });
                        break;
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUE /* 536871936 */:
                    if (!SystemTools.checkMinimumApiLevel(8)) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    float fFloatValue = ((Number) obj).floatValue();
                    float exposureCompensationStep = cameraParameters.getExposureCompensationStep();
                    if (exposureCompensationStep == 0.0f) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    cameraParameters.setExposureCompensation(Math.round(fFloatValue / exposureCompensationStep));
                    z = false;
                    cameraCacheInfo.camera.setParameters(cameraParameters);
                    if (z) {
                        cameraCacheInfo.isAutoFocusing = true;
                        cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                            @Override // android.hardware.Camera.AutoFocusCallback
                            public void onAutoFocus(boolean z2, Camera camera2) {
                                Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                if (obj2 == null) {
                                    return;
                                }
                                CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                if (cameraCacheInfo2 == null) {
                                    return;
                                }
                                cameraCacheInfo2.isAutoFocusing = false;
                            }
                        });
                        break;
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE /* 536872960 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCEMODE /* 536875008 */:
                    int iIntValue2 = ((Number) obj).intValue();
                    if (iIntValue2 != AR_CAMERA_WHITEBALANCEMODE_LOCKED) {
                        if (iIntValue2 != AR_CAMERA_WHITEBALANCEMODE_CONTINUOUSAUTO) {
                            SystemTools.setSystemErrorCode(3);
                            SystemTools.logSystemError("Cannot set unknown white balance mode (" + iIntValue2 + ")");
                            return false;
                        }
                        if (cameraParameters.isAutoWhiteBalanceLockSupported()) {
                            cameraParameters.setAutoWhiteBalanceLock(false);
                        }
                    } else if (cameraParameters.isAutoWhiteBalanceLockSupported()) {
                        cameraParameters.setAutoWhiteBalanceLock(true);
                    }
                    z = false;
                    cameraCacheInfo.camera.setParameters(cameraParameters);
                    if (z) {
                        cameraCacheInfo.isAutoFocusing = true;
                        cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                            @Override // android.hardware.Camera.AutoFocusCallback
                            public void onAutoFocus(boolean z2, Camera camera2) {
                                Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                if (obj2 == null) {
                                    return;
                                }
                                CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                if (cameraCacheInfo2 == null) {
                                    return;
                                }
                                cameraCacheInfo2.isAutoFocusing = false;
                            }
                        });
                        break;
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCEVALUE /* 536879104 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCERANGE /* 536887296 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_ZOOMVALUE /* 536903680 */:
                    if (!SystemTools.checkMinimumApiLevel(8) || !cameraParameters.isZoomSupported()) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    cameraParameters.setZoom(((Number) obj).intValue());
                    z = false;
                    cameraCacheInfo.camera.setParameters(cameraParameters);
                    if (z) {
                        cameraCacheInfo.isAutoFocusing = true;
                        cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                            @Override // android.hardware.Camera.AutoFocusCallback
                            public void onAutoFocus(boolean z2, Camera camera2) {
                                Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                if (obj2 == null) {
                                    return;
                                }
                                CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                if (cameraCacheInfo2 == null) {
                                    return;
                                }
                                cameraCacheInfo2.isAutoFocusing = false;
                            }
                        });
                        break;
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_ZOOMRANGE /* 536936448 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_BRIGHTNESSVALUE /* 537001984 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_BRIGHTNESSRANGE /* 537133056 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_CONTRASTVALUE /* 537395200 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_CONTRASTRANGE /* 537919488 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_ROTATION /* 538968064 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_RECORDING_HINT /* 541065216 */:
                    int iIntValue3 = ((Number) obj).intValue();
                    if (SystemTools.checkMinimumApiLevel(14)) {
                        cameraParameters.setRecordingHint(iIntValue3 != 0);
                    } else {
                        cameraParameters.set("recording-hint", iIntValue3 != 0 ? "true" : "false");
                    }
                    z = false;
                    cameraCacheInfo.camera.setParameters(cameraParameters);
                    if (z) {
                        cameraCacheInfo.isAutoFocusing = true;
                        cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                            @Override // android.hardware.Camera.AutoFocusCallback
                            public void onAutoFocus(boolean z2, Camera camera2) {
                                Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                if (obj2 == null) {
                                    return;
                                }
                                CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                if (cameraCacheInfo2 == null) {
                                    return;
                                }
                                cameraCacheInfo2.isAutoFocusing = false;
                            }
                        });
                        break;
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION /* 553648128 */:
                    if (((Boolean) obj).booleanValue()) {
                        cameraParameters.setVideoStabilization(true);
                    } else {
                        cameraParameters.setVideoStabilization(false);
                    }
                    z = false;
                    cameraCacheInfo.camera.setParameters(cameraParameters);
                    if (z) {
                        cameraCacheInfo.isAutoFocusing = true;
                        cameraCacheInfo.camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.vuforia.ar.pl.Camera1_Preview.1
                            @Override // android.hardware.Camera.AutoFocusCallback
                            public void onAutoFocus(boolean z2, Camera camera2) {
                                Object obj2 = Camera1_Preview.this.cameraCacheInfoIndexCache.get(camera2);
                                if (obj2 == null) {
                                    return;
                                }
                                CameraCacheInfo cameraCacheInfo2 = Camera1_Preview.this.getCameraCacheInfo(((Integer) obj2).intValue());
                                if (cameraCacheInfo2 == null) {
                                    return;
                                }
                                cameraCacheInfo2.isAutoFocusing = false;
                            }
                        });
                        break;
                    }
                    return true;
                default:
                    return false;
            }
        } catch (Exception unused3) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
    }

    public boolean start(int i) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        if (!setupPreviewBuffer(cameraCacheInfo)) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
        try {
            cameraCacheInfo.camera.startPreview();
            cameraCacheInfo.status = AR_CAMERA_STATUS_CAPTURE_RUNNING;
            return true;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
    }

    public boolean stop(int i) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        try {
            cameraCacheInfo.camera.stopPreview();
            cameraCacheInfo.status = AR_CAMERA_STATUS_OPENED;
            return true;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
    }
}
