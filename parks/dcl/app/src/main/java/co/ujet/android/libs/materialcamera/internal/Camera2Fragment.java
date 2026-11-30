package co.ujet.android.libs.materialcamera.internal;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.libs.materialcamera.util.CameraUtil;
import co.ujet.android.libs.materialcamera.util.Degrees;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(21)
@Instrumented
public class Camera2Fragment extends BaseCameraFragment implements View.OnClickListener {
    public static final SparseIntArray I;
    public static final /* synthetic */ boolean J = true;
    public HandlerThread A;
    public Handler B;
    public final Semaphore C = new Semaphore(1);
    public final AtomicBoolean D = new AtomicBoolean();
    public final TextureView.SurfaceTextureListener E = new TextureView.SurfaceTextureListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.1
        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            Camera2Fragment.this.h();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            Camera2Fragment.this.a(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    };
    public final CameraDevice.StateCallback F = new CameraDevice.StateCallback() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.2
        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            if (Camera2Fragment.this.D.get()) {
                return;
            }
            Camera2Fragment.this.C.release();
            cameraDevice.close();
            Camera2Fragment.this.q = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            String str;
            if (Camera2Fragment.this.D.get()) {
                return;
            }
            Camera2Fragment.this.C.release();
            cameraDevice.close();
            Camera2Fragment camera2Fragment = Camera2Fragment.this;
            camera2Fragment.q = null;
            if (i == 1) {
                str = "Camera is already in use.";
            } else if (i == 2) {
                str = "Max number of cameras are open, close previous cameras first.";
            } else if (i == 3) {
                str = "Camera is disabled, e.g. due to device policies.";
            } else if (i != 4) {
                str = i != 5 ? "Unknown camera error" : "Camera service has encountered a fatal error, please try again.";
            } else {
                str = "Camera device has encountered a fatal error, please try again.";
            }
            camera2Fragment.a(new Exception(str));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(CameraDevice cameraDevice) {
            if (Camera2Fragment.this.D.get()) {
                return;
            }
            Camera2Fragment.this.C.release();
            Camera2Fragment camera2Fragment = Camera2Fragment.this;
            camera2Fragment.q = cameraDevice;
            camera2Fragment.s();
            Camera2Fragment camera2Fragment2 = Camera2Fragment.this;
            AutoFitTextureView autoFitTextureView = camera2Fragment2.s;
            if (autoFitTextureView != null) {
                camera2Fragment2.a(autoFitTextureView.getWidth(), Camera2Fragment.this.s.getHeight());
            }
            Camera2Fragment.this.f();
        }
    };
    public int G = 0;
    public final CameraCaptureSession.CaptureCallback H = new CameraCaptureSession.CaptureCallback() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.3
        public final void a(CaptureResult captureResult) {
            int i = Camera2Fragment.this.G;
            if (i == 1) {
                Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num == null) {
                    Camera2Fragment.this.o();
                    return;
                }
                if (4 != num.intValue() && 5 != num.intValue()) {
                    return;
                }
                Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num2 != null && num2.intValue() != 2) {
                    Camera2Fragment.this.q();
                    return;
                }
            } else {
                if (i == 2) {
                    Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                    if (num3 == null || num3.intValue() == 5 || num3.intValue() == 4 || num3.intValue() == 2) {
                        Camera2Fragment.this.G = 3;
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    return;
                }
                Integer num4 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num4 != null && num4.intValue() == 5) {
                    return;
                }
            }
            Camera2Fragment camera2Fragment = Camera2Fragment.this;
            camera2Fragment.G = 4;
            camera2Fragment.o();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            a(totalCaptureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            a(captureResult);
        }
    };
    public CameraDevice q;
    public CameraCaptureSession r;
    public AutoFitTextureView s;
    public ImageReader t;
    public Size u;
    public Size v;
    public int w;
    public boolean x;
    public CaptureRequest.Builder y;
    public CaptureRequest z;

    public static class CompareSizesByArea implements Comparator<Size> {
        @Override // java.util.Comparator
        public final int compare(Size size, Size size2) {
            Size size3 = size;
            Size size4 = size2;
            return Long.signum((((long) size3.getWidth()) * ((long) size3.getHeight())) - (((long) size4.getWidth()) * ((long) size4.getHeight())));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.append(0, 90);
        sparseIntArray.append(1, 0);
        sparseIntArray.append(2, 270);
        sparseIntArray.append(3, 180);
    }

    public static Size a(Size[] sizeArr, int i, int i2, int i3, int i4, Size size) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int width = size.getWidth();
        int height = size.getHeight();
        for (Size size2 : sizeArr) {
            if (size2.getWidth() <= i3 && size2.getHeight() <= i4 && size2.getHeight() / size2.getWidth() == height / width) {
                if (size2.getWidth() < i || size2.getHeight() < i2) {
                    arrayList2.add(size2);
                } else {
                    arrayList.add(size2);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Size) Collections.min(arrayList, new CompareSizesByArea());
        }
        if (arrayList2.size() > 0) {
            return (Size) Collections.max(arrayList2, new CompareSizesByArea());
        }
        LogInstrumentation.d(Camera2Fragment.class.getSimpleName(), "Couldn't find any suitable preview size");
        return sizeArr[0];
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void b() {
        this.D.set(true);
        if (this.C.availablePermits() == 0) {
            this.C.release();
        }
        c();
        i();
        m();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public void c() {
        try {
            try {
                if (this.h != null) {
                    File file = new File(this.h.getPath());
                    if (file.length() == 0) {
                        file.delete();
                    }
                }
                this.C.acquire();
                CameraDevice cameraDevice = this.q;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    this.q = null;
                }
                MediaRecorder mediaRecorder = this.k;
                if (mediaRecorder != null) {
                    mediaRecorder.release();
                    this.k = null;
                }
            } catch (InterruptedException e) {
                a(new Exception("Interrupted while trying to lock camera opening.", e));
            }
        } finally {
            this.C.release();
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final boolean e() {
        return this.q != null && this.G == 0;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void g() {
        CaptureRequest.Builder builder;
        BaseCaptureInterface baseCaptureInterface = this.i;
        if (baseCaptureInterface == null || !baseCaptureInterface.l0() || this.r == null || (builder = this.y) == null) {
            return;
        }
        a(builder);
        CaptureRequest captureRequestBuild = this.y.build();
        this.z = captureRequestBuild;
        try {
            this.r.setRepeatingRequest(captureRequestBuild, this.H, this.B);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020b  */
    /* JADX WARN: Code duplicated, block: B:102:0x020e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0237 A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0286 A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0299 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x02bc A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02bf A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02c6 A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, LOOP:0: B:124:0x02bd->B:128:0x02c6, LOOP_END, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02df A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00da A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0183  */
    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Code duplicated, block: B:74:0x01af  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b8 A[Catch: InterruptedException -> 0x0040, CameraAccessException -> 0x0043, NullPointerException -> 0x0305, TRY_ENTER, TryCatch #2 {CameraAccessException -> 0x0043, InterruptedException -> 0x0040, NullPointerException -> 0x0305, blocks: (B:8:0x0029, B:10:0x0035, B:16:0x0046, B:18:0x004f, B:36:0x0097, B:39:0x00a2, B:41:0x00ae, B:43:0x00b6, B:44:0x00c1, B:56:0x0109, B:61:0x0125, B:65:0x0140, B:66:0x0145, B:67:0x0146, B:71:0x0186, B:79:0x01b8, B:91:0x01e2, B:103:0x0210, B:105:0x0259, B:111:0x0266, B:114:0x027b, B:121:0x029f, B:123:0x02bc, B:125:0x02bf, B:127:0x02c3, B:128:0x02c6, B:129:0x02c9, B:131:0x02df, B:132:0x02e5, B:115:0x0280, B:116:0x0285, B:117:0x0286, B:120:0x029b, B:134:0x02f4, B:135:0x02f9, B:104:0x0237, B:45:0x00c4, B:47:0x00d7, B:52:0x00f1, B:48:0x00da, B:57:0x010d, B:49:0x00dd, B:51:0x00e5, B:53:0x00f5, B:58:0x0111, B:60:0x0122, B:59:0x011a, B:20:0x0057, B:22:0x005f, B:35:0x0094, B:25:0x0064, B:27:0x006c, B:30:0x0075, B:32:0x0087, B:34:0x008f), top: B:141:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    /* JADX WARN: Code duplicated, block: B:89:0x01df  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x0204  */
    /* JADX WARN: Code duplicated, block: B:98:0x0206  */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x02bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x01b8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void h() {
        Exception exc;
        ImageButton imageButton;
        int iM0;
        StreamConfigurationMap streamConfigurationMap;
        Size size;
        int rotation;
        int iIntValue;
        boolean z;
        int iA;
        AutoFitTextureView autoFitTextureView;
        int width;
        int i;
        int[] iArr;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int width2 = this.s.getWidth();
        int height = this.s.getHeight();
        FragmentActivity activity = getActivity();
        if (activity == 0 || activity.isFinishing()) {
            return;
        }
        CameraManager cameraManager = (CameraManager) activity.getApplicationContext().getSystemService("camera");
        try {
            if (!this.C.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                a(new Exception("Time out waiting to lock camera opening."));
                return;
            }
            if (this.i.i1() == null || this.i.M() == null) {
                for (String str : cameraManager.getCameraIdList()) {
                    if (str != null) {
                        if (this.i.i1() != null && this.i.M() != null) {
                            break;
                        }
                        int iIntValue2 = ((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING)).intValue();
                        if (iIntValue2 == 0) {
                            this.i.b(str);
                        } else if (iIntValue2 == 1) {
                            this.i.a(str);
                        }
                    }
                }
            }
            int iD2 = this.i.d2();
            if (iD2 != 1) {
                if (iD2 == 2) {
                    imageButton = this.c;
                    iM0 = this.i.d1();
                } else if (getArguments().getBoolean("default_to_front_facing", false)) {
                    if (this.i.i1() != null) {
                        a(this.c, this.i.m0());
                        this.i.k(1);
                    } else {
                        a(this.c, this.i.d1());
                        if (this.i.M() != null) {
                            this.i.k(2);
                        } else {
                            this.i.k(0);
                        }
                    }
                } else if (this.i.M() != null) {
                    a(this.c, this.i.d1());
                    this.i.k(2);
                } else {
                    a(this.c, this.i.m0());
                    if (this.i.i1() != null) {
                        this.i.k(1);
                    } else {
                        this.i.k(0);
                    }
                }
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics((String) this.i.X());
                streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (!J && streamConfigurationMap == null) {
                    throw new AssertionError();
                }
                size = (Size) Collections.max(Arrays.asList(streamConfigurationMap.getOutputSizes(256)), new CompareSizesByArea());
                rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                iIntValue = num.intValue();
                int iA2 = Degrees.a(getActivity());
                if (d() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.w = Degrees.a(iIntValue, iA2, z);
                LogInstrumentation.d("Camera2Fragment", String.format("Orientations: Sensor = %d˚, Device = %d˚, Display = %d˚", num, Integer.valueOf(iA2), Integer.valueOf(this.w)));
                if (this.i.l0()) {
                    this.k = new MediaRecorder();
                    this.v = a((BaseCaptureInterface) activity, streamConfigurationMap.getOutputSizes(MediaRecorder.class));
                    this.u = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), width2, height, this.v);
                } else if (rotation == 0) {
                    if (iIntValue != 90 || iIntValue == 270) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Point point = new Point();
                    activity.getWindowManager().getDefaultDisplay().getSize(point);
                    i2 = point.x;
                    i3 = point.y;
                    if (z2) {
                        i2 = i3;
                        i3 = i2;
                        i5 = width2;
                        i4 = height;
                    } else {
                        i4 = width2;
                        i5 = height;
                    }
                    if (i2 > 1920) {
                        i6 = 1920;
                    } else {
                        i6 = i2;
                    }
                    if (i3 > 1080) {
                        i7 = 1080;
                    } else {
                        i7 = i3;
                    }
                    Size sizeA = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                    this.u = sizeA;
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(sizeA.getWidth(), this.u.getHeight(), 256, 2);
                    this.t = imageReaderNewInstance;
                    imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                            FileOutputStream fileOutputStream;
                            Image imageAcquireNextImage = imageReader.acquireNextImage();
                            ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                            int iRemaining = buffer.remaining();
                            byte[] bArr = new byte[iRemaining];
                            buffer.get(bArr);
                            Camera2Fragment camera2Fragment = Camera2Fragment.this;
                            FragmentActivity activity2 = camera2Fragment.getActivity();
                            String string = camera2Fragment.getArguments().getString("save_dir");
                            if (string == null) {
                                string = activity2.getCacheDir().getAbsolutePath();
                            }
                            String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                            File file = new File(string);
                            file.mkdirs();
                            File file2 = new File(file, "IMG_" + str2 + ".jpg");
                            FileOutputStream fileOutputStream2 = null;
                            try {
                                try {
                                    try {
                                        fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            fileOutputStream.write(bArr);
                                            imageAcquireNextImage.close();
                                            fileOutputStream.close();
                                        } catch (IOException e) {
                                            e = e;
                                            fileOutputStream2 = fileOutputStream;
                                            e.printStackTrace();
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream2 != null) {
                                                fileOutputStream2.close();
                                            }
                                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                            Camera2Fragment.this.h = Uri.fromFile(file2);
                                            Camera2Fragment camera2Fragment2 = Camera2Fragment.this;
                                            camera2Fragment2.i.a(camera2Fragment2.h);
                                        } catch (Throwable th) {
                                            th = th;
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                }
                                LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                Camera2Fragment.this.h = Uri.fromFile(file2);
                                Camera2Fragment camera2Fragment3 = Camera2Fragment.this;
                                camera2Fragment3.i.a(camera2Fragment3.h);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                            }
                        }
                    }, this.B);
                } else if (rotation == 1) {
                    if (iIntValue != 0 || iIntValue == 180) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Point point2 = new Point();
                    activity.getWindowManager().getDefaultDisplay().getSize(point2);
                    i2 = point2.x;
                    i3 = point2.y;
                    if (z2) {
                        i2 = i3;
                        i3 = i2;
                        i5 = width2;
                        i4 = height;
                    } else {
                        i4 = width2;
                        i5 = height;
                    }
                    if (i2 > 1920) {
                        i6 = 1920;
                    } else {
                        i6 = i2;
                    }
                    if (i3 > 1080) {
                        i7 = 1080;
                    } else {
                        i7 = i3;
                    }
                    Size sizeA2 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                    this.u = sizeA2;
                    ImageReader imageReaderNewInstance2 = ImageReader.newInstance(sizeA2.getWidth(), this.u.getHeight(), 256, 2);
                    this.t = imageReaderNewInstance2;
                    imageReaderNewInstance2.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                            FileOutputStream fileOutputStream;
                            Image imageAcquireNextImage = imageReader.acquireNextImage();
                            ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                            int iRemaining = buffer.remaining();
                            byte[] bArr = new byte[iRemaining];
                            buffer.get(bArr);
                            Camera2Fragment camera2Fragment = Camera2Fragment.this;
                            FragmentActivity activity2 = camera2Fragment.getActivity();
                            String string = camera2Fragment.getArguments().getString("save_dir");
                            if (string == null) {
                                string = activity2.getCacheDir().getAbsolutePath();
                            }
                            String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                            File file = new File(string);
                            file.mkdirs();
                            File file2 = new File(file, "IMG_" + str2 + ".jpg");
                            FileOutputStream fileOutputStream2 = null;
                            try {
                                try {
                                    try {
                                        fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            fileOutputStream.write(bArr);
                                            imageAcquireNextImage.close();
                                            fileOutputStream.close();
                                        } catch (IOException e) {
                                            e = e;
                                            fileOutputStream2 = fileOutputStream;
                                            e.printStackTrace();
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream2 != null) {
                                                fileOutputStream2.close();
                                            }
                                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                            Camera2Fragment.this.h = Uri.fromFile(file2);
                                            Camera2Fragment camera2Fragment3 = Camera2Fragment.this;
                                            camera2Fragment3.i.a(camera2Fragment3.h);
                                        } catch (Throwable th) {
                                            th = th;
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                }
                                LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                Camera2Fragment.this.h = Uri.fromFile(file2);
                                Camera2Fragment camera2Fragment4 = Camera2Fragment.this;
                                camera2Fragment4.i.a(camera2Fragment4.h);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                            }
                        }
                    }, this.B);
                } else {
                    if (rotation != 2) {
                        if (iIntValue != 90) {
                        }
                        z2 = true;
                        Point point3 = new Point();
                        activity.getWindowManager().getDefaultDisplay().getSize(point3);
                        i2 = point3.x;
                        i3 = point3.y;
                        if (z2) {
                            i2 = i3;
                            i3 = i2;
                            i5 = width2;
                            i4 = height;
                        } else {
                            i4 = width2;
                            i5 = height;
                        }
                        if (i2 > 1920) {
                            i6 = 1920;
                        } else {
                            i6 = i2;
                        }
                        if (i3 > 1080) {
                            i7 = 1080;
                        } else {
                            i7 = i3;
                        }
                        Size sizeA3 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                        this.u = sizeA3;
                        ImageReader imageReaderNewInstance3 = ImageReader.newInstance(sizeA3.getWidth(), this.u.getHeight(), 256, 2);
                        this.t = imageReaderNewInstance3;
                        imageReaderNewInstance3.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                            @Override // android.media.ImageReader.OnImageAvailableListener
                            public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                                FileOutputStream fileOutputStream;
                                Image imageAcquireNextImage = imageReader.acquireNextImage();
                                ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                                int iRemaining = buffer.remaining();
                                byte[] bArr = new byte[iRemaining];
                                buffer.get(bArr);
                                Camera2Fragment camera2Fragment = Camera2Fragment.this;
                                FragmentActivity activity2 = camera2Fragment.getActivity();
                                String string = camera2Fragment.getArguments().getString("save_dir");
                                if (string == null) {
                                    string = activity2.getCacheDir().getAbsolutePath();
                                }
                                String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                                File file = new File(string);
                                file.mkdirs();
                                File file2 = new File(file, "IMG_" + str2 + ".jpg");
                                FileOutputStream fileOutputStream2 = null;
                                try {
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(file2);
                                            try {
                                                fileOutputStream.write(bArr);
                                                imageAcquireNextImage.close();
                                                fileOutputStream.close();
                                            } catch (IOException e) {
                                                e = e;
                                                fileOutputStream2 = fileOutputStream;
                                                e.printStackTrace();
                                                imageAcquireNextImage.close();
                                                if (fileOutputStream2 != null) {
                                                    fileOutputStream2.close();
                                                }
                                                LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                                Camera2Fragment.this.h = Uri.fromFile(file2);
                                                Camera2Fragment camera2Fragment4 = Camera2Fragment.this;
                                                camera2Fragment4.i.a(camera2Fragment4.h);
                                            } catch (Throwable th) {
                                                th = th;
                                                imageAcquireNextImage.close();
                                                if (fileOutputStream != null) {
                                                    try {
                                                        fileOutputStream.close();
                                                    } catch (IOException e2) {
                                                        e2.printStackTrace();
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                    }
                                    LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                    Camera2Fragment.this.h = Uri.fromFile(file2);
                                    Camera2Fragment camera2Fragment5 = Camera2Fragment.this;
                                    camera2Fragment5.i.a(camera2Fragment5.h);
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                }
                            }
                        }, this.B);
                    } else if (rotation != 3) {
                        LogInstrumentation.e("stillshot", "Display rotation is invalid: " + rotation);
                    } else {
                        if (iIntValue != 0) {
                        }
                        z2 = true;
                        Point point4 = new Point();
                        activity.getWindowManager().getDefaultDisplay().getSize(point4);
                        i2 = point4.x;
                        i3 = point4.y;
                        if (z2) {
                            i2 = i3;
                            i3 = i2;
                            i5 = width2;
                            i4 = height;
                        } else {
                            i4 = width2;
                            i5 = height;
                        }
                        if (i2 > 1920) {
                            i6 = 1920;
                        } else {
                            i6 = i2;
                        }
                        if (i3 > 1080) {
                            i7 = 1080;
                        } else {
                            i7 = i3;
                        }
                        Size sizeA4 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                        this.u = sizeA4;
                        ImageReader imageReaderNewInstance4 = ImageReader.newInstance(sizeA4.getWidth(), this.u.getHeight(), 256, 2);
                        this.t = imageReaderNewInstance4;
                        imageReaderNewInstance4.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                            @Override // android.media.ImageReader.OnImageAvailableListener
                            public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                                FileOutputStream fileOutputStream;
                                Image imageAcquireNextImage = imageReader.acquireNextImage();
                                ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                                int iRemaining = buffer.remaining();
                                byte[] bArr = new byte[iRemaining];
                                buffer.get(bArr);
                                Camera2Fragment camera2Fragment = Camera2Fragment.this;
                                FragmentActivity activity2 = camera2Fragment.getActivity();
                                String string = camera2Fragment.getArguments().getString("save_dir");
                                if (string == null) {
                                    string = activity2.getCacheDir().getAbsolutePath();
                                }
                                String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                                File file = new File(string);
                                file.mkdirs();
                                File file2 = new File(file, "IMG_" + str2 + ".jpg");
                                FileOutputStream fileOutputStream2 = null;
                                try {
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(file2);
                                            try {
                                                fileOutputStream.write(bArr);
                                                imageAcquireNextImage.close();
                                                fileOutputStream.close();
                                            } catch (IOException e) {
                                                e = e;
                                                fileOutputStream2 = fileOutputStream;
                                                e.printStackTrace();
                                                imageAcquireNextImage.close();
                                                if (fileOutputStream2 != null) {
                                                    fileOutputStream2.close();
                                                }
                                                LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                                Camera2Fragment.this.h = Uri.fromFile(file2);
                                                Camera2Fragment camera2Fragment5 = Camera2Fragment.this;
                                                camera2Fragment5.i.a(camera2Fragment5.h);
                                            } catch (Throwable th) {
                                                th = th;
                                                imageAcquireNextImage.close();
                                                if (fileOutputStream != null) {
                                                    try {
                                                        fileOutputStream.close();
                                                    } catch (IOException e2) {
                                                        e2.printStackTrace();
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                    }
                                    LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                    Camera2Fragment.this.h = Uri.fromFile(file2);
                                    Camera2Fragment camera2Fragment6 = Camera2Fragment.this;
                                    camera2Fragment6.i.a(camera2Fragment6.h);
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                }
                            }
                        }, this.B);
                    }
                    z2 = false;
                    Point point5 = new Point();
                    activity.getWindowManager().getDefaultDisplay().getSize(point5);
                    i2 = point5.x;
                    i3 = point5.y;
                    if (z2) {
                        i2 = i3;
                        i3 = i2;
                        i5 = width2;
                        i4 = height;
                    } else {
                        i4 = width2;
                        i5 = height;
                    }
                    if (i2 > 1920) {
                        i6 = 1920;
                    } else {
                        i6 = i2;
                    }
                    if (i3 > 1080) {
                        i7 = 1080;
                    } else {
                        i7 = i3;
                    }
                    Size sizeA5 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                    this.u = sizeA5;
                    ImageReader imageReaderNewInstance5 = ImageReader.newInstance(sizeA5.getWidth(), this.u.getHeight(), 256, 2);
                    this.t = imageReaderNewInstance5;
                    imageReaderNewInstance5.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                            FileOutputStream fileOutputStream;
                            Image imageAcquireNextImage = imageReader.acquireNextImage();
                            ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                            int iRemaining = buffer.remaining();
                            byte[] bArr = new byte[iRemaining];
                            buffer.get(bArr);
                            Camera2Fragment camera2Fragment = Camera2Fragment.this;
                            FragmentActivity activity2 = camera2Fragment.getActivity();
                            String string = camera2Fragment.getArguments().getString("save_dir");
                            if (string == null) {
                                string = activity2.getCacheDir().getAbsolutePath();
                            }
                            String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                            File file = new File(string);
                            file.mkdirs();
                            File file2 = new File(file, "IMG_" + str2 + ".jpg");
                            FileOutputStream fileOutputStream2 = null;
                            try {
                                try {
                                    try {
                                        fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            fileOutputStream.write(bArr);
                                            imageAcquireNextImage.close();
                                            fileOutputStream.close();
                                        } catch (IOException e) {
                                            e = e;
                                            fileOutputStream2 = fileOutputStream;
                                            e.printStackTrace();
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream2 != null) {
                                                fileOutputStream2.close();
                                            }
                                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                            Camera2Fragment.this.h = Uri.fromFile(file2);
                                            Camera2Fragment camera2Fragment6 = Camera2Fragment.this;
                                            camera2Fragment6.i.a(camera2Fragment6.h);
                                        } catch (Throwable th) {
                                            th = th;
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                }
                                LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                Camera2Fragment.this.h = Uri.fromFile(file2);
                                Camera2Fragment camera2Fragment7 = Camera2Fragment.this;
                                camera2Fragment7.i.a(camera2Fragment7.h);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                            }
                        }
                    }, this.B);
                }
                iA = VideoStreamView.a(activity);
                if (iA != 0 || iA == 8) {
                    autoFitTextureView = this.s;
                    width = this.u.getWidth();
                    int height2 = this.u.getHeight();
                    autoFitTextureView.getClass();
                    if (width >= 0 || height2 < 0) {
                        throw new IllegalArgumentException("Size cannot be negative.");
                    }
                    autoFitTextureView.a = width;
                    autoFitTextureView.b = height2;
                } else {
                    autoFitTextureView = this.s;
                    int height3 = this.u.getHeight();
                    int width3 = this.u.getWidth();
                    autoFitTextureView.getClass();
                    if (height3 < 0 || width3 < 0) {
                        throw new IllegalArgumentException("Size cannot be negative.");
                    }
                    autoFitTextureView.a = height3;
                    autoFitTextureView.b = width3;
                }
                autoFitTextureView.requestLayout();
                ((RelativeLayout.LayoutParams) this.s.getLayoutParams()).addRule(13);
                this.x = false;
                iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
                if (iArr != null) {
                    for (int i8 : iArr) {
                        if (i8 != 0) {
                            this.x = true;
                            break;
                        }
                    }
                }
                a(width2, height);
                this.i.a(CameraUtil.a(getActivity(), cameraCharacteristics));
                if (d() != 1) {
                    j();
                    g();
                }
                cameraManager.openCamera((String) this.i.X(), this.F, (Handler) null);
            }
            imageButton = this.c;
            iM0 = this.i.m0();
            a(imageButton, iM0);
            CameraCharacteristics cameraCharacteristics2 = cameraManager.getCameraCharacteristics((String) this.i.X());
            streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics2.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (!J) {
                throw new AssertionError();
            }
            size = (Size) Collections.max(Arrays.asList(streamConfigurationMap.getOutputSizes(256)), new CompareSizesByArea());
            rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            Integer num2 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
            iIntValue = num2.intValue();
            int iA3 = Degrees.a(getActivity());
            if (d() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.w = Degrees.a(iIntValue, iA3, z);
            LogInstrumentation.d("Camera2Fragment", String.format("Orientations: Sensor = %d˚, Device = %d˚, Display = %d˚", num2, Integer.valueOf(iA3), Integer.valueOf(this.w)));
            if (this.i.l0()) {
                this.k = new MediaRecorder();
                this.v = a((BaseCaptureInterface) activity, streamConfigurationMap.getOutputSizes(MediaRecorder.class));
                this.u = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), width2, height, this.v);
            } else if (rotation == 0) {
                if (iIntValue != 90) {
                }
                z2 = true;
                Point point6 = new Point();
                activity.getWindowManager().getDefaultDisplay().getSize(point6);
                i2 = point6.x;
                i3 = point6.y;
                if (z2) {
                    i2 = i3;
                    i3 = i2;
                    i5 = width2;
                    i4 = height;
                } else {
                    i4 = width2;
                    i5 = height;
                }
                if (i2 > 1920) {
                    i6 = 1920;
                } else {
                    i6 = i2;
                }
                if (i3 > 1080) {
                    i7 = 1080;
                } else {
                    i7 = i3;
                }
                Size sizeA6 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                this.u = sizeA6;
                ImageReader imageReaderNewInstance6 = ImageReader.newInstance(sizeA6.getWidth(), this.u.getHeight(), 256, 2);
                this.t = imageReaderNewInstance6;
                imageReaderNewInstance6.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                        FileOutputStream fileOutputStream;
                        Image imageAcquireNextImage = imageReader.acquireNextImage();
                        ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                        int iRemaining = buffer.remaining();
                        byte[] bArr = new byte[iRemaining];
                        buffer.get(bArr);
                        Camera2Fragment camera2Fragment = Camera2Fragment.this;
                        FragmentActivity activity2 = camera2Fragment.getActivity();
                        String string = camera2Fragment.getArguments().getString("save_dir");
                        if (string == null) {
                            string = activity2.getCacheDir().getAbsolutePath();
                        }
                        String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                        File file = new File(string);
                        file.mkdirs();
                        File file2 = new File(file, "IMG_" + str2 + ".jpg");
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        fileOutputStream.write(bArr);
                                        imageAcquireNextImage.close();
                                        fileOutputStream.close();
                                    } catch (IOException e) {
                                        e = e;
                                        fileOutputStream2 = fileOutputStream;
                                        e.printStackTrace();
                                        imageAcquireNextImage.close();
                                        if (fileOutputStream2 != null) {
                                            fileOutputStream2.close();
                                        }
                                        LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                        Camera2Fragment.this.h = Uri.fromFile(file2);
                                        Camera2Fragment camera2Fragment7 = Camera2Fragment.this;
                                        camera2Fragment7.i.a(camera2Fragment7.h);
                                    } catch (Throwable th) {
                                        th = th;
                                        imageAcquireNextImage.close();
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            } catch (IOException e4) {
                                e = e4;
                            }
                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                            Camera2Fragment.this.h = Uri.fromFile(file2);
                            Camera2Fragment camera2Fragment8 = Camera2Fragment.this;
                            camera2Fragment8.i.a(camera2Fragment8.h);
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                        }
                    }
                }, this.B);
            } else if (rotation == 1) {
                if (iIntValue != 0) {
                }
                z2 = true;
                Point point7 = new Point();
                activity.getWindowManager().getDefaultDisplay().getSize(point7);
                i2 = point7.x;
                i3 = point7.y;
                if (z2) {
                    i2 = i3;
                    i3 = i2;
                    i5 = width2;
                    i4 = height;
                } else {
                    i4 = width2;
                    i5 = height;
                }
                if (i2 > 1920) {
                    i6 = 1920;
                } else {
                    i6 = i2;
                }
                if (i3 > 1080) {
                    i7 = 1080;
                } else {
                    i7 = i3;
                }
                Size sizeA7 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                this.u = sizeA7;
                ImageReader imageReaderNewInstance7 = ImageReader.newInstance(sizeA7.getWidth(), this.u.getHeight(), 256, 2);
                this.t = imageReaderNewInstance7;
                imageReaderNewInstance7.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                        FileOutputStream fileOutputStream;
                        Image imageAcquireNextImage = imageReader.acquireNextImage();
                        ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                        int iRemaining = buffer.remaining();
                        byte[] bArr = new byte[iRemaining];
                        buffer.get(bArr);
                        Camera2Fragment camera2Fragment = Camera2Fragment.this;
                        FragmentActivity activity2 = camera2Fragment.getActivity();
                        String string = camera2Fragment.getArguments().getString("save_dir");
                        if (string == null) {
                            string = activity2.getCacheDir().getAbsolutePath();
                        }
                        String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                        File file = new File(string);
                        file.mkdirs();
                        File file2 = new File(file, "IMG_" + str2 + ".jpg");
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        fileOutputStream.write(bArr);
                                        imageAcquireNextImage.close();
                                        fileOutputStream.close();
                                    } catch (IOException e) {
                                        e = e;
                                        fileOutputStream2 = fileOutputStream;
                                        e.printStackTrace();
                                        imageAcquireNextImage.close();
                                        if (fileOutputStream2 != null) {
                                            fileOutputStream2.close();
                                        }
                                        LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                        Camera2Fragment.this.h = Uri.fromFile(file2);
                                        Camera2Fragment camera2Fragment8 = Camera2Fragment.this;
                                        camera2Fragment8.i.a(camera2Fragment8.h);
                                    } catch (Throwable th) {
                                        th = th;
                                        imageAcquireNextImage.close();
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            } catch (IOException e4) {
                                e = e4;
                            }
                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                            Camera2Fragment.this.h = Uri.fromFile(file2);
                            Camera2Fragment camera2Fragment9 = Camera2Fragment.this;
                            camera2Fragment9.i.a(camera2Fragment9.h);
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                        }
                    }
                }, this.B);
            } else {
                if (rotation != 2) {
                    if (iIntValue != 90) {
                    }
                    z2 = true;
                    Point point8 = new Point();
                    activity.getWindowManager().getDefaultDisplay().getSize(point8);
                    i2 = point8.x;
                    i3 = point8.y;
                    if (z2) {
                        i2 = i3;
                        i3 = i2;
                        i5 = width2;
                        i4 = height;
                    } else {
                        i4 = width2;
                        i5 = height;
                    }
                    if (i2 > 1920) {
                        i6 = 1920;
                    } else {
                        i6 = i2;
                    }
                    if (i3 > 1080) {
                        i7 = 1080;
                    } else {
                        i7 = i3;
                    }
                    Size sizeA8 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                    this.u = sizeA8;
                    ImageReader imageReaderNewInstance8 = ImageReader.newInstance(sizeA8.getWidth(), this.u.getHeight(), 256, 2);
                    this.t = imageReaderNewInstance8;
                    imageReaderNewInstance8.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                            FileOutputStream fileOutputStream;
                            Image imageAcquireNextImage = imageReader.acquireNextImage();
                            ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                            int iRemaining = buffer.remaining();
                            byte[] bArr = new byte[iRemaining];
                            buffer.get(bArr);
                            Camera2Fragment camera2Fragment = Camera2Fragment.this;
                            FragmentActivity activity2 = camera2Fragment.getActivity();
                            String string = camera2Fragment.getArguments().getString("save_dir");
                            if (string == null) {
                                string = activity2.getCacheDir().getAbsolutePath();
                            }
                            String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                            File file = new File(string);
                            file.mkdirs();
                            File file2 = new File(file, "IMG_" + str2 + ".jpg");
                            FileOutputStream fileOutputStream2 = null;
                            try {
                                try {
                                    try {
                                        fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            fileOutputStream.write(bArr);
                                            imageAcquireNextImage.close();
                                            fileOutputStream.close();
                                        } catch (IOException e) {
                                            e = e;
                                            fileOutputStream2 = fileOutputStream;
                                            e.printStackTrace();
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream2 != null) {
                                                fileOutputStream2.close();
                                            }
                                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                            Camera2Fragment.this.h = Uri.fromFile(file2);
                                            Camera2Fragment camera2Fragment9 = Camera2Fragment.this;
                                            camera2Fragment9.i.a(camera2Fragment9.h);
                                        } catch (Throwable th) {
                                            th = th;
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                }
                                LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                Camera2Fragment.this.h = Uri.fromFile(file2);
                                Camera2Fragment camera2Fragment10 = Camera2Fragment.this;
                                camera2Fragment10.i.a(camera2Fragment10.h);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                            }
                        }
                    }, this.B);
                } else if (rotation != 3) {
                    LogInstrumentation.e("stillshot", "Display rotation is invalid: " + rotation);
                } else {
                    if (iIntValue != 0) {
                    }
                    z2 = true;
                    Point point9 = new Point();
                    activity.getWindowManager().getDefaultDisplay().getSize(point9);
                    i2 = point9.x;
                    i3 = point9.y;
                    if (z2) {
                        i2 = i3;
                        i3 = i2;
                        i5 = width2;
                        i4 = height;
                    } else {
                        i4 = width2;
                        i5 = height;
                    }
                    if (i2 > 1920) {
                        i6 = 1920;
                    } else {
                        i6 = i2;
                    }
                    if (i3 > 1080) {
                        i7 = 1080;
                    } else {
                        i7 = i3;
                    }
                    Size sizeA9 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                    this.u = sizeA9;
                    ImageReader imageReaderNewInstance9 = ImageReader.newInstance(sizeA9.getWidth(), this.u.getHeight(), 256, 2);
                    this.t = imageReaderNewInstance9;
                    imageReaderNewInstance9.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                            FileOutputStream fileOutputStream;
                            Image imageAcquireNextImage = imageReader.acquireNextImage();
                            ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                            int iRemaining = buffer.remaining();
                            byte[] bArr = new byte[iRemaining];
                            buffer.get(bArr);
                            Camera2Fragment camera2Fragment = Camera2Fragment.this;
                            FragmentActivity activity2 = camera2Fragment.getActivity();
                            String string = camera2Fragment.getArguments().getString("save_dir");
                            if (string == null) {
                                string = activity2.getCacheDir().getAbsolutePath();
                            }
                            String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                            File file = new File(string);
                            file.mkdirs();
                            File file2 = new File(file, "IMG_" + str2 + ".jpg");
                            FileOutputStream fileOutputStream2 = null;
                            try {
                                try {
                                    try {
                                        fileOutputStream = new FileOutputStream(file2);
                                        try {
                                            fileOutputStream.write(bArr);
                                            imageAcquireNextImage.close();
                                            fileOutputStream.close();
                                        } catch (IOException e) {
                                            e = e;
                                            fileOutputStream2 = fileOutputStream;
                                            e.printStackTrace();
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream2 != null) {
                                                fileOutputStream2.close();
                                            }
                                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                            Camera2Fragment.this.h = Uri.fromFile(file2);
                                            Camera2Fragment camera2Fragment10 = Camera2Fragment.this;
                                            camera2Fragment10.i.a(camera2Fragment10.h);
                                        } catch (Throwable th) {
                                            th = th;
                                            imageAcquireNextImage.close();
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                }
                                LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                Camera2Fragment.this.h = Uri.fromFile(file2);
                                Camera2Fragment camera2Fragment11 = Camera2Fragment.this;
                                camera2Fragment11.i.a(camera2Fragment11.h);
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                            }
                        }
                    }, this.B);
                }
                z2 = false;
                Point point10 = new Point();
                activity.getWindowManager().getDefaultDisplay().getSize(point10);
                i2 = point10.x;
                i3 = point10.y;
                if (z2) {
                    i2 = i3;
                    i3 = i2;
                    i5 = width2;
                    i4 = height;
                } else {
                    i4 = width2;
                    i5 = height;
                }
                if (i2 > 1920) {
                    i6 = 1920;
                } else {
                    i6 = i2;
                }
                if (i3 > 1080) {
                    i7 = 1080;
                } else {
                    i7 = i3;
                }
                Size sizeA10 = a(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), i4, i5, i6, i7, size);
                this.u = sizeA10;
                ImageReader imageReaderNewInstance10 = ImageReader.newInstance(sizeA10.getWidth(), this.u.getHeight(), 256, 2);
                this.t = imageReaderNewInstance10;
                imageReaderNewInstance10.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.4
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) throws Throwable {
                        FileOutputStream fileOutputStream;
                        Image imageAcquireNextImage = imageReader.acquireNextImage();
                        ByteBuffer buffer = imageAcquireNextImage.getPlanes()[0].getBuffer();
                        int iRemaining = buffer.remaining();
                        byte[] bArr = new byte[iRemaining];
                        buffer.get(bArr);
                        Camera2Fragment camera2Fragment = Camera2Fragment.this;
                        FragmentActivity activity2 = camera2Fragment.getActivity();
                        String string = camera2Fragment.getArguments().getString("save_dir");
                        if (string == null) {
                            string = activity2.getCacheDir().getAbsolutePath();
                        }
                        String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                        File file = new File(string);
                        file.mkdirs();
                        File file2 = new File(file, "IMG_" + str2 + ".jpg");
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        fileOutputStream.write(bArr);
                                        imageAcquireNextImage.close();
                                        fileOutputStream.close();
                                    } catch (IOException e) {
                                        e = e;
                                        fileOutputStream2 = fileOutputStream;
                                        e.printStackTrace();
                                        imageAcquireNextImage.close();
                                        if (fileOutputStream2 != null) {
                                            fileOutputStream2.close();
                                        }
                                        LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                                        Camera2Fragment.this.h = Uri.fromFile(file2);
                                        Camera2Fragment camera2Fragment11 = Camera2Fragment.this;
                                        camera2Fragment11.i.a(camera2Fragment11.h);
                                    } catch (Throwable th) {
                                        th = th;
                                        imageAcquireNextImage.close();
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            } catch (IOException e4) {
                                e = e4;
                            }
                            LogInstrumentation.d("stillshot", "picture saved to disk - jpeg, size: " + iRemaining);
                            Camera2Fragment.this.h = Uri.fromFile(file2);
                            Camera2Fragment camera2Fragment12 = Camera2Fragment.this;
                            camera2Fragment12.i.a(camera2Fragment12.h);
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                        }
                    }
                }, this.B);
            }
            iA = VideoStreamView.a(activity);
            if (iA != 0) {
                autoFitTextureView = this.s;
                width = this.u.getWidth();
                int height4 = this.u.getHeight();
                autoFitTextureView.getClass();
                if (width >= 0) {
                }
                throw new IllegalArgumentException("Size cannot be negative.");
            }
            autoFitTextureView = this.s;
            width = this.u.getWidth();
            int height5 = this.u.getHeight();
            autoFitTextureView.getClass();
            if (width >= 0) {
            }
            throw new IllegalArgumentException("Size cannot be negative.");
            autoFitTextureView.requestLayout();
            ((RelativeLayout.LayoutParams) this.s.getLayoutParams()).addRule(13);
            this.x = false;
            iArr = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            if (iArr != null) {
                while (i < r8) {
                    if (i8 != 0) {
                        this.x = true;
                        break;
                    }
                }
            }
            a(width2, height);
            this.i.a(CameraUtil.a(getActivity(), cameraCharacteristics2));
            if (d() != 1) {
                j();
                g();
            }
            cameraManager.openCamera((String) this.i.X(), this.F, (Handler) null);
        } catch (CameraAccessException e) {
            exc = new Exception("Cannot access the camera.", e);
            a(exc);
        } catch (InterruptedException e2) {
            exc = new Exception("Interrupted while trying to lock camera opening.", e2);
            a(exc);
        } catch (NullPointerException unused) {
            Toast.makeText(getActivity(), "This device doesn't support the Camera2 API.", 1).show();
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final boolean l() {
        super.l();
        try {
            a(this.a, this.i.D0());
            if (!CameraUtil.a()) {
                this.c.setVisibility(8);
            }
            if (!this.i.q1()) {
                this.i.a(System.currentTimeMillis());
                k();
            }
            this.k.start();
            this.a.setEnabled(false);
            this.a.postDelayed(new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.8
                @Override // java.lang.Runnable
                public final void run() {
                    Camera2Fragment.this.a.setEnabled(true);
                }
            }, 200L);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            this.i.a(-1L);
            a(false);
            a(new Exception("Failed to start recording: " + th.getMessage(), th));
            return false;
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void n() {
        p();
    }

    public final void o() {
        FragmentActivity activity;
        CameraDevice cameraDevice;
        try {
            try {
                this.C.acquire();
                if (this.q != null && !this.D.get() && (activity = getActivity()) != null && (cameraDevice = this.q) != null) {
                    CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2);
                    builderCreateCaptureRequest.addTarget(this.t.getSurface());
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 4);
                    a(builderCreateCaptureRequest);
                    int iIntValue = ((Integer) ((CameraManager) activity.getApplicationContext().getSystemService("camera")).getCameraCharacteristics(this.q.getId()).get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                    int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
                    if (iIntValue != 270 ? !(iIntValue != 90 || d() != 1 || (rotation != 1 && rotation != 3)) : !(d() != 2 && rotation != 0 && rotation != 2)) {
                        rotation = (rotation + 2) % 4;
                    }
                    builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(I.get(rotation)));
                    CameraCaptureSession.CaptureCallback captureCallback = new CameraCaptureSession.CaptureCallback() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.9
                        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                            LogInstrumentation.d("stillshot", "onCaptureCompleted");
                            Camera2Fragment.this.t();
                        }
                    };
                    this.r.stopRepeating();
                    this.r.capture(builderCreateCaptureRequest.build(), captureCallback, null);
                }
            } finally {
                this.C.release();
            }
        } catch (CameraAccessException e) {
            e = e;
            e.printStackTrace();
        } catch (InterruptedException e2) {
            e = e2;
            e.printStackTrace();
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            this.s.getSurfaceTexture().release();
        } catch (Throwable unused) {
        }
        this.s = null;
        this.r = null;
        this.t = null;
        this.q = null;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        m();
        this.A.quitSafely();
        try {
            this.A.join();
            this.A = null;
            this.B = null;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        super.onPause();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.D.set(false);
        HandlerThread handlerThread = new HandlerThread("CameraBackground");
        this.A = handlerThread;
        handlerThread.start();
        this.B = new Handler(this.A.getLooper());
        if (this.s.isAvailable()) {
            h();
        } else {
            this.s.setSurfaceTextureListener(this.E);
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.s = (AutoFitTextureView) view.findViewById(R.id.texture);
    }

    public final void p() {
        try {
            if (!this.x) {
                q();
                return;
            }
            this.y.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            this.G = 1;
            a(this.y);
            this.r.capture(this.y.build(), this.H, this.B);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    public final void q() {
        try {
            this.y.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            this.G = 2;
            a(this.y);
            this.r.capture(this.y.build(), this.H, this.B);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean r() {
        FragmentActivity activity = getActivity();
        if (activity == 0) {
            return false;
        }
        BaseCaptureInterface baseCaptureInterface = (BaseCaptureInterface) activity;
        if (this.k == null) {
            this.k = new MediaRecorder();
        }
        boolean zZ0 = this.i.Z0();
        boolean z = ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") == 0;
        if (z && !zZ0) {
            this.k.setAudioSource(0);
        } else if (!zZ0) {
            Toast.makeText(getActivity(), R.string.ujet_mcam_no_audio_access, 1).show();
        }
        this.k.setVideoSource(2);
        CamcorderProfile camcorderProfile = CamcorderProfile.get(0, this.i.d0());
        this.k.setOutputFormat(camcorderProfile.fileFormat);
        this.k.setVideoFrameRate(this.i.g(camcorderProfile.videoFrameRate));
        this.k.setVideoSize(this.v.getWidth(), this.v.getHeight());
        this.k.setVideoEncodingBitRate(this.i.l(camcorderProfile.videoBitRate));
        this.k.setVideoEncoder(camcorderProfile.videoCodec);
        if (z && !zZ0) {
            this.k.setAudioEncodingBitRate(this.i.j(camcorderProfile.audioBitRate));
            this.k.setAudioChannels(camcorderProfile.audioChannels);
            this.k.setAudioSamplingRate(camcorderProfile.audioSampleRate);
            this.k.setAudioEncoder(camcorderProfile.audioCodec);
        }
        FragmentActivity activity2 = getActivity();
        String string = getArguments().getString("save_dir");
        if (string == null) {
            string = activity2.getCacheDir().getAbsolutePath();
        }
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        File file = new File(string);
        file.mkdirs();
        Uri uriFromFile = Uri.fromFile(new File(file, "VID_" + str + ".mp4"));
        this.h = uriFromFile;
        this.k.setOutputFile(uriFromFile.getPath());
        if (baseCaptureInterface.r1() > 0) {
            this.k.setMaxFileSize(baseCaptureInterface.r1());
            this.k.setOnInfoListener(new MediaRecorder.OnInfoListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.6
                @Override // android.media.MediaRecorder.OnInfoListener
                public final void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
                    if (i == 802) {
                        if (Build.BRAND.equals("Nokia")) {
                            Build.MODEL.equals("TA-1004");
                        }
                    } else if (i == 801) {
                        Toast.makeText(Camera2Fragment.this.getActivity(), R.string.ujet_mcam_file_size_limit_reached, 0).show();
                        Camera2Fragment.this.a(false);
                    }
                }
            });
        }
        this.k.setOrientationHint(this.w);
        this.k.setOnErrorListener(new MediaRecorder.OnErrorListener() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.7
            @Override // android.media.MediaRecorder.OnErrorListener
            public final void onError(MediaRecorder mediaRecorder, int i, int i2) {
                Locale locale = Locale.US;
                Camera2Fragment.this.a(new Exception("Occurred an unexpected error on MediaRecorder what: " + i + ", extra: " + i2));
            }
        });
        try {
            this.k.prepare();
            return true;
        } catch (Throwable th) {
            a(new Exception("Failed to prepare the media recorder: " + th.getMessage(), th));
            return false;
        }
    }

    public final void s() {
        if (this.q == null || !this.s.isAvailable() || this.u == null) {
            return;
        }
        try {
            if (this.i.l0() || r()) {
                SurfaceTexture surfaceTexture = this.s.getSurfaceTexture();
                if (!J && surfaceTexture == null) {
                    throw new AssertionError();
                }
                surfaceTexture.setDefaultBufferSize(this.u.getWidth(), this.u.getHeight());
                ArrayList arrayList = new ArrayList();
                Surface surface = new Surface(surfaceTexture);
                arrayList.add(surface);
                if (this.i.l0()) {
                    CaptureRequest.Builder builderCreateCaptureRequest = this.q.createCaptureRequest(1);
                    this.y = builderCreateCaptureRequest;
                    builderCreateCaptureRequest.addTarget(surface);
                    arrayList.add(this.t.getSurface());
                } else {
                    CaptureRequest.Builder builderCreateCaptureRequest2 = this.q.createCaptureRequest(3);
                    this.y = builderCreateCaptureRequest2;
                    builderCreateCaptureRequest2.addTarget(surface);
                    Surface surface2 = this.k.getSurface();
                    arrayList.add(surface2);
                    this.y.addTarget(surface2);
                }
                this.q.createCaptureSession(arrayList, new CameraCaptureSession.StateCallback() { // from class: co.ujet.android.libs.materialcamera.internal.Camera2Fragment.5
                    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                        Camera2Fragment.this.a(new Exception("Camera configuration failed"));
                    }

                    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
                        Camera2Fragment camera2Fragment = Camera2Fragment.this;
                        if (camera2Fragment.q == null) {
                            return;
                        }
                        camera2Fragment.r = cameraCaptureSession;
                        camera2Fragment.u();
                    }
                }, this.B);
            }
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.concurrent.Semaphore] */
    public final void t() {
        try {
            try {
                this.C.acquire();
                if (this.q != null && !this.D.get()) {
                    this.y.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    a(this.y);
                    this.r.capture(this.y.build(), this.H, this.B);
                    this.G = 0;
                    this.r.setRepeatingRequest(this.z, this.H, this.B);
                }
            } finally {
                this.C.release();
            }
        } catch (CameraAccessException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public final void u() {
        try {
            try {
                this.C.acquire();
                if (this.q != null && !this.D.get()) {
                    try {
                        if (this.i.l0()) {
                            this.y.set(CaptureRequest.CONTROL_AF_MODE, 4);
                            a(this.y);
                            CaptureRequest captureRequestBuild = this.y.build();
                            this.z = captureRequestBuild;
                            this.r.setRepeatingRequest(captureRequestBuild, this.H, this.B);
                        } else {
                            this.y.set(CaptureRequest.CONTROL_MODE, 1);
                            CaptureRequest captureRequestBuild2 = this.y.build();
                            this.z = captureRequestBuild2;
                            this.r.setRepeatingRequest(captureRequestBuild2, null, this.B);
                        }
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                    }
                }
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        } finally {
            this.C.release();
        }
    }

    public static Size a(Size[] sizeArr, int i, int i2, Size size) {
        ArrayList arrayList = new ArrayList();
        int width = size.getWidth();
        int height = size.getHeight();
        for (Size size2 : sizeArr) {
            if (size2.getHeight() / size2.getWidth() == height / width && size2.getWidth() >= i && size2.getHeight() >= i2) {
                arrayList.add(size2);
            }
        }
        if (arrayList.size() > 0) {
            return (Size) Collections.min(arrayList, new CompareSizesByArea());
        }
        LogInstrumentation.d(Camera2Fragment.class.getSimpleName(), "Couldn't find any suitable preview size");
        return size;
    }

    public static Size a(BaseCaptureInterface baseCaptureInterface, Size[] sizeArr) {
        Size size = null;
        for (Size size2 : sizeArr) {
            if (size2.getHeight() <= baseCaptureInterface.v0()) {
                if (size2.getWidth() == baseCaptureInterface.Q1() * size2.getHeight()) {
                    return size2;
                }
                if (baseCaptureInterface.v0() >= size2.getHeight()) {
                    size = size2;
                }
            }
        }
        if (size != null) {
            return size;
        }
        LogInstrumentation.d(Camera2Fragment.class.getSimpleName(), "Couldn't find any suitable video size");
        return sizeArr[sizeArr.length - 1];
    }

    public final void a(int i, int i2) {
        float f;
        FragmentActivity activity = getActivity();
        if (this.s == null || this.u == null || activity == null) {
            return;
        }
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        Matrix matrix = new Matrix();
        float f2 = i;
        float f3 = i2;
        RectF rectF = new RectF(0.0f, 0.0f, f2, f3);
        RectF rectF2 = new RectF(0.0f, 0.0f, this.u.getHeight(), this.u.getWidth());
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        if (1 != rotation && 3 != rotation) {
            if (2 == rotation) {
                f = 180.0f;
            }
            this.s.setTransform(matrix);
        } else {
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            float fMax = Math.max(f3 / this.u.getHeight(), f2 / this.u.getWidth());
            matrix.postScale(fMax, fMax, fCenterX, fCenterY);
            f = (rotation - 2) * 90;
        }
        matrix.postRotate(f, fCenterX, fCenterY);
        this.s.setTransform(matrix);
    }

    public final void a(CaptureRequest.Builder builder) {
        int i = 1;
        this.y.set(CaptureRequest.CONTROL_MODE, 1);
        int iY0 = this.i.y0();
        int i2 = 2;
        if (iY0 == 1) {
            i = 2;
            i2 = 3;
        } else if (iY0 != 2) {
            i2 = 1;
            i = 0;
        }
        builder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(i2));
        builder.set(CaptureRequest.FLASH_MODE, Integer.valueOf(i));
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void a(boolean z) {
        getActivity().setRequestedOrientation(-1);
        if (this.i.q1() && this.i.h1() && (this.i.V1() < 0 || this.k == null)) {
            m();
            i();
            this.i.a(this.h, z);
            return;
        }
        if (!this.i.Q()) {
            this.h = null;
        }
        i();
        a(this.a, this.i.h0());
        if (!CameraUtil.a()) {
            this.c.setVisibility(0);
        }
        if (this.i.V1() > -1 && getActivity() != null) {
            this.i.a(this.h, z);
        }
        m();
    }
}
