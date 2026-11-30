package com.vuforia.ar.pl;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Semaphore;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@TargetApi(21)
public class Camera2_Preview {
    private static final int AR_CAMERA_DIRECTION_BACK = 268443665;
    private static final int AR_CAMERA_DIRECTION_FRONT = 268443666;
    private static final int AR_CAMERA_DIRECTION_UNKNOWN = 268443664;
    private static final int AR_CAMERA_EXPOSUREMODE_AUTO = 805314560;
    private static final int AR_CAMERA_EXPOSUREMODE_CONTINUOUSAUTO = 805322752;
    private static final int AR_CAMERA_EXPOSUREMODE_LOCKED = 805310464;
    private static final int AR_CAMERA_EXPOSUREMODE_MANUAL = 805339136;
    private static final int AR_CAMERA_EXPOSUREMODE_SHUTTER_PRIORITY = 805371904;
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
    private static final int AR_CAMERA_IMAGE_FORMAT_NV16 = 268439816;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGB24 = 268439811;
    private static final int AR_CAMERA_IMAGE_FORMAT_RGB565 = 268439810;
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
    private static final String FOCUS_MODE_INFINITY_TAG = "infinity";
    private static final int MAX_HIGHEST_FPS_ALLOWED = 300;
    private static final int MAX_LOWEST_FPS_ALLOWED = 150;
    private static final String MODULENAME = "Camera2_Preview";
    private static final int NUM_CAPTURE_BUFFERS = 2;
    private static final int NUM_MAX_CAMERAOPEN_RETRY = 10;
    private static final int TIME_CAMERAOPEN_RETRY_DELAY_MS = 250;
    private static final int _NUM_CAMERA_CAPSINFO_VALUE_ = 6;
    private static final int _NUM_CAMERA_CAPTUREINFO_VALUE_ = 5;
    private CameraManager mCameraManager;
    private Context mContext;
    private static final int AR_CAMERA_IMAGE_FORMAT_NV21 = 268439817;
    private static final int AR_CAMERA_IMAGE_FORMAT_NV12 = 268439815;
    private static final int AR_CAMERA_IMAGE_FORMAT_YV12 = 268439818;
    private static final int AR_CAMERA_IMAGE_FORMAT_YUV420P = 268439828;
    private static final int[] CAMERA_VALID_IMAGE_FORMAT_PL = {AR_CAMERA_IMAGE_FORMAT_NV21, AR_CAMERA_IMAGE_FORMAT_NV12, AR_CAMERA_IMAGE_FORMAT_YV12, AR_CAMERA_IMAGE_FORMAT_YUV420P};
    private static final Range<Integer> EMPTY_RANGE = new Range<>(0, 0);
    private static final float[] DEFAULT_REGION = {0.5f, 0.5f, 1.0f};
    private Semaphore mOpenCloseSemaphore = new Semaphore(1);
    private int mIsPermissionGranted = -1;
    private Vector<CameraCacheInfo> mCameraCacheInfos = null;
    private Vector<CameraCacheInfo> mCameraCacheInfosInProgress = null;
    private HashMap<ImageReader, Integer> mCameraCacheInfoIndexCache = null;

    private class AutofocusRunner extends CameraCaptureSession.CaptureCallback {
        private CameraCacheInfo mCCI;
        private CaptureRequest mCancelRequest = null;
        private CaptureRequest mFocusRequest = null;

        public AutofocusRunner(CameraCacheInfo cameraCacheInfo) {
            this.mCCI = cameraCacheInfo;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (captureRequest.equals(this.mCancelRequest) && num.intValue() == 0) {
                try {
                    cameraCaptureSession.capture(this.mFocusRequest, this, this.mCCI.handler);
                } catch (Exception unused) {
                    this.mCCI.isAutoFocusing = false;
                }
            } else if (captureRequest.equals(this.mFocusRequest)) {
                this.mCCI.isPendingAutoFocusCompletion = true;
            }
        }

        public boolean triggerAutofocus() throws CameraAccessException {
            CaptureRequest.Builder builder;
            CameraCacheInfo cameraCacheInfo = this.mCCI;
            if (cameraCacheInfo != null && (builder = cameraCacheInfo.builder) != null && cameraCacheInfo.session != null) {
                CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                Integer num = (Integer) builder.get(key);
                if (key != null && num != null) {
                    if (num.intValue() != 1 && num.intValue() != 2) {
                        return false;
                    }
                    CameraCacheInfo cameraCacheInfo2 = this.mCCI;
                    cameraCacheInfo2.isAutoFocusing = true;
                    CaptureRequest.Builder builder2 = cameraCacheInfo2.builder;
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_TRIGGER;
                    builder2.set(key2, 2);
                    this.mCancelRequest = this.mCCI.builder.build();
                    this.mCCI.builder.set(key2, 0);
                    this.mCCI.builder.set(key2, 1);
                    this.mFocusRequest = this.mCCI.builder.build();
                    this.mCCI.builder.set(key2, 0);
                    CameraCacheInfo cameraCacheInfo3 = this.mCCI;
                    cameraCacheInfo3.session.capture(this.mCancelRequest, this, cameraCacheInfo3.handler);
                    return true;
                }
            }
            return false;
        }
    }

    public class CameraCacheInfo {
        int bufferFormatPL;
        int bufferHeight;
        int bufferWidth;
        CaptureRequest.Builder builder;
        int[] caps;
        CameraCharacteristics characteristics;
        CameraDevice device;
        long deviceHandle;
        int deviceID;
        String deviceIDString;
        Handler handler;
        Semaphore imageSemaphore;
        Image[] images;
        boolean isAutoExposing;
        boolean isAutoFocusing;
        boolean isPendingAutoExposureCompletion;
        boolean isPendingAutoFocusCompletion;
        CaptureResult lastResult;
        Object lastResultTag;
        int overrideFormatAndroid;
        int overrideFormatPL;
        int overrideHeight;
        int overrideWidth;
        ImageReader reader;
        int requestFormatAndroid;
        int requestFormatPL;
        int requestFramerate;
        int requestHeight;
        int requestWidth;
        CameraCaptureSession session;
        int status;
        List<Surface> surfaces;
        HandlerThread thread;

        public CameraCacheInfo() {
        }
    }

    private class ExposureRunner extends CameraCaptureSession.CaptureCallback {
        private CameraCacheInfo mCCI;
        private CaptureRequest mCancelRequest;
        private CaptureRequest mExposureRequest;

        public ExposureRunner(CameraCacheInfo cameraCacheInfo) {
            this.mCCI = cameraCacheInfo;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
            if (captureRequest.equals(this.mCancelRequest)) {
                try {
                    cameraCaptureSession.capture(this.mExposureRequest, this, this.mCCI.handler);
                } catch (Exception unused) {
                    this.mCCI.isAutoExposing = false;
                }
            } else if (captureRequest.equals(this.mExposureRequest)) {
                this.mCCI.isPendingAutoExposureCompletion = true;
            }
        }

        public void triggerAutoExposure() throws CameraAccessException {
            CameraCacheInfo cameraCacheInfo = this.mCCI;
            cameraCacheInfo.isAutoExposing = true;
            CaptureRequest.Builder builder = cameraCacheInfo.builder;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER;
            builder.set(key, 2);
            this.mCancelRequest = this.mCCI.builder.build();
            this.mCCI.builder.set(key, 1);
            this.mExposureRequest = this.mCCI.builder.build();
            this.mCCI.builder.set(key, 0);
            CameraCacheInfo cameraCacheInfo2 = this.mCCI;
            cameraCacheInfo2.session.capture(this.mCancelRequest, this, cameraCacheInfo2.handler);
        }
    }

    public class FrameInfo {
        long exposureTime;
        int iso;
        long timestamp;

        public FrameInfo() {
        }
    }

    private class OnCameraDataAvailable implements ImageReader.OnImageAvailableListener {
        private int[] actualBufferSize;
        private int actualCaptureFormat;
        FrameInfo info;
        private long prevTimestamp;

        private OnCameraDataAvailable() {
            this.actualCaptureFormat = Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_UNKNOWN;
            this.actualBufferSize = null;
            this.prevTimestamp = -1L;
            this.info = Camera2_Preview.this.new FrameInfo();
        }

        private int[] calculateActualBufferSize(long j, long j2, long j3, int i, int i2, int i3, int i4, int i5) {
            if ((i5 != Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_NV12 && i5 != Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_NV21) || ((long) (i4 * i3)) + j == j2) {
                if (i5 != Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_YV12 && i5 != Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_YUV420P) {
                    return null;
                }
                if (((long) (i4 * i3)) + j == j2 && j2 + ((long) ((i4 / 2) * (i3 / 2))) == j3) {
                    return null;
                }
            }
            int[] iArr = new int[6];
            iArr[0] = i;
            long j4 = j2 - j;
            int i6 = (int) (j4 / ((long) i));
            iArr[1] = i6;
            iArr[4] = (int) (j4 - ((long) (i6 * i)));
            iArr[2] = i2;
            if (i5 == Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_NV12 || i5 == Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_NV21) {
                iArr[3] = i4 / 2;
                iArr[5] = 0;
                return iArr;
            }
            if (i5 != Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_YV12 && i5 != Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_YUV420P) {
                return iArr;
            }
            long j5 = j3 - j2;
            int i7 = (int) (j5 / ((long) i2));
            iArr[3] = i7;
            iArr[5] = (int) (j5 - ((long) (i7 * i2)));
            return iArr;
        }

