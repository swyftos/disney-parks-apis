package com.disney.wdpro.facialpass.camera;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.ImageFormat;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.CameraSizePair;
import com.disney.wdpro.facialpass.service.models.Size;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SmartCamera {
    private static final float PREVIEW_FPS_SCALE = 1000.0f;
    private Camera camera;
    private Context context;
    private Size pictureSize;
    private Camera.PreviewCallback previewCallback;
    private int previewRotationAngle;
    private int rotation;
    private final Object cameraLock = new Object();
    private int facing = 0;
    private float requestedFps = 120.0f;
    private Size previewSize = new Size(FacialPassConstants.PREVIEW_WIDTH, FacialPassConstants.PREVIEW_HEIGHT);
    private int previewWidth = FacialPassConstants.PREVIEW_WIDTH;
    private int previewHeight = FacialPassConstants.PREVIEW_HEIGHT;
    private Map<byte[], ByteBuffer> byteBufferHashMap = new HashMap();

    private Camera createCamera() throws RuntimeException {
        int idForRequestedCamera = getIdForRequestedCamera(this.facing);
        if (idForRequestedCamera == -1) {
            throw new IllegalStateException("Could not find requested camera.");
        }
        Camera cameraOpen = Camera.open(idForRequestedCamera);
        if (cameraOpen == null) {
            throw new IllegalStateException("Unknown camera error.");
        }
        CameraSizePair cameraSizePairSelectSizePair = CameraSizePair.selectSizePair(cameraOpen, this.previewWidth, this.previewHeight);
        if (cameraSizePairSelectSizePair == null) {
            throw new IllegalStateException("Could not find suitable preview size.");
        }
        Size sizePictureSize = cameraSizePairSelectSizePair.pictureSize();
        this.previewSize = cameraSizePairSelectSizePair.previewSize();
        int[] iArrSelectPreviewFpsRange = selectPreviewFpsRange(cameraOpen, this.requestedFps);
        if (iArrSelectPreviewFpsRange == null) {
            throw new IllegalStateException("Could not find suitable preview frames per second range.");
        }
        Camera.Parameters parameters = cameraOpen.getParameters();
        if (sizePictureSize != null) {
            parameters.setPictureSize(sizePictureSize.getWidth(), sizePictureSize.getHeight());
        }
        parameters.setPreviewSize(this.previewSize.getWidth(), this.previewSize.getHeight());
        parameters.setPreviewFpsRange(iArrSelectPreviewFpsRange[0], iArrSelectPreviewFpsRange[1]);
        parameters.setPreviewFormat(17);
        setRotation(cameraOpen, parameters, idForRequestedCamera);
        if (parameters.getSupportedFocusModes().contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
        }
        cameraOpen.setParameters(parameters);
        cameraOpen.setPreviewCallbackWithBuffer(new Camera.PreviewCallback() { // from class: com.disney.wdpro.facialpass.camera.SmartCamera.1
            @Override // android.hardware.Camera.PreviewCallback
            public void onPreviewFrame(byte[] bArr, Camera camera) {
                camera.addCallbackBuffer(((ByteBuffer) SmartCamera.this.byteBufferHashMap.get(bArr)).array());
                if (SmartCamera.this.previewCallback != null) {
                    SmartCamera.this.previewCallback.onPreviewFrame(((ByteBuffer) SmartCamera.this.byteBufferHashMap.get(bArr)).array(), camera);
                }
            }
        });
        cameraOpen.addCallbackBuffer(createPreviewBuffer(this.previewSize));
        return cameraOpen;
    }

    private byte[] createPreviewBuffer(Size size) {
        byte[] bArr = new byte[((int) Math.ceil(((double) ((size.getHeight() * size.getWidth()) * ImageFormat.getBitsPerPixel(17))) / 8.0d)) + 1];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (!byteBufferWrap.hasArray() || byteBufferWrap.array() != bArr) {
            throw new IllegalStateException("Failed to create valid buffer for camera.");
        }
        this.byteBufferHashMap.put(bArr, byteBufferWrap);
        return bArr;
    }

    private int getDegrees(WindowManager windowManager) {
        int rotation = windowManager != null ? windowManager.getDefaultDisplay().getRotation() : 0;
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

    private static int getIdForRequestedCamera(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == i) {
                return i2;
            }
        }
        return -1;
    }

    private int[] selectPreviewFpsRange(Camera camera, float f) {
        int i = (int) (f * PREVIEW_FPS_SCALE);
        int[] iArr = null;
        int i2 = Integer.MAX_VALUE;
        for (int[] iArr2 : camera.getParameters().getSupportedPreviewFpsRange()) {
            int iAbs = Math.abs(i - iArr2[0]) + Math.abs(i - iArr2[1]);
            if (iAbs < i2) {
                iArr = iArr2;
                i2 = iAbs;
            }
        }
        return iArr;
    }

    private void setRotation(Camera camera, Camera.Parameters parameters, int i) {
        int i2;
        int i3;
        int degrees = getDegrees((WindowManager) this.context.getSystemService("window"));
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        if (cameraInfo.facing == 1) {
            i2 = (cameraInfo.orientation + degrees) % FacialPassConstants.AngleDegree.DEGREE_360;
            i3 = (360 - i2) % FacialPassConstants.AngleDegree.DEGREE_360;
        } else {
            i2 = ((cameraInfo.orientation - degrees) + FacialPassConstants.AngleDegree.DEGREE_360) % FacialPassConstants.AngleDegree.DEGREE_360;
            i3 = i2;
        }
        this.rotation = i2 / 90;
        camera.setDisplayOrientation(i3);
        this.previewRotationAngle = i2;
    }

    public Camera getCamera() {
        return this.camera;
    }

    public int getCameraFacing() {
        return this.facing;
    }

    public int getPreviewRotationAngle() {
        return this.previewRotationAngle;
    }

    public Size getPreviewSize() {
        return this.previewSize;
    }

    public int getRotationDegrees() {
        return this.rotation * 90;
    }

    public int getSwitchedCameraFacing() {
        return this.facing == 0 ? 1 : 0;
    }

    public void release() {
        synchronized (this.cameraLock) {
            stop();
        }
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setFacing(int i) {
        this.facing = i;
    }

    public void setOnPreviewFrameCallback(Camera.PreviewCallback previewCallback) {
        this.previewCallback = previewCallback;
    }

    public void setPreviewHeight(int i) {
        this.previewHeight = i;
    }

    public void setPreviewWidth(int i) {
        this.previewWidth = i;
    }

    public void setRequestedFps(float f) {
        this.requestedFps = f;
    }

    @SuppressLint({"MissingPermission"})
    public SmartCamera start(SurfaceHolder surfaceHolder) throws IOException, RuntimeException {
        synchronized (this.cameraLock) {
            try {
                if (this.camera != null) {
                    return this;
                }
                Camera cameraCreateCamera = createCamera();
                this.camera = cameraCreateCamera;
                cameraCreateCamera.setPreviewDisplay(surfaceHolder);
                this.camera.startPreview();
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stop() {
        synchronized (this.cameraLock) {
            this.byteBufferHashMap.clear();
            Camera camera = this.camera;
            if (camera != null) {
                camera.stopPreview();
                this.camera.setPreviewCallbackWithBuffer(null);
                try {
                    this.camera.setPreviewDisplay(null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.camera.release();
                this.camera = null;
            }
        }
    }

    public void takePicture(Camera.ShutterCallback shutterCallback, Camera.PictureCallback pictureCallback, Camera.PictureCallback pictureCallback2, Camera.PictureCallback pictureCallback3) {
        Camera camera = this.camera;
        if (camera != null) {
            try {
                camera.takePicture(shutterCallback, pictureCallback, pictureCallback2, pictureCallback3);
            } catch (Exception e) {
                ExceptionHandler.normal(e);
            }
        }
    }
}