        /* JADX WARN: Failed to calculate best type for var: r15v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v0 ??, new type: android.media.Image$Plane
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v0 ??, new type: android.media.Image$Plane
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: android.media.Image$Plane
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: android.media.Image$Plane
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r15v2 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: android.media.Image$Plane
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r20v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r20v0 ??, new type: android.media.Image
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r2v5 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v5 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r2v5 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v5 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r5v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 ??, new type: android.media.Image$Plane[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r5v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 ??, new type: android.media.Image$Plane[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r5v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: android.media.Image$Plane
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r5v1 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: android.media.Image$Plane
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to set immutable type for var: r20v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r20v0 ??, new type: android.media.Image
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v5 ??, new type: int
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 5 more
            */
        private int getImageFormat(android.media.Image r20) {
            /*
                Method dump skipped, instruction units count: 341
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.vuforia.ar.pl.Camera2_Preview.OnCameraDataAvailable.getImageFormat(android.media.Image):int");
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireLatestImage;
            Trace.beginSection("onImageAvailable (java)");
            Integer num = (Integer) Camera2_Preview.this.mCameraCacheInfoIndexCache.get(imageReader);
            if (num == null) {
                Trace.endSection();
                return;
            }
            CameraCacheInfo cameraCacheInfo = (CameraCacheInfo) Camera2_Preview.this.mCameraCacheInfos.get(num.intValue());
            if (cameraCacheInfo == null) {
                Trace.endSection();
                return;
            }
            if (!cameraCacheInfo.imageSemaphore.tryAcquire()) {
                DebugLog.LOGE(Camera2_Preview.MODULENAME, "Unable to acquire image semaphore, need to free some buffers!!");
                Trace.endSection();
                return;
            }
            if (imageReader.getMaxImages() > 0 && (imageAcquireLatestImage = imageReader.acquireLatestImage()) != null) {
                this.info.timestamp = imageAcquireLatestImage.getTimestamp();
                CaptureResult captureResult = cameraCacheInfo.lastResult;
                if (captureResult != null) {
                    Long l = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                    if (l != null) {
                        this.info.exposureTime = l.longValue();
                        this.info.timestamp += l.longValue();
                    }
                    Integer num2 = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
                    if (num2 != null) {
                        this.info.iso = num2.intValue();
                    }
                }
                long j = this.info.timestamp;
                if (j > this.prevTimestamp) {
                    this.prevTimestamp = j;
                    if (this.actualCaptureFormat == Camera2_Preview.AR_CAMERA_IMAGE_FORMAT_UNKNOWN) {
                        this.actualCaptureFormat = getImageFormat(imageAcquireLatestImage);
                    }
                    Camera2_Preview.this.newFrameAvailable(cameraCacheInfo.deviceHandle, num.intValue(), cameraCacheInfo.bufferWidth, cameraCacheInfo.bufferHeight, this.actualBufferSize, this.actualCaptureFormat, imageAcquireLatestImage.getPlanes()[0].getBuffer(), this.info);
                }
                imageAcquireLatestImage.close();
            }
            cameraCacheInfo.imageSemaphore.release();
            Trace.endSection();
        }
    }

    private class OnFrameCapturedCallback extends CameraCaptureSession.CaptureCallback {
        CameraCacheInfo mCCI;

        public OnFrameCapturedCallback(CameraCacheInfo cameraCacheInfo) {
            this.mCCI = cameraCacheInfo;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            CameraCacheInfo cameraCacheInfo = this.mCCI;
            if (cameraCacheInfo != null) {
                cameraCacheInfo.lastResult = totalCaptureResult;
                cameraCacheInfo.lastResultTag = captureRequest.getTag();
            }
            if (this.mCCI.isPendingAutoFocusCompletion) {
                Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num.intValue() == 4 || num.intValue() == 5) {
                    CameraCacheInfo cameraCacheInfo2 = this.mCCI;
                    cameraCacheInfo2.isAutoFocusing = false;
                    cameraCacheInfo2.isPendingAutoFocusCompletion = false;
                }
            }
            if (this.mCCI.isPendingAutoExposureCompletion) {
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num2.intValue() != 2) {
                    if (num2.intValue() == 3) {
                        CameraCacheInfo cameraCacheInfo3 = this.mCCI;
                        cameraCacheInfo3.isAutoExposing = false;
                        cameraCacheInfo3.isPendingAutoExposureCompletion = false;
                        return;
                    }
                    return;
                }
                this.mCCI.builder.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.TRUE);
                try {
                    cameraCaptureSession.setRepeatingRequest(this.mCCI.builder.build(), this, this.mCCI.handler);
                } catch (Exception unused) {
                    CameraCacheInfo cameraCacheInfo4 = this.mCCI;
                    cameraCacheInfo4.isAutoExposing = false;
                    cameraCacheInfo4.isPendingAutoExposureCompletion = false;
                }
            }
        }
    }

    static /* synthetic */ long access$300(Camera2_Preview camera2_Preview, ByteBuffer byteBuffer) {
        return camera2_Preview.getBufferAddress(byteBuffer);
    }

    private boolean checkCameraManager() {
        Application application;
        if (this.mCameraManager != null) {
            return true;
        }
        Activity activityFromNative = SystemTools.getActivityFromNative();
        if (activityFromNative == null || (application = activityFromNative.getApplication()) == null) {
            return false;
        }
        CameraManager cameraManager = (CameraManager) application.getSystemService("camera");
        this.mCameraManager = cameraManager;
        return cameraManager != null;
    }

    private boolean checkIntegerCharacteristic(int i, CameraCharacteristics.Key<Integer> key, int i2) {
        if (!checkCameraManager()) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        Integer num = (Integer) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        return num != null && num.intValue() >= i2;
    }

    public static boolean checkMinimumHardwareSupportLevel(int i, int i2) {
        int i3;
        if (i != AR_CAMERA_DIRECTION_BACK) {
            i3 = i == AR_CAMERA_DIRECTION_FRONT ? 0 : 1;
            return false;
        }
        try {
            CameraManager cameraManager = (CameraManager) SystemTools.getActivityFromNative().getSystemService("camera");
            if (cameraManager == null) {
                return false;
            }
            for (String str : cameraManager.getCameraIdList()) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                if (((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == i3) {
                    return compareHardwareSupportLevel(((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue(), i2) >= 0;
                }
            }
            return false;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
        }
    }

    private boolean checkPermission() {
        if (this.mIsPermissionGranted == 0) {
            return true;
        }
        try {
            Activity activityFromNative = SystemTools.getActivityFromNative();
            int iCheckPermission = activityFromNative.getPackageManager().checkPermission("android.permission.CAMERA", activityFromNative.getPackageName());
            this.mIsPermissionGranted = iCheckPermission;
            return iCheckPermission == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private void cleanupHandlerThread(CameraCacheInfo cameraCacheInfo) {
        cameraCacheInfo.handler = null;
        cameraCacheInfo.thread.quitSafely();
        cameraCacheInfo.thread = null;
    }

    private static int compareHardwareSupportLevel(int i, int i2) {
        if (i == i2) {
            return 0;
        }
        if (i == 2) {
            return i2 >= 0 ? -1 : 1;
        }
        if (i2 == 2) {
            return i >= 0 ? 1 : -1;
        }
        return i - i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native long getBufferAddress(ByteBuffer byteBuffer);

    private CameraCacheInfo getCameraCacheInfo(int i) {
        if (i < 0 || i >= this.mCameraCacheInfos.size()) {
            return null;
        }
        return this.mCameraCacheInfos.get(i);
    }

    private int getCameraDeviceIndex(int i, int i2, int i3) {
        int i4;
        switch (i3) {
            case AR_CAMERA_DIRECTION_UNKNOWN /* 268443664 */:
                i4 = -1;
                break;
            case AR_CAMERA_DIRECTION_BACK /* 268443665 */:
                i4 = 1;
                break;
            case AR_CAMERA_DIRECTION_FRONT /* 268443666 */:
                i4 = 0;
                break;
            default:
                SystemTools.setSystemErrorCode(2);
                return -1;
        }
        try {
            String[] cameraIdList = this.mCameraManager.getCameraIdList();
            for (int i5 = 0; i5 < cameraIdList.length; i5++) {
                CameraCharacteristics cameraCharacteristics = this.mCameraManager.getCameraCharacteristics(cameraIdList[i5]);
                if ((i4 < 0 || i4 == ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue()) && (i < 0 || i == i5)) {
                    return i5;
                }
            }
        } catch (CameraAccessException | IllegalArgumentException unused) {
        }
        SystemTools.setSystemErrorCode(6);
        return -1;
    }

    private float[] getRegion(int i, CaptureResult.Key<MeteringRectangle[]> key) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null || cameraCacheInfo.characteristics == null) {
            SystemTools.setSystemErrorCode(4);
            return null;
        }
        CaptureResult captureResult = cameraCacheInfo.lastResult;
        if (captureResult == null) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
        MeteringRectangle[] meteringRectangleArr = (MeteringRectangle[]) captureResult.get(key);
        if (meteringRectangleArr == null || meteringRectangleArr.length <= 0) {
            return DEFAULT_REGION;
        }
        Rect rect = (Rect) cameraCacheInfo.characteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect == null) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
        if (meteringRectangleArr.length > 1) {
            SystemTools.logSystemError("WARNING: More than one metering region found.");
        }
        if (meteringRectangleArr[0].getMeteringWeight() == 0) {
            return DEFAULT_REGION;
        }
        RectF rectF = new RectF(meteringRectangleArr[0].getRect());
        rectF.left /= rect.width() - 1;
        rectF.top /= rect.height() - 1;
        rectF.right /= rect.width() - 1;
        float fHeight = rectF.bottom / (rect.height() - 1);
        rectF.bottom = fHeight;
        float f = rectF.left;
        float f2 = rectF.right;
        float f3 = rectF.top;
        return new float[]{(f + f2) * 0.5f, (f3 + fHeight) * 0.5f, Math.max(f2 - f, fHeight - f3)};
    }

    private List<Integer> getSupportedPreviewFrameRates(CameraCharacteristics cameraCharacteristics) {
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        int iMin = Integer.MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        for (Range range : rangeArr) {
            iMin = Math.min(iMin, ((Integer) range.getLower()).intValue());
            iMax = Math.max(iMax, ((Integer) range.getUpper()).intValue());
        }
        LinkedList linkedList = new LinkedList();
        if (iMin < 0 || iMin >= MAX_LOWEST_FPS_ALLOWED || iMax < 0 || iMax >= MAX_HIGHEST_FPS_ALLOWED) {
            DebugLog.LOGW(MODULENAME, String.format("Detected odd fps values from Camera2 API: low=%d, high=%d.  Using saner defaults instead.", Integer.valueOf(iMin), Integer.valueOf(iMax)));
            linkedList.add(30);
            return linkedList;
        }
        while (iMin <= iMax) {
            for (Range range2 : rangeArr) {
                if (range2.contains(Integer.valueOf(iMin))) {
                    linkedList.add(Integer.valueOf(iMin));
                    break;
                }
            }
            iMin++;
        }
        return linkedList;
    }

    private <T> CaptureRequest.Key<T> mapStringToKey(String str, CameraCharacteristics cameraCharacteristics, T t) {
        Iterator<CaptureRequest.Key<?>> it = cameraCharacteristics.getAvailableCaptureRequestKeys().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key<T> key = (CaptureRequest.Key) it.next();
            if (key.getName().equals(str)) {
                return key;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void newFrameAvailable(long j, int i, int i2, int i3, int[] iArr, int i4, ByteBuffer byteBuffer, Object obj);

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

    private boolean setCameraCaptureParams(CameraCacheInfo cameraCacheInfo, int[] iArr, int[] iArr2) {
        int iIntValue;
        if (iArr != null || iArr2 != null) {
            cameraCacheInfo.overrideWidth = iArr2 != null ? iArr2[0] : iArr[0];
            cameraCacheInfo.overrideHeight = iArr2 != null ? iArr2[1] : iArr[1];
            cameraCacheInfo.overrideFormatPL = iArr2 != null ? iArr2[2] : iArr[2];
            cameraCacheInfo.overrideFormatAndroid = translateImageFormatPLToAndroid(iArr2 != null ? iArr2[2] : iArr[2]);
        }
        if (iArr == null) {
            return true;
        }
        if (cameraCacheInfo == null || cameraCacheInfo.builder == null || cameraCacheInfo.characteristics == null) {
            return false;
        }
        cameraCacheInfo.requestWidth = iArr[0];
        cameraCacheInfo.requestHeight = iArr[1];
        int i = iArr[2];
        cameraCacheInfo.requestFormatPL = i;
        cameraCacheInfo.requestFormatAndroid = translateImageFormatPLToAndroid(i);
        cameraCacheInfo.requestFramerate = iArr[3];
        Size[] outputSizes = ((StreamConfigurationMap) cameraCacheInfo.characteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(cameraCacheInfo.requestFormatAndroid);
        if (outputSizes == null) {
            return false;
        }
        boolean zEquals = false;
        for (Size size : outputSizes) {
            zEquals = size.equals(new Size(cameraCacheInfo.requestWidth, cameraCacheInfo.requestHeight));
            if (zEquals) {
                break;
            }
        }
        if (!zEquals) {
            return false;
        }
        Range[] rangeArr = (Range[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        Range range = null;
        int i2 = Integer.MAX_VALUE;
        for (Range range2 : rangeArr) {
            if (((Integer) range2.getLower()).intValue() >= MAX_LOWEST_FPS_ALLOWED || ((Integer) range2.getUpper()).intValue() >= MAX_HIGHEST_FPS_ALLOWED) {
                DebugLog.LOGW(MODULENAME, String.format("Detected odd fps values from Camera2 API: low=%d, high=%d.  Using first fps range as default instead of searching for perfect fit.", range2.getLower(), range2.getUpper()));
                range = rangeArr[0];
                break;
            }
            if (range2.contains(Integer.valueOf(cameraCacheInfo.requestFramerate)) && (iIntValue = ((Integer) range2.getUpper()).intValue() - ((Integer) range2.getLower()).intValue()) < i2) {
                range = range2;
                i2 = iIntValue;
            }
        }
        if (range == null) {
            return false;
        }
        cameraCacheInfo.builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        return true;
    }

    private boolean setCustomCameraParams(CameraCacheInfo cameraCacheInfo, String str) {
        if (cameraCacheInfo != null && cameraCacheInfo.builder != null && cameraCacheInfo.characteristics != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        Object obj = jSONObject.get(next);
                        Class<?> cls = obj.getClass();
                        if ((cls == String.class || cls == Integer.class) && mapStringToKey(next, cameraCacheInfo.characteristics, obj) != null) {
                            cameraCacheInfo.builder.set(mapStringToKey(next, cameraCacheInfo.characteristics, obj), obj);
                        }
                    } catch (JSONException unused) {
                    }
                    return false;
                }
                return true;
            } catch (JSONException unused2) {
            }
        }
        return false;
    }

    private boolean setRegion(int i, CaptureRequest.Key<MeteringRectangle[]> key, float f, float f2, float f3) {
        CameraCharacteristics cameraCharacteristics;
        MeteringRectangle[] meteringRectangleArr;
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null || cameraCacheInfo.builder == null || (cameraCharacteristics = cameraCacheInfo.characteristics) == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        if (f < 0.0f || f > 1.0f || f2 < 0.0f || f2 > 1.0f || f3 < 0.0f || f3 > 1.0f) {
            SystemTools.setSystemErrorCode(2);
            return false;
        }
        if (f == 0.5f && f2 == 0.5f && f3 == 1.0f) {
            meteringRectangleArr = null;
        } else {
            Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (rect == null) {
                SystemTools.setSystemErrorCode(6);
                return false;
            }
            float f4 = f3 * 0.5f;
            RectF rectF = new RectF(Math.max(f - f4, 0.0f), Math.max(f2 - f4, 0.0f), Math.min(f + f4, 1.0f), Math.min(f2 + f4, 1.0f));
            meteringRectangleArr = new MeteringRectangle[]{new MeteringRectangle(new Rect(Math.min((int) (rectF.left * rect.width()), rect.width() - 1), Math.min((int) (rectF.top * rect.height()), rect.height() - 1), Math.min((int) (rectF.right * rect.width()), rect.width() - 1), Math.min((int) (rectF.bottom * rect.height()), rect.height() - 1)), 1000)};
        }
        cameraCacheInfo.builder.set(key, meteringRectangleArr);
        CameraCaptureSession cameraCaptureSession = cameraCacheInfo.session;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
            } catch (Exception unused) {
                SystemTools.setSystemErrorCode(6);
                return false;
            }
        }
        return true;
    }

    private boolean setupPreviewBuffer(CameraCacheInfo cameraCacheInfo) {
        cameraCacheInfo.reader = ImageReader.newInstance(cameraCacheInfo.requestWidth, cameraCacheInfo.requestHeight, cameraCacheInfo.requestFormatAndroid, 2);
        cameraCacheInfo.imageSemaphore = new Semaphore(2);
        cameraCacheInfo.images = new Image[2];
        int i = cameraCacheInfo.requestWidth;
        int width = cameraCacheInfo.overrideWidth;
        if (i == width) {
            width = cameraCacheInfo.reader.getWidth();
        }
        cameraCacheInfo.bufferWidth = width;
        int i2 = cameraCacheInfo.requestHeight;
        int height = cameraCacheInfo.overrideHeight;
        if (i2 == height) {
            height = cameraCacheInfo.reader.getHeight();
        }
        cameraCacheInfo.bufferHeight = height;
        if (cameraCacheInfo.requestFormatAndroid == cameraCacheInfo.overrideFormatAndroid) {
            cameraCacheInfo.reader.getImageFormat();
        }
        int i3 = cameraCacheInfo.requestFormatPL;
        int i4 = cameraCacheInfo.overrideFormatPL;
        if (i3 != i4) {
            i3 = i4;
        }
        cameraCacheInfo.bufferFormatPL = i3;
        cameraCacheInfo.reader.setOnImageAvailableListener(new OnCameraDataAvailable(), cameraCacheInfo.handler);
        if (cameraCacheInfo.surfaces == null) {
            cameraCacheInfo.surfaces = new LinkedList();
        }
        cameraCacheInfo.surfaces.clear();
        cameraCacheInfo.surfaces.add(cameraCacheInfo.reader.getSurface());
        return true;
    }

    private int translateImageFormatPLToAndroid(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = CAMERA_VALID_IMAGE_FORMAT_PL;
            if (i2 >= iArr.length) {
                return 0;
            }
            if (i == iArr[i2]) {
                return 35;
            }
            i2++;
        }
    }

    public boolean close(int i) {
        boolean z;
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        this.mCameraCacheInfoIndexCache.remove(cameraCacheInfo.reader);
        try {
            CameraCaptureSession cameraCaptureSession = cameraCacheInfo.session;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
            }
            CameraDevice cameraDevice = cameraCacheInfo.device;
            if (cameraDevice != null) {
                cameraDevice.close();
            }
            ImageReader imageReader = cameraCacheInfo.reader;
            if (imageReader != null) {
                imageReader.close();
            }
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        cameraCacheInfo.session = null;
        cameraCacheInfo.reader = null;
        cameraCacheInfo.images = null;
        cameraCacheInfo.lastResult = null;
        cameraCacheInfo.lastResultTag = null;
        cameraCacheInfo.isAutoExposing = false;
        cameraCacheInfo.isAutoFocusing = false;
        cameraCacheInfo.isPendingAutoExposureCompletion = false;
        cameraCacheInfo.isPendingAutoFocusCompletion = false;
        cameraCacheInfo.status = AR_CAMERA_STATUS_UNINITIALIZED;
        cleanupHandlerThread(cameraCacheInfo);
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

    /* JADX WARN: Code duplicated, block: B:101:0x0218  */
    /* JADX WARN: Code duplicated, block: B:102:0x021a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    /* JADX WARN: Code duplicated, block: B:106:0x0229  */
    /* JADX WARN: Code duplicated, block: B:109:0x0237  */
    /* JADX WARN: Code duplicated, block: B:110:0x0239  */
    /* JADX WARN: Code duplicated, block: B:113:0x0246  */
    /* JADX WARN: Code duplicated, block: B:114:0x0248  */
    /* JADX WARN: Code duplicated, block: B:117:0x025a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0260 A[LOOP:0: B:118:0x025e->B:119:0x0260, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0279  */
    /* JADX WARN: Code duplicated, block: B:122:0x027d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0287 A[LOOP:1: B:123:0x0281->B:125:0x0287, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x029e A[LOOP:2: B:127:0x029c->B:128:0x029e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:67:0x0135  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0194  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x020b  */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x025a, please report this as an issue */
    public int[] getCameraCapabilities(int i) {
        int i2;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i4;
        int i5;
        Iterator<Integer> it;
        int i6;
        if (!checkCameraManager()) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return null;
        }
        int[] iArr = cameraCacheInfo.caps;
        if (iArr != null) {
            return iArr;
        }
        try {
            Size[] outputSizes = ((StreamConfigurationMap) this.mCameraManager.getCameraCharacteristics(this.mCameraManager.getCameraIdList()[cameraCacheInfo.deviceID]).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(35);
            List<Integer> supportedPreviewFrameRates = getSupportedPreviewFrameRates(cameraCacheInfo.characteristics);
            int[] iArr2 = (int[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            Arrays.sort(iArr2);
            int[] iArr3 = (int[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            Arrays.sort(iArr3);
            int length = outputSizes != null ? outputSizes.length : 0;
            int size = supportedPreviewFrameRates != null ? supportedPreviewFrameRates.size() : 0;
            int length2 = CAMERA_VALID_IMAGE_FORMAT_PL.length;
            float[] fArr = (float[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
            boolean z14 = fArr != null && fArr.length > 0;
            Boolean bool = (Boolean) cameraCacheInfo.characteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            Range range = (Range) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            boolean z15 = (range == null || EMPTY_RANGE.equals(range)) ? false : true;
            Range range2 = (Range) cameraCacheInfo.characteristics.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
            boolean z16 = (range2 == null || EMPTY_RANGE.equals(range2)) ? false : true;
            boolean z17 = (range2 == null || EMPTY_RANGE.equals((Range) cameraCacheInfo.characteristics.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE))) ? false : true;
            int[] iArr4 = (int[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
            int[] iArr5 = (int[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            if (iArr4 != null) {
                i2 = 1;
                if (iArr4.length > 1) {
                    z = true;
                }
                int[] iArr6 = new int[(length * 2) + 6 + size + length2];
                cameraCacheInfo.caps = iArr6;
                iArr6[0] = AR_CAMERA_PARAMTYPE_BASE;
                i3 = length;
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_TORCHMODE, bool.booleanValue());
                if (iArr2.length > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_FOCUSMODE, z2);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_FOCUSVALUE, z14);
                if (iArr3.length > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREMODE, z3);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREVALUE, z15);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE, z15);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ISO, z16);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ISORANGE, z16);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSURETIME, z17);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSURETIMERANGE, z17);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ZOOMVALUE, z14);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ZOOMRANGE, z14);
                setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION, z);
                cameraCacheInfo.caps[1] = AR_CAMERA_PARAMTYPE_BASE;
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_TORCHMODE, bool.booleanValue());
                if (iArr2.length > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_FOCUSMODE, z4);
                if (iArr3.length > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_EXPOSUREMODE, z5);
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_EXPOSUREVALUE, z15);
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_ISO, z16);
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_EXPOSURETIME, z17);
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_ZOOMVALUE, z14);
                setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION, z);
                cameraCacheInfo.caps[2] = AR_CAMERA_PARAMVALUE_BASE;
                if (bool.booleanValue()) {
                    setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_TORCHMODE_OFF, true);
                    setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_TORCHMODE_ON, true);
                }
                if (Arrays.binarySearch(iArr2, 1) != -1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_AUTO, z6);
                if (Arrays.binarySearch(iArr2, 3) != -1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO, z7);
                if (Arrays.binarySearch(iArr2, 2) != -1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_MACRO, z8);
                if (Arrays.binarySearch(iArr2, 0) != -1 || CaptureRequest.LENS_FOCUS_DISTANCE == null) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_INFINITY, z9);
                if (Arrays.binarySearch(iArr2, 0) != -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_FIXED, z10);
                if (Arrays.binarySearch(iArr3, 0) != -1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_EXPOSUREMODE_LOCKED, z11);
                if (Arrays.binarySearch(iArr3, 1) != -1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_EXPOSUREMODE_CONTINUOUSAUTO, z12);
                if (Arrays.binarySearch(iArr3, 1) != -1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_EXPOSUREMODE_AUTO, z13);
                int[] iArr7 = cameraCacheInfo.caps;
                iArr7[3] = i3;
                iArr7[4] = size;
                iArr7[5] = length2;
                if (i3 > 0) {
                    i4 = 6;
                    for (Size size2 : outputSizes) {
                        cameraCacheInfo.caps[i4] = size2.getWidth();
                        cameraCacheInfo.caps[i4 + 1] = size2.getHeight();
                        i4 += 2;
                    }
                } else {
                    i4 = 6;
                }
                if (size > 0) {
                    it = supportedPreviewFrameRates.iterator();
                    while (it.hasNext()) {
                        cameraCacheInfo.caps[i4] = it.next().intValue();
                        i4++;
                    }
                }
                for (int i7 : CAMERA_VALID_IMAGE_FORMAT_PL) {
                    cameraCacheInfo.caps[i4] = i7;
                    i4++;
                }
                return cameraCacheInfo.caps;
            }
            i2 = 1;
            if (iArr5 == null || iArr5.length <= i2) {
                z = false;
            } else {
                z = true;
            }
            int[] iArr8 = new int[(length * 2) + 6 + size + length2];
            cameraCacheInfo.caps = iArr8;
            iArr8[0] = AR_CAMERA_PARAMTYPE_BASE;
            i3 = length;
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_TORCHMODE, bool.booleanValue());
            if (iArr2.length > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_FOCUSMODE, z2);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_FOCUSVALUE, z14);
            if (iArr3.length > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREMODE, z3);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREVALUE, z15);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE, z15);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ISO, z16);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ISORANGE, z16);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSURETIME, z17);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_EXPOSURETIMERANGE, z17);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ZOOMVALUE, z14);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_ZOOMRANGE, z14);
            setCameraCapsBit(cameraCacheInfo, 0, AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION, z);
            cameraCacheInfo.caps[1] = AR_CAMERA_PARAMTYPE_BASE;
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_TORCHMODE, bool.booleanValue());
            if (iArr2.length > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_FOCUSMODE, z4);
            if (iArr3.length > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_EXPOSUREMODE, z5);
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_EXPOSUREVALUE, z15);
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_ISO, z16);
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_EXPOSURETIME, z17);
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_ZOOMVALUE, z14);
            setCameraCapsBit(cameraCacheInfo, 1, AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION, z);
            cameraCacheInfo.caps[2] = AR_CAMERA_PARAMVALUE_BASE;
            if (bool.booleanValue()) {
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_TORCHMODE_OFF, true);
                setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_TORCHMODE_ON, true);
            }
            if (Arrays.binarySearch(iArr2, 1) != -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_AUTO, z6);
            if (Arrays.binarySearch(iArr2, 3) != -1) {
                z7 = true;
            } else {
                z7 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO, z7);
            if (Arrays.binarySearch(iArr2, 2) != -1) {
                z8 = true;
            } else {
                z8 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_MACRO, z8);
            if (Arrays.binarySearch(iArr2, 0) != -1) {
                z9 = false;
            } else {
                z9 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_INFINITY, z9);
            if (Arrays.binarySearch(iArr2, 0) != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_FOCUSMODE_FIXED, z10);
            if (Arrays.binarySearch(iArr3, 0) != -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_EXPOSUREMODE_LOCKED, z11);
            if (Arrays.binarySearch(iArr3, 1) != -1) {
                z12 = true;
            } else {
                z12 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_EXPOSUREMODE_CONTINUOUSAUTO, z12);
            if (Arrays.binarySearch(iArr3, 1) != -1) {
                z13 = true;
            } else {
                z13 = false;
            }
            setCameraCapsBit(cameraCacheInfo, 2, AR_CAMERA_EXPOSUREMODE_AUTO, z13);
            int[] iArr9 = cameraCacheInfo.caps;
            iArr9[3] = i3;
            iArr9[4] = size;
            iArr9[5] = length2;
            if (i3 > 0) {
                i4 = 6;
                while (i6 < r0) {
                    cameraCacheInfo.caps[i4] = size2.getWidth();
                    cameraCacheInfo.caps[i4 + 1] = size2.getHeight();
                    i4 += 2;
                }
            } else {
                i4 = 6;
            }
            if (size > 0) {
                it = supportedPreviewFrameRates.iterator();
                while (it.hasNext()) {
                    cameraCacheInfo.caps[i4] = it.next().intValue();
                    i4++;
                }
            }
            while (i5 < r2) {
                cameraCacheInfo.caps[i4] = i7;
                i4++;
            }
            return cameraCacheInfo.caps;
        } catch (CameraAccessException unused) {
            SystemTools.setSystemErrorCode(6);
            return null;
        } catch (IllegalArgumentException unused2) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
    }

    public int[] getCaptureInfo(int i) {
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null) {
            SystemTools.setSystemErrorCode(4);
            return null;
        }
        try {
            int[] iArr = new int[5];
            ImageReader imageReader = cameraCacheInfo.reader;
            if (imageReader != null) {
                iArr[0] = imageReader.getWidth();
                iArr[1] = cameraCacheInfo.reader.getHeight();
            } else {
                iArr[0] = cameraCacheInfo.requestWidth;
                iArr[1] = cameraCacheInfo.requestHeight;
            }
            iArr[2] = cameraCacheInfo.requestFormatPL;
            CaptureRequest.Builder builder = cameraCacheInfo.builder;
            if (builder != null) {
                iArr[3] = ((Integer) ((Range) builder.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE)).getUpper()).intValue();
            } else {
                iArr[3] = cameraCacheInfo.requestFramerate;
            }
            iArr[4] = 1;
            return iArr;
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
        if (!checkCameraManager()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (SystemTools.checkMinimumApiLevel(21)) {
            try {
                String[] cameraIdList = this.mCameraManager.getCameraIdList();
                if (i < cameraIdList.length) {
                    int iIntValue = ((Integer) this.mCameraManager.getCameraCharacteristics(cameraIdList[i]).get(CameraCharacteristics.LENS_FACING)).intValue();
                    if (iIntValue != 0) {
                        return iIntValue != 1 ? AR_CAMERA_DIRECTION_UNKNOWN : AR_CAMERA_DIRECTION_BACK;
                    }
                    return AR_CAMERA_DIRECTION_FRONT;
                }
            } catch (Exception unused) {
                SystemTools.setSystemErrorCode(6);
                return -1;
            }
        }
        return AR_CAMERA_DIRECTION_BACK;
    }

    public float[] getExposureRegion(int i) {
        if (isExposureRegionSupported(i)) {
            return getRegion(i, CaptureResult.CONTROL_AE_REGIONS);
        }
        SystemTools.setSystemErrorCode(6);
        return null;
    }

    public float[] getFocusRegion(int i) {
        if (isFocusRegionSupported(i)) {
            return getRegion(i, CaptureResult.CONTROL_AF_REGIONS);
        }
        SystemTools.setSystemErrorCode(6);
        return null;
    }

    public int getNumberOfCameras() {
        if (!checkPermission()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (!checkCameraManager()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (SystemTools.checkMinimumApiLevel(21)) {
            try {
                return this.mCameraManager.getCameraIdList().length;
            } catch (Exception unused) {
            }
        }
        SystemTools.setSystemErrorCode(6);
        return -1;
    }

    public int getOrientation(int i) {
        if (!checkPermission()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (!checkCameraManager()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (SystemTools.checkMinimumApiLevel(21)) {
            try {
                String[] cameraIdList = this.mCameraManager.getCameraIdList();
                if (i < cameraIdList.length) {
                    return ((Integer) this.mCameraManager.getCameraCharacteristics(cameraIdList[i]).get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                }
            } catch (Exception unused) {
            }
        }
        SystemTools.setSystemErrorCode(6);
        return -1;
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
        CameraCharacteristics cameraCharacteristics;
        boolean z = false;
        boolean z2 = true;
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null || (cameraCharacteristics = cameraCacheInfo.characteristics) == null) {
            SystemTools.setSystemErrorCode(4);
            return null;
        }
        CaptureResult captureResult = cameraCacheInfo.lastResult;
        Object obj = cameraCacheInfo.lastResultTag;
        try {
            switch (i2) {
                case AR_CAMERA_PARAMTYPE_TORCHMODE /* 536870913 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key = CaptureResult.FLASH_MODE;
                    Integer num = (Integer) captureResult.get(key);
                    if (num != null && key != null) {
                        if (num.equals(2)) {
                            return Integer.valueOf(AR_CAMERA_TORCHMODE_ON);
                        }
                        if (num.equals(0)) {
                            return Integer.valueOf(AR_CAMERA_TORCHMODE_OFF);
                        }
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_FOCUSMODE /* 536870914 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key2 = CaptureResult.CONTROL_AF_MODE;
                    Integer num2 = (Integer) captureResult.get(key2);
                    if (num2 != null && key2 != null) {
                        boolean zEquals = num2.equals(1);
                        int i3 = AR_CAMERA_FOCUSMODE_FIXED;
                        if (zEquals) {
                            if (cameraCacheInfo.isAutoFocusing) {
                                i3 = AR_CAMERA_FOCUSMODE_AUTO;
                            }
                            return Integer.valueOf(i3);
                        }
                        if (!num2.equals(3) && !num2.equals(4)) {
                            if (num2.equals(0)) {
                                return FOCUS_MODE_INFINITY_TAG.equals(obj) ? Integer.valueOf(AR_CAMERA_FOCUSMODE_INFINITY) : Integer.valueOf(AR_CAMERA_FOCUSMODE_FIXED);
                            }
                            if (num2.equals(2)) {
                                return Integer.valueOf(AR_CAMERA_FOCUSMODE_MACRO);
                            }
                            SystemTools.setSystemErrorCode(6);
                            return null;
                        }
                        return Integer.valueOf(AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO);
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_FOCUSVALUE /* 536870916 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key3 = CaptureResult.LENS_FOCAL_LENGTH;
                    Float f = (Float) captureResult.get(key3);
                    if (f != null && key3 != null) {
                        return f;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_FOCUSRANGE /* 536870920 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key4 = CaptureResult.LENS_FOCUS_RANGE;
                    Pair pair = (Pair) captureResult.get(key4);
                    if (pair != null && key4 != null) {
                        return new float[]{((Float) pair.first).floatValue(), ((Float) pair.second).floatValue()};
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_EXPOSUREMODE /* 536870944 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_MODE);
                    Integer num4 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                    if (num3 != null && num4 != null) {
                        if (!num3.equals(0) && num4.intValue() != 3) {
                            if (num3.equals(1)) {
                                return Integer.valueOf(cameraCacheInfo.isAutoExposing ? AR_CAMERA_EXPOSUREMODE_AUTO : AR_CAMERA_EXPOSUREMODE_CONTINUOUSAUTO);
                            }
                            SystemTools.setSystemErrorCode(6);
                            return null;
                        }
                        return Integer.valueOf(AR_CAMERA_EXPOSUREMODE_LOCKED);
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_ISO /* 536870976 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key5 = CaptureResult.SENSOR_SENSITIVITY;
                    Integer num5 = (Integer) captureResult.get(key5);
                    if (num5 != null && key5 != null) {
                        return Float.valueOf(num5.floatValue());
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_ISORANGE /* 536871040 */:
                    CameraCharacteristics.Key key6 = CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE;
                    Range range = (Range) cameraCharacteristics.get(key6);
                    if (range != null && key6 != null) {
                        return new float[]{((Integer) range.getLower()).floatValue(), ((Integer) range.getUpper()).floatValue()};
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_EXPOSURETIME /* 536871168 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key7 = CaptureResult.SENSOR_EXPOSURE_TIME;
                    Long l = (Long) captureResult.get(key7);
                    if (l != null && key7 != null) {
                        return Float.valueOf((float) (l.doubleValue() / 1.0E9d));
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_EXPOSURETIMERANGE /* 536871424 */:
                    CameraCharacteristics.Key key8 = CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE;
                    Range range2 = (Range) cameraCharacteristics.get(key8);
                    if (range2 != null && key8 != null) {
                        return new float[]{(float) (((Long) range2.getLower()).doubleValue() / 1.0E9d), (float) (((Long) range2.getUpper()).doubleValue() / 1.0E9d)};
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUE /* 536871936 */:
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key9 = CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION;
                    Integer num6 = (Integer) captureResult.get(key9);
                    CameraCharacteristics cameraCharacteristics2 = cameraCacheInfo.characteristics;
                    CameraCharacteristics.Key key10 = CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP;
                    Rational rational = (Rational) cameraCharacteristics2.get(key10);
                    if (num6 != null && key9 != null && rational != null && key10 != null) {
                        return Float.valueOf(rational.floatValue() * num6.intValue());
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE /* 536872960 */:
                    CameraCharacteristics.Key key11 = CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE;
                    Range range3 = (Range) cameraCharacteristics.get(key11);
                    CameraCharacteristics cameraCharacteristics3 = cameraCacheInfo.characteristics;
                    CameraCharacteristics.Key key12 = CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP;
                    Rational rational2 = (Rational) cameraCharacteristics3.get(key12);
                    if (range3 != null && key11 != null && rational2 != null && key12 != null) {
                        return new float[]{rational2.floatValue() * ((Integer) range3.getLower()).intValue(), rational2.floatValue() * ((Integer) range3.getUpper()).intValue()};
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
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key13 = CaptureResult.LENS_FOCAL_LENGTH;
                    Float f2 = (Float) captureResult.get(key13);
                    if (f2 != null && key13 != null) {
                        return f2;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                case AR_CAMERA_PARAMTYPE_ZOOMRANGE /* 536936448 */:
                    SystemTools.setSystemErrorCode(6);
                    break;
                case AR_CAMERA_PARAMTYPE_BRIGHTNESSVALUE /* 537001984 */:
                    break;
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
                    if (captureResult == null) {
                        SystemTools.setSystemErrorCode(6);
                        return null;
                    }
                    CaptureResult.Key key14 = CaptureResult.CONTROL_VIDEO_STABILIZATION_MODE;
                    Integer num7 = (Integer) captureResult.get(key14);
                    if (num7 != null && key14 != null) {
                        if (num7.equals(1)) {
                            return Boolean.TRUE;
                        }
                        z = true;
                    }
                    CaptureResult.Key key15 = CaptureResult.LENS_OPTICAL_STABILIZATION_MODE;
                    Integer num8 = (Integer) captureResult.get(key15);
                    if (num8 == null || key15 == null) {
                        z2 = z;
                    } else if (num8.equals(1)) {
                        return Boolean.TRUE;
                    }
                    if (z2) {
                        return Boolean.FALSE;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return null;
                default:
                    return null;
            }
            SystemTools.setSystemErrorCode(6);
            return null;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return null;
        }
    }

    public boolean init() {
        this.mCameraCacheInfos = new Vector<>();
        this.mCameraCacheInfosInProgress = new Vector<>();
        this.mCameraCacheInfoIndexCache = new HashMap<>();
        return true;
    }

    public boolean isExposureRegionSupported(int i) {
        return checkIntegerCharacteristic(i, CameraCharacteristics.CONTROL_MAX_REGIONS_AE, 1);
    }

    public boolean isFocusRegionSupported(int i) {
        return checkIntegerCharacteristic(i, CameraCharacteristics.CONTROL_MAX_REGIONS_AF, 1);
    }

    public int open(long j, int i, int i2, int i3, String str, int[] iArr, int[] iArr2) {
        if (!checkPermission()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        if (!checkCameraManager()) {
            SystemTools.setSystemErrorCode(6);
            return -1;
        }
        int cameraDeviceIndex = getCameraDeviceIndex(i, i2, i3);
        if (cameraDeviceIndex < 0) {
            return -1;
        }
        int size = this.mCameraCacheInfos.size();
        boolean z = false;
        CameraCacheInfo cameraCacheInfo = null;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            }
            cameraCacheInfo = this.mCameraCacheInfos.get(i4);
            if (cameraCacheInfo.deviceID == cameraDeviceIndex) {
                break;
            }
            i4++;
        }
        if (i4 < 0) {
            try {
                cameraCacheInfo = new CameraCacheInfo();
                cameraCacheInfo.deviceID = cameraDeviceIndex;
                cameraCacheInfo.deviceHandle = j;
                String str2 = this.mCameraManager.getCameraIdList()[cameraCacheInfo.deviceID];
                cameraCacheInfo.deviceIDString = str2;
                CameraCharacteristics cameraCharacteristics = this.mCameraManager.getCameraCharacteristics(str2);
                cameraCacheInfo.characteristics = cameraCharacteristics;
                cameraCacheInfo.device = null;
                cameraCacheInfo.session = null;
                cameraCacheInfo.builder = null;
                cameraCacheInfo.surfaces = null;
                cameraCacheInfo.reader = null;
                cameraCacheInfo.images = null;
                cameraCacheInfo.imageSemaphore = null;
                cameraCacheInfo.overrideWidth = 0;
                cameraCacheInfo.bufferWidth = 0;
                cameraCacheInfo.overrideHeight = 0;
                cameraCacheInfo.bufferHeight = 0;
                cameraCacheInfo.bufferFormatPL = AR_CAMERA_IMAGE_FORMAT_UNKNOWN;
                cameraCacheInfo.overrideFormatPL = AR_CAMERA_IMAGE_FORMAT_UNKNOWN;
                cameraCacheInfo.overrideFormatAndroid = 0;
                cameraCacheInfo.caps = null;
                cameraCacheInfo.status = AR_CAMERA_STATUS_UNINITIALIZED;
                cameraCacheInfo.isAutoFocusing = false;
                cameraCacheInfo.isPendingAutoFocusCompletion = false;
                cameraCacheInfo.isAutoExposing = false;
                cameraCacheInfo.isPendingAutoExposureCompletion = false;
                cameraCacheInfo.requestFormatPL = AR_CAMERA_IMAGE_FORMAT_NV21;
                cameraCacheInfo.requestFormatAndroid = 35;
                Size[] outputSizes = ((StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(cameraCacheInfo.requestFormatAndroid);
                cameraCacheInfo.requestWidth = (outputSizes == null || outputSizes.length <= 0) ? 0 : outputSizes[0].getWidth();
                cameraCacheInfo.requestHeight = (outputSizes == null || outputSizes.length <= 0) ? 0 : outputSizes[0].getHeight();
            } catch (CameraAccessException unused) {
                SystemTools.setSystemErrorCode(6);
                return -1;
            } catch (IllegalArgumentException unused2) {
                SystemTools.setSystemErrorCode(6);
                return -1;
            }
        }
        HandlerThread handlerThread = new HandlerThread(cameraCacheInfo.deviceIDString + "_camera_thread");
        cameraCacheInfo.thread = handlerThread;
        handlerThread.start();
        cameraCacheInfo.handler = new Handler(cameraCacheInfo.thread.getLooper());
        int i5 = 10;
        boolean z2 = false;
        while (true) {
            try {
                this.mOpenCloseSemaphore.acquire();
                this.mCameraCacheInfosInProgress.add(cameraCacheInfo);
                this.mCameraManager.openCamera(cameraCacheInfo.deviceIDString, new CameraDevice.StateCallback() { // from class: com.vuforia.ar.pl.Camera2_Preview.1
                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onDisconnected(CameraDevice cameraDevice) {
                        cameraDevice.close();
                        Camera2_Preview.this.mOpenCloseSemaphore.release();
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onError(CameraDevice cameraDevice, int i6) {
                        cameraDevice.close();
                        Camera2_Preview.this.mOpenCloseSemaphore.release();
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onOpened(CameraDevice cameraDevice) {
                        CameraCacheInfo cameraCacheInfo2;
                        try {
                            try {
                                cameraCacheInfo2 = null;
                                for (CameraCacheInfo cameraCacheInfo3 : Camera2_Preview.this.mCameraCacheInfosInProgress) {
                                    try {
                                        if (cameraCacheInfo3.deviceIDString.equals(cameraDevice.getId())) {
                                            try {
                                                cameraCacheInfo3.device = cameraDevice;
                                                cameraCacheInfo3.builder = cameraDevice.createCaptureRequest(1);
                                                cameraCacheInfo2 = cameraCacheInfo3;
                                            } catch (CameraAccessException unused3) {
                                                cameraCacheInfo2 = cameraCacheInfo3;
                                                cameraCacheInfo2.builder = null;
                                                cameraCacheInfo2.device = null;
                                                Camera2_Preview.this.mOpenCloseSemaphore.release();
                                                return;
                                            } catch (IllegalArgumentException unused4) {
                                                cameraCacheInfo2 = cameraCacheInfo3;
                                                cameraCacheInfo2.builder = null;
                                                cameraCacheInfo2.device = null;
                                                Camera2_Preview.this.mOpenCloseSemaphore.release();
                                                return;
                                            } catch (IllegalStateException unused5) {
                                                cameraCacheInfo2 = cameraCacheInfo3;
                                                cameraCacheInfo2.builder = null;
                                                cameraCacheInfo2.device = null;
                                                Camera2_Preview.this.mOpenCloseSemaphore.release();
                                                return;
                                            }
                                        }
                                    } catch (CameraAccessException unused6) {
                                    } catch (IllegalArgumentException unused7) {
                                    } catch (IllegalStateException unused8) {
                                    }
                                }
                                Camera2_Preview.this.mOpenCloseSemaphore.release();
                            } catch (Throwable th) {
                                Camera2_Preview.this.mOpenCloseSemaphore.release();
                                throw th;
                            }
                        } catch (CameraAccessException unused9) {
                            cameraCacheInfo2 = null;
                        } catch (IllegalArgumentException unused10) {
                            cameraCacheInfo2 = null;
                        } catch (IllegalStateException unused11) {
                            cameraCacheInfo2 = null;
                        }
                    }
                }, cameraCacheInfo.handler);
                this.mOpenCloseSemaphore.acquire();
                this.mCameraCacheInfosInProgress.remove(cameraCacheInfo);
                this.mOpenCloseSemaphore.release();
                z2 = (cameraCacheInfo.device == null || cameraCacheInfo.builder == null) ? false : true;
            } catch (Exception unused3) {
            }
            if (!z2 && i5 > 0) {
                try {
                    synchronized (this) {
                        try {
                            wait(250L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Exception unused4) {
                }
            }
            if (z2) {
                break;
            }
            int i6 = i5 - 1;
            if (i5 <= 0) {
                break;
            }
            i5 = i6;
        }
        if (cameraCacheInfo.device == null || cameraCacheInfo.builder == null) {
            SystemTools.setSystemErrorCode(6);
            cleanupHandlerThread(cameraCacheInfo);
            return -1;
        }
        boolean z3 = (iArr != null && iArr.length > 0) || (iArr2 != null && iArr2.length > 0);
        if (str != null && str.length() > 0) {
            z = true;
        }
        if (z3 || z) {
            if (z3) {
                if (iArr != null && iArr.length != 5) {
                    SystemTools.setSystemErrorCode(2);
                    cleanupHandlerThread(cameraCacheInfo);
                    return -1;
                }
                if (!setCameraCaptureParams(cameraCacheInfo, iArr, iArr2)) {
                    SystemTools.setSystemErrorCode(6);
                    cleanupHandlerThread(cameraCacheInfo);
                    return -1;
                }
            }
            if (z && !setCustomCameraParams(cameraCacheInfo, str)) {
                SystemTools.setSystemErrorCode(2);
                cleanupHandlerThread(cameraCacheInfo);
                return -1;
            }
        }
        cameraCacheInfo.status = AR_CAMERA_STATUS_OPENED;
        if (i4 >= 0) {
            return i4;
        }
        this.mCameraCacheInfos.add(cameraCacheInfo);
        return this.mCameraCacheInfos.size() - 1;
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
        if (setCameraCaptureParams(cameraCacheInfo, iArr, iArr2)) {
            return true;
        }
        SystemTools.setSystemErrorCode(6);
        return false;
    }

    public boolean setExposureRegion(int i, float f, float f2, float f3) {
        if (isExposureRegionSupported(i)) {
            return setRegion(i, CaptureRequest.CONTROL_AE_REGIONS, f, f2, f3);
        }
        SystemTools.setSystemErrorCode(6);
        return false;
    }

    public boolean setFocusRegion(int i, float f, float f2, float f3) {
        if (isFocusRegionSupported(i)) {
            return setRegion(i, CaptureRequest.CONTROL_AF_REGIONS, f, f2, f3);
        }
        SystemTools.setSystemErrorCode(6);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:227:0x035c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0361  */
    /* JADX WARN: Code duplicated, block: B:232:0x0367 A[Catch: Exception -> 0x037f, TRY_ENTER, TryCatch #1 {Exception -> 0x037f, blocks: (B:232:0x0367, B:233:0x0370, B:235:0x037b), top: B:251:0x035f }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0370 A[Catch: Exception -> 0x037f, TryCatch #1 {Exception -> 0x037f, blocks: (B:232:0x0367, B:233:0x0370, B:235:0x037b), top: B:251:0x035f }] */
    /* JADX WARN: Code duplicated, block: B:235:0x037b A[Catch: Exception -> 0x037f, TRY_LEAVE, TryCatch #1 {Exception -> 0x037f, blocks: (B:232:0x0367, B:233:0x0370, B:235:0x037b), top: B:251:0x035f }] */
    /* JADX WARN: Code duplicated, block: B:252:0x034a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    boolean setTypedCameraParameter(int i, int i2, Object obj) {
        CameraCharacteristics cameraCharacteristics;
        boolean z;
        CaptureRequest.Key key;
        CaptureRequest.Key key2;
        CaptureRequest.Key key3;
        CameraCaptureSession cameraCaptureSession;
        CameraCacheInfo cameraCacheInfo = getCameraCacheInfo(i);
        if (cameraCacheInfo == null || cameraCacheInfo.builder == null || (cameraCharacteristics = cameraCacheInfo.characteristics) == null) {
            SystemTools.setSystemErrorCode(4);
            return false;
        }
        int i3 = 3;
        try {
            switch (i2) {
                case AR_CAMERA_PARAMTYPE_TORCHMODE /* 536870913 */:
                    CaptureRequest.Key key4 = CaptureRequest.FLASH_MODE;
                    if (key4 == null) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    switch (((Number) obj).intValue()) {
                        case AR_CAMERA_TORCHMODE_OFF /* 805306369 */:
                            cameraCacheInfo.builder.set(key4, 0);
                            break;
                        case AR_CAMERA_TORCHMODE_ON /* 805306370 */:
                            cameraCacheInfo.builder.set(key4, 2);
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
                    cameraCaptureSession = cameraCacheInfo.session;
                    if (cameraCaptureSession != null) {
                        try {
                            cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                            if (z) {
                                try {
                                    if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                        if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                            new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                        }
                                    } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                        SystemTools.setSystemErrorCode(6);
                                        return false;
                                    }
                                } catch (Exception unused) {
                                    SystemTools.setSystemErrorCode(6);
                                    return false;
                                }
                            }
                        } catch (CameraAccessException unused2) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        } catch (IllegalArgumentException unused3) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        } catch (IllegalStateException unused4) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        }
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_FOCUSMODE /* 536870914 */:
                    CaptureRequest.Key key5 = CaptureRequest.CONTROL_AF_MODE;
                    if (key5 == null) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
                    Arrays.sort(iArr);
                    switch (((Number) obj).intValue()) {
                        case AR_CAMERA_FOCUSMODE_AUTO /* 805306400 */:
                            if (Arrays.binarySearch(iArr, 1) == -1) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            cameraCacheInfo.builder.set(key5, 1);
                            z = true;
                            cameraCaptureSession = cameraCacheInfo.session;
                            if (cameraCaptureSession != null) {
                                cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                                if (z) {
                                    if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                        if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                            new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                        }
                                    } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                        SystemTools.setSystemErrorCode(6);
                                        return false;
                                    }
                                }
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_CONTINUOUSAUTO /* 805306432 */:
                            if (Arrays.binarySearch(iArr, 3) == -1) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            cameraCacheInfo.builder.set(key5, 3);
                            z = false;
                            cameraCaptureSession = cameraCacheInfo.session;
                            if (cameraCaptureSession != null) {
                                cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                                if (z) {
                                    if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                        if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                            new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                        }
                                    } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                        SystemTools.setSystemErrorCode(6);
                                        return false;
                                    }
                                }
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_MACRO /* 805306496 */:
                            if (Arrays.binarySearch(iArr, 2) == -1) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            cameraCacheInfo.builder.set(key5, 2);
                            z = true;
                            cameraCaptureSession = cameraCacheInfo.session;
                            if (cameraCaptureSession != null) {
                                cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                                if (z) {
                                    if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                        if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                            new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                        }
                                    } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                        SystemTools.setSystemErrorCode(6);
                                        return false;
                                    }
                                }
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_INFINITY /* 805306624 */:
                            CaptureRequest.Key key6 = CaptureRequest.LENS_FOCUS_DISTANCE;
                            if (key6 == null) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            if (Arrays.binarySearch(iArr, 0) == -1) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            cameraCacheInfo.builder.set(key5, 0);
                            cameraCacheInfo.builder.set(key6, Float.valueOf(0.0f));
                            cameraCacheInfo.builder.setTag(FOCUS_MODE_INFINITY_TAG);
                            z = false;
                            cameraCaptureSession = cameraCacheInfo.session;
                            if (cameraCaptureSession != null) {
                                cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                                if (z) {
                                    if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                        if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                            new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                        }
                                    } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                        SystemTools.setSystemErrorCode(6);
                                        return false;
                                    }
                                }
                            }
                            return true;
                        case AR_CAMERA_FOCUSMODE_FIXED /* 805306880 */:
                            if (Arrays.binarySearch(iArr, 0) == -1) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                            cameraCacheInfo.builder.set(key5, 0);
                            cameraCacheInfo.builder.setTag(null);
                            z = false;
                            cameraCaptureSession = cameraCacheInfo.session;
                            if (cameraCaptureSession != null) {
                                cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                                if (z) {
                                    if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                        if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                            new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                        }
                                    } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                        SystemTools.setSystemErrorCode(6);
                                        return false;
                                    }
                                }
                            }
                            return true;
                        default:
                            SystemTools.setSystemErrorCode(3);
                            return false;
                    }
                case AR_CAMERA_PARAMTYPE_FOCUSVALUE /* 536870916 */:
                    CaptureRequest.Key key7 = CaptureRequest.LENS_FOCUS_DISTANCE;
                    if (key7 == null) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    cameraCacheInfo.builder.set(key7, Float.valueOf(((Number) obj).floatValue()));
                    z = false;
                    cameraCaptureSession = cameraCacheInfo.session;
                    if (cameraCaptureSession != null) {
                        cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                        if (z) {
                            if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                    new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                }
                            } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                        }
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_FOCUSRANGE /* 536870920 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_EXPOSUREMODE /* 536870944 */:
                    int iIntValue = ((Number) obj).intValue();
                    int[] iArr2 = (int[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
                    Arrays.sort(iArr2);
                    if (iIntValue != AR_CAMERA_EXPOSUREMODE_LOCKED) {
                        if (iIntValue == AR_CAMERA_EXPOSUREMODE_AUTO) {
                            z = true;
                        } else {
                            if (iIntValue != AR_CAMERA_EXPOSUREMODE_CONTINUOUSAUTO) {
                                SystemTools.setSystemErrorCode(3);
                                return false;
                            }
                            z = false;
                        }
                        if (Arrays.binarySearch(iArr2, 1) == -1) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        }
                        cameraCacheInfo.builder.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
                        cameraCacheInfo.builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    } else {
                        if (Arrays.binarySearch(iArr2, 0) == -1) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        }
                        cameraCacheInfo.builder.set(CaptureRequest.CONTROL_AE_MODE, 0);
                        z = false;
                    }
                    cameraCaptureSession = cameraCacheInfo.session;
                    if (cameraCaptureSession != null) {
                        cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                        if (z) {
                            if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                    new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                }
                            } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                        }
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_ISO /* 536870976 */:
                    Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
                    if (range != null && (key = CaptureRequest.SENSOR_SENSITIVITY) != null) {
                        int iIntValue2 = ((Number) obj).intValue();
                        if (!range.contains(Integer.valueOf(iIntValue2))) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        }
                        cameraCacheInfo.builder.set(key, Integer.valueOf(iIntValue2));
                        z = false;
                        cameraCaptureSession = cameraCacheInfo.session;
                        if (cameraCaptureSession != null) {
                            cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                            if (z) {
                                if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                    if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                        new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                    }
                                } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                    SystemTools.setSystemErrorCode(6);
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_ISORANGE /* 536871040 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_EXPOSURETIME /* 536871168 */:
                    Range range2 = (Range) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE);
                    if (range2 != null && (key2 = CaptureRequest.SENSOR_EXPOSURE_TIME) != null) {
                        Long lValueOf = Long.valueOf(Math.round(((double) ((Number) obj).floatValue()) * 1.0E9d));
                        if (!range2.contains(lValueOf)) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        }
                        cameraCacheInfo.builder.set(key2, lValueOf);
                        z = false;
                        cameraCaptureSession = cameraCacheInfo.session;
                        if (cameraCaptureSession != null) {
                            cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                            if (z) {
                                if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                    if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                        new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                    }
                                } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                    SystemTools.setSystemErrorCode(6);
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_EXPOSURETIMERANGE /* 536871424 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUE /* 536871936 */:
                    float fFloatValue = ((Number) obj).floatValue();
                    Range range3 = (Range) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                    CameraCharacteristics cameraCharacteristics2 = cameraCacheInfo.characteristics;
                    CameraCharacteristics.Key key8 = CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP;
                    Rational rational = (Rational) cameraCharacteristics2.get(key8);
                    if (!EMPTY_RANGE.equals(range3) && (key3 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION) != null && rational != null && key8 != null) {
                        int iRound = Math.round(fFloatValue / rational.floatValue());
                        if (!range3.contains(Integer.valueOf(iRound))) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        }
                        cameraCacheInfo.builder.set(key3, Integer.valueOf(iRound));
                        z = false;
                        cameraCaptureSession = cameraCacheInfo.session;
                        if (cameraCaptureSession != null) {
                            cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                            if (z) {
                                if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                    if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                        new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                    }
                                } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                    SystemTools.setSystemErrorCode(6);
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_EXPOSUREVALUERANGE /* 536872960 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCEMODE /* 536875008 */:
                    int iIntValue3 = ((Number) obj).intValue();
                    if (iIntValue3 == AR_CAMERA_WHITEBALANCEMODE_LOCKED) {
                        CaptureRequest.Key key9 = CaptureRequest.CONTROL_AWB_LOCK;
                        if (key9 == null) {
                            SystemTools.setSystemErrorCode(6);
                            return false;
                        }
                        cameraCacheInfo.builder.set(key9, Boolean.TRUE);
                    } else {
                        if (iIntValue3 != AR_CAMERA_WHITEBALANCEMODE_CONTINUOUSAUTO) {
                            SystemTools.setSystemErrorCode(3);
                            return false;
                        }
                        CaptureRequest.Key key10 = CaptureRequest.CONTROL_AWB_LOCK;
                        if (key10 != null && ((Boolean) cameraCacheInfo.builder.get(key10)).booleanValue()) {
                            cameraCacheInfo.builder.set(key10, Boolean.FALSE);
                        }
                        CaptureRequest.Key key11 = CaptureRequest.CONTROL_AWB_MODE;
                        if (key11 != null) {
                            cameraCacheInfo.builder.set(key11, 1);
                        }
                    }
                    z = false;
                    cameraCaptureSession = cameraCacheInfo.session;
                    if (cameraCaptureSession != null) {
                        cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                        if (z) {
                            if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                    new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                }
                            } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                        }
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCEVALUE /* 536879104 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_WHITEBALANCERANGE /* 536887296 */:
                    SystemTools.setSystemErrorCode(6);
                    return false;
                case AR_CAMERA_PARAMTYPE_ZOOMVALUE /* 536903680 */:
                    int iIntValue4 = ((Number) obj).intValue();
                    float[] fArr = (float[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
                    if (fArr != null && CaptureRequest.LENS_FOCAL_LENGTH != null) {
                        int length = fArr.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                SystemTools.setSystemErrorCode(2);
                                return false;
                            }
                            float f = fArr[i4];
                            if (Math.abs(f - iIntValue4) < 0.01f) {
                                cameraCacheInfo.builder.set(CaptureRequest.LENS_FOCAL_LENGTH, Float.valueOf(f));
                            } else {
                                i4++;
                            }
                        }
                        z = false;
                        cameraCaptureSession = cameraCacheInfo.session;
                        if (cameraCaptureSession != null) {
                            cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                            if (z) {
                                if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                    if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                        new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                    }
                                } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                    SystemTools.setSystemErrorCode(6);
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                    SystemTools.setSystemErrorCode(6);
                    return false;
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
                    CaptureRequest.Key key12 = CaptureRequest.CONTROL_CAPTURE_INTENT;
                    if (key12 == null) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    int iIntValue5 = ((Number) obj).intValue();
                    CaptureRequest.Builder builder = cameraCacheInfo.builder;
                    if (iIntValue5 == 0) {
                        i3 = 1;
                    }
                    builder.set(key12, Integer.valueOf(i3));
                    z = false;
                    cameraCaptureSession = cameraCacheInfo.session;
                    if (cameraCaptureSession != null) {
                        cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                        if (z) {
                            if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                    new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                }
                            } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                        }
                    }
                    return true;
                case AR_CAMERA_PARAMTYPE_VIDEO_STABILIZATION /* 553648128 */:
                    int[] iArr3 = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
                    boolean z2 = (iArr3 == null || iArr3.length <= 1 || CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE == null) ? false : true;
                    int[] iArr4 = (int[]) cameraCacheInfo.characteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                    boolean z3 = (iArr4 == null || iArr4.length <= 1 || CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE == null) ? false : true;
                    if (!z2 && !z3) {
                        SystemTools.setSystemErrorCode(6);
                        return false;
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    if (z2) {
                        cameraCacheInfo.builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                    }
                    if (z3) {
                        cameraCacheInfo.builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                    }
                    if (zBooleanValue) {
                        if (z2) {
                            cameraCacheInfo.builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                        } else if (z3) {
                            cameraCacheInfo.builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                        }
                    }
                    z = false;
                    cameraCaptureSession = cameraCacheInfo.session;
                    if (cameraCaptureSession != null) {
                        cameraCaptureSession.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
                        if (z) {
                            if (i2 != AR_CAMERA_PARAMTYPE_FOCUSMODE) {
                                if (i2 == AR_CAMERA_PARAMTYPE_EXPOSUREMODE) {
                                    new ExposureRunner(cameraCacheInfo).triggerAutoExposure();
                                }
                            } else if (!new AutofocusRunner(cameraCacheInfo).triggerAutofocus()) {
                                SystemTools.setSystemErrorCode(6);
                                return false;
                            }
                        }
                    }
                    return true;
                default:
                    return false;
            }
        } catch (Exception unused5) {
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
            if (cameraCacheInfo.session == null) {
                this.mOpenCloseSemaphore.acquire();
                cameraCacheInfo.device.createCaptureSession(cameraCacheInfo.surfaces, new CameraCaptureSession.StateCallback() { // from class: com.vuforia.ar.pl.Camera2_Preview.2
                    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                    public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                        cameraCaptureSession.close();
                        Camera2_Preview.this.mOpenCloseSemaphore.release();
                    }

                    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                        CameraCacheInfo cameraCacheInfo2;
                        Iterator it = Camera2_Preview.this.mCameraCacheInfos.iterator();
                        do {
                            if (!it.hasNext()) {
                                cameraCacheInfo2 = null;
                                break;
                            }
                            cameraCacheInfo2 = (CameraCacheInfo) it.next();
                        } while (!cameraCacheInfo2.deviceIDString.equals(cameraCaptureSession.getDevice().getId()));
                        cameraCacheInfo2.session = cameraCaptureSession;
                        Iterator<Surface> it2 = cameraCacheInfo2.surfaces.iterator();
                        while (it2.hasNext()) {
                            cameraCacheInfo2.builder.addTarget(it2.next());
                        }
                        Camera2_Preview.this.mOpenCloseSemaphore.release();
                    }
                }, cameraCacheInfo.handler);
                this.mOpenCloseSemaphore.acquire();
                this.mOpenCloseSemaphore.release();
                if (cameraCacheInfo.session == null) {
                    SystemTools.setSystemErrorCode(6);
                    return false;
                }
            }
            cameraCacheInfo.session.setRepeatingRequest(cameraCacheInfo.builder.build(), new OnFrameCapturedCallback(cameraCacheInfo), cameraCacheInfo.handler);
            cameraCacheInfo.status = AR_CAMERA_STATUS_CAPTURE_RUNNING;
            this.mCameraCacheInfoIndexCache.put(cameraCacheInfo.reader, Integer.valueOf(i));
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
            cameraCacheInfo.session.abortCaptures();
            cameraCacheInfo.status = AR_CAMERA_STATUS_OPENED;
            return true;
        } catch (Exception unused) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
    }
}
