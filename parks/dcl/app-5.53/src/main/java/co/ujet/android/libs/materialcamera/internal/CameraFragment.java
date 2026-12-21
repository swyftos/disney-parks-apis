package co.ujet.android.libs.materialcamera.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.libs.materialcamera.ICallback;
import co.ujet.android.libs.materialcamera.util.CameraUtil;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.libs.materialcamera.util.ImageUtil;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@TargetApi(16)
@Instrumented
public class CameraFragment extends BaseCameraFragment implements View.OnClickListener {
    public CameraPreview q;
    public RelativeLayout r;
    public Camera.Size s;
    public Camera t;
    public Point u;
    public int v;
    public boolean w;

    public static class CompareSizesByArea implements Comparator<Camera.Size> {
        @Override // java.util.Comparator
        public final int compare(Camera.Size size, Camera.Size size2) {
            Camera.Size size3 = size;
            Camera.Size size4 = size2;
            return Long.signum((((long) size3.width) * ((long) size3.height)) - (((long) size4.width) * ((long) size4.height)));
        }
    }

    public static Camera.Size a(List list, int i, int i2, Camera.Size size) {
        ArrayList arrayList = new ArrayList();
        int i3 = size.width;
        int i4 = size.height;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Camera.Size size2 = (Camera.Size) it.next();
            int i5 = size2.height;
            if (i5 == (i * i4) / i3 && size2.width >= i && i5 >= i2) {
                arrayList.add(size2);
            }
        }
        if (arrayList.size() > 0) {
            return (Camera.Size) Collections.min(arrayList, new CompareSizesByArea());
        }
        LogInstrumentation.d(CameraFragment.class.getSimpleName(), "Couldn't find any suitable preview size");
        return size;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void b() {
        c();
        i();
        m();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void c() {
        try {
            Camera camera = this.t;
            if (camera != null) {
                try {
                    camera.lock();
                } catch (Throwable unused) {
                }
                this.t.release();
                this.t = null;
            }
        } catch (IllegalStateException e) {
            a(new Exception("Illegal state while trying to close camera.", e));
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final boolean e() {
        return this.t != null;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void g() {
        String str;
        int iY0 = this.i.y0();
        if (iY0 == 0) {
            str = "off";
        } else if (iY0 != 1) {
            str = iY0 != 2 ? null : PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE;
        } else {
            str = "on";
        }
        if (str != null) {
            Camera.Parameters parameters = this.t.getParameters();
            parameters.setFlashMode(str);
            this.t.setParameters(parameters);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e6 A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0151 A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x016d A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0176 A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x0184  */
    /* JADX WARN: Code duplicated, block: B:88:0x019b A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c1 A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01c9 A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01fd A[Catch: RuntimeException -> 0x0024, IllegalStateException -> 0x0027, TryCatch #2 {IllegalStateException -> 0x0027, RuntimeException -> 0x0024, blocks: (B:7:0x000e, B:9:0x0017, B:15:0x002b, B:17:0x0033, B:39:0x0088, B:42:0x0091, B:44:0x009d, B:46:0x00a5, B:48:0x00b3, B:49:0x00be, B:67:0x0131, B:72:0x014d, B:74:0x0151, B:75:0x0158, B:77:0x016d, B:78:0x0173, B:80:0x017d, B:84:0x0185, B:86:0x0195, B:89:0x019f, B:91:0x01c1, B:93:0x01d3, B:95:0x01fd, B:96:0x0203, B:92:0x01c9, B:88:0x019b, B:79:0x0176, B:50:0x00c2, B:52:0x00d5, B:54:0x00e3, B:61:0x010b, B:55:0x00e6, B:68:0x0135, B:56:0x00e9, B:58:0x00f1, B:60:0x00ff, B:62:0x010f, B:64:0x0122, B:69:0x0139, B:71:0x014a, B:70:0x0142, B:22:0x0047, B:24:0x004d, B:31:0x0060, B:34:0x006e, B:38:0x0085, B:37:0x007c), top: B:102:0x000e }] */
    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void h() {
        Exception exc;
        ImageButton imageButton;
        int iM0;
        Object objI1;
        int iIntValue;
        Camera.Parameters parameters;
        List<Camera.Size> supportedVideoSizes;
        Camera.Size sizeA;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            int iIntValue2 = this.i.M() != null ? ((Integer) this.i.M()).intValue() : -1;
            int iIntValue3 = this.i.i1() != null ? ((Integer) this.i.i1()).intValue() : -1;
            int i = 0;
            if (iIntValue2 == -1 || iIntValue3 == -1) {
                int numberOfCameras = Camera.getNumberOfCameras();
                if (numberOfCameras == 0) {
                    a(new Exception("No cameras are available on this device."));
                    return;
                }
                for (int i2 = 0; i2 < numberOfCameras && (iIntValue3 == -1 || iIntValue2 == -1); i2++) {
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i2, cameraInfo);
                    int i3 = cameraInfo.facing;
                    if (i3 == 1 && iIntValue3 == -1) {
                        this.i.b(Integer.valueOf(i2));
                    } else if (i3 == 0 && iIntValue2 == -1) {
                        this.i.a(Integer.valueOf(i2));
                    }
                }
            }
            int iD = d();
            if (iD != 1) {
                if (iD == 2) {
                    imageButton = this.c;
                    iM0 = this.i.d1();
                } else if (getArguments().getBoolean("default_to_front_facing", false)) {
                    if (this.i.i1() == null || ((Integer) this.i.i1()).intValue() == -1) {
                        a(this.c, this.i.d1());
                        if (this.i.M() == null || ((Integer) this.i.M()).intValue() == -1) {
                            this.i.k(0);
                        } else {
                            this.i.k(2);
                        }
                    } else {
                        a(this.c, this.i.m0());
                        this.i.k(1);
                    }
                } else if (this.i.M() == null || ((Integer) this.i.M()).intValue() == -1) {
                    a(this.c, this.i.m0());
                    if (this.i.i1() == null || ((Integer) this.i.i1()).intValue() == -1) {
                        this.i.k(0);
                    } else {
                        this.i.k(1);
                    }
                } else {
                    a(this.c, this.i.d1());
                    this.i.k(2);
                }
                if (this.u == null) {
                    this.u = new Point();
                }
                activity.getWindowManager().getDefaultDisplay().getSize(this.u);
                if (this.i.d2() == 2) {
                    objI1 = this.i.M();
                } else {
                    objI1 = this.i.i1();
                }
                iIntValue = ((Integer) objI1).intValue();
                if (iIntValue == -1) {
                    i = iIntValue;
                }
                Camera cameraOpen = Camera.open(i);
                this.t = cameraOpen;
                parameters = cameraOpen.getParameters();
                supportedVideoSizes = parameters.getSupportedVideoSizes();
                if (supportedVideoSizes != null || supportedVideoSizes.size() == 0) {
                    supportedVideoSizes = parameters.getSupportedPreviewSizes();
                }
                this.s = a((BaseCaptureActivity) activity, supportedVideoSizes);
                List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
                Point point = this.u;
                sizeA = a(supportedPreviewSizes, point.x, point.y, this.s);
                if (Build.DEVICE.startsWith("d2")) {
                    parameters.setPreviewSize(640, 480);
                } else {
                    parameters.setPreviewSize(sizeA.width, sizeA.height);
                    parameters.setRecordingHint(true);
                }
                Camera.Size sizeA2 = a(parameters.getSupportedPictureSizes());
                parameters.setPictureSize(sizeA2.width, sizeA2.height);
                a(parameters);
                this.t.setParameters(parameters);
                this.i.a(CameraUtil.a(getActivity(), parameters));
                if (d() != 1) {
                    j();
                    g();
                }
                o();
                this.k = new MediaRecorder();
                f();
                this.b.setEnabled(true);
            }
            imageButton = this.c;
            iM0 = this.i.m0();
            a(imageButton, iM0);
            if (this.u == null) {
                this.u = new Point();
            }
            activity.getWindowManager().getDefaultDisplay().getSize(this.u);
            if (this.i.d2() == 2) {
                objI1 = this.i.M();
            } else {
                objI1 = this.i.i1();
            }
            iIntValue = ((Integer) objI1).intValue();
            if (iIntValue == -1) {
                i = iIntValue;
            }
            Camera cameraOpen2 = Camera.open(i);
            this.t = cameraOpen2;
            parameters = cameraOpen2.getParameters();
            supportedVideoSizes = parameters.getSupportedVideoSizes();
            if (supportedVideoSizes != null) {
                supportedVideoSizes = parameters.getSupportedPreviewSizes();
            } else {
                supportedVideoSizes = parameters.getSupportedPreviewSizes();
            }
            this.s = a((BaseCaptureActivity) activity, supportedVideoSizes);
            List<Camera.Size> supportedPreviewSizes2 = parameters.getSupportedPreviewSizes();
            Point point2 = this.u;
            sizeA = a(supportedPreviewSizes2, point2.x, point2.y, this.s);
            if (Build.DEVICE.startsWith("d2")) {
                parameters.setPreviewSize(640, 480);
            } else {
                parameters.setPreviewSize(sizeA.width, sizeA.height);
                parameters.setRecordingHint(true);
            }
            Camera.Size sizeA3 = a(parameters.getSupportedPictureSizes());
            parameters.setPictureSize(sizeA3.width, sizeA3.height);
            a(parameters);
            this.t.setParameters(parameters);
            this.i.a(CameraUtil.a(getActivity(), parameters));
            if (d() != 1) {
                j();
                g();
            }
            o();
            this.k = new MediaRecorder();
            f();
            this.b.setEnabled(true);
        } catch (IllegalStateException e) {
            exc = new Exception("Cannot access the camera.", e);
            a(exc);
        } catch (RuntimeException e2) {
            exc = new Exception("Cannot access the camera, you may need to restart your device.", e2);
            a(exc);
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final boolean l() {
        Exception exc;
        super.l();
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                BaseCaptureInterface baseCaptureInterface = (BaseCaptureInterface) activity;
                a(this.t.getParameters());
                this.k = new MediaRecorder();
                this.t.stopPreview();
                this.t.unlock();
                this.k.setCamera(this.t);
                boolean zZ0 = this.i.Z0();
                boolean z = ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") == 0;
                if (z && !zZ0) {
                    this.k.setAudioSource(0);
                } else if (!zZ0) {
                    Toast.makeText((Context) getActivity(), R.string.ujet_mcam_no_audio_access, 1).show();
                }
                this.k.setVideoSource(0);
                CamcorderProfile camcorderProfile = CamcorderProfile.get(((Integer) (this.i.d2() == 2 ? this.i.M() : this.i.i1())).intValue(), this.i.d0());
                this.k.setOutputFormat(camcorderProfile.fileFormat);
                this.k.setVideoFrameRate(this.i.g(camcorderProfile.videoFrameRate));
                MediaRecorder mediaRecorder = this.k;
                Camera.Size size = this.s;
                mediaRecorder.setVideoSize(size.width, size.height);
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
                    this.k.setOnInfoListener(new MediaRecorder.OnInfoListener() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.3
                        @Override // android.media.MediaRecorder.OnInfoListener
                        public final void onInfo(MediaRecorder mediaRecorder2, int i, int i2) {
                            if (i == 801) {
                                Toast.makeText((Context) CameraFragment.this.getActivity(), R.string.ujet_mcam_file_size_limit_reached, 0).show();
                                CameraFragment.this.a(false);
                            }
                        }
                    });
                }
                this.k.setOrientationHint(this.v);
                this.k.setPreviewDisplay(this.q.getHolder().getSurface());
                this.k.setOnErrorListener(new MediaRecorder.OnErrorListener() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.4
                    @Override // android.media.MediaRecorder.OnErrorListener
                    public final void onError(MediaRecorder mediaRecorder2, int i, int i2) {
                        Locale locale = Locale.US;
                        CameraFragment.this.a(new Exception("Occurred an unexpected error on MediaRecorder what: " + i + ", extra: " + i2));
                    }
                });
                try {
                    this.k.prepare();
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
                        this.a.postDelayed(new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.5
                            @Override // java.lang.Runnable
                            public final void run() {
                                CameraFragment.this.a.setEnabled(true);
                            }
                        }, 200L);
                        return true;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        this.i.a(-1L);
                        a(false);
                        a(new Exception("Failed to start recording: " + th.getMessage(), th));
                    }
                } catch (Throwable th2) {
                    a(new Exception("Failed to prepare the media recorder: " + th2.getMessage(), th2));
                }
            }
        } catch (Throwable th3) {
            try {
                this.t.lock();
                th3.printStackTrace();
                exc = new Exception("Failed to begin recording: " + th3.getMessage(), th3);
            } catch (IllegalStateException e) {
                exc = new Exception("Failed to re-lock camera: " + e.getMessage(), e);
            }
            a(exc);
        }
        return false;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void n() {
        try {
            try {
                this.t.takePicture(new Camera.ShutterCallback() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.7
                    @Override // android.hardware.Camera.ShutterCallback
                    public final void onShutter() {
                    }
                }, new Camera.PictureCallback() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.8
                    @Override // android.hardware.Camera.PictureCallback
                    public final void onPictureTaken(byte[] bArr, Camera camera) {
                    }
                }, new Camera.PictureCallback() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.9
                    @Override // android.hardware.Camera.PictureCallback
                    public final void onPictureTaken(final byte[] bArr, Camera camera) {
                        CameraFragment cameraFragment = CameraFragment.this;
                        FragmentActivity activity = cameraFragment.getActivity();
                        String string = cameraFragment.getArguments().getString("save_dir");
                        if (string == null) {
                            string = activity.getCacheDir().getAbsolutePath();
                        }
                        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
                        File file = new File(string);
                        file.mkdirs();
                        final File file2 = new File(file, "IMG_" + str + ".jpg");
                        ImageUtil.a(bArr, file2, new ICallback() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.9.1
                            @Override // co.ujet.android.libs.materialcamera.ICallback
                            public final void a(Exception exc) {
                                if (exc != null) {
                                    CameraFragment.this.a(exc);
                                    return;
                                }
                                LogInstrumentation.d("CameraFragment", "Picture saved to disk - jpeg, size: " + bArr.length);
                                CameraFragment.this.h = Uri.fromFile(file2);
                                CameraFragment cameraFragment2 = CameraFragment.this;
                                cameraFragment2.i.a(cameraFragment2.h);
                                CameraFragment.this.b.setEnabled(true);
                            }
                        });
                    }
                });
                this.b.setEnabled(false);
            } catch (RuntimeException e) {
                e.printStackTrace();
                this.b.setEnabled(true);
            }
        } catch (Throwable th) {
            this.b.setEnabled(true);
            throw th;
        }
    }

    public final void o() {
        CameraPreview cameraPreview;
        int iV0;
        int iQ1;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (this.u == null) {
            this.u = new Point();
        }
        activity.getWindowManager().getDefaultDisplay().getSize(this.u);
        this.q = new CameraPreview(getActivity(), this.t);
        if (this.r.getChildCount() > 0 && (this.r.getChildAt(0) instanceof CameraPreview)) {
            this.r.removeViewAt(0);
        }
        this.r.addView(this.q, 0);
        if (Degrees.a(Degrees.a((Context) getActivity()))) {
            cameraPreview = this.q;
            iV0 = (int) (this.i.Q1() * this.i.v0());
            iQ1 = this.i.v0();
            cameraPreview.getClass();
            if (iV0 < 0 || iQ1 < 0) {
                throw new IllegalArgumentException("Size cannot be negative.");
            }
        } else {
            cameraPreview = this.q;
            iV0 = this.i.v0();
            iQ1 = (int) (this.i.Q1() * this.i.v0());
            cameraPreview.getClass();
            if (iV0 < 0 || iQ1 < 0) {
                throw new IllegalArgumentException("Size cannot be negative.");
            }
        }
        cameraPreview.c = iV0;
        cameraPreview.d = iQ1;
        cameraPreview.requestLayout();
        ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).addRule(13);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.rootFrame) {
            super.onClick(view);
            return;
        }
        Camera camera = this.t;
        if (camera == null || this.w) {
            return;
        }
        try {
            this.w = true;
            camera.cancelAutoFocus();
            this.t.autoFocus(new Camera.AutoFocusCallback() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.1
                @Override // android.hardware.Camera.AutoFocusCallback
                public final void onAutoFocus(boolean z, Camera camera2) {
                    CameraFragment cameraFragment = CameraFragment.this;
                    cameraFragment.w = false;
                    if (z) {
                        return;
                    }
                    Toast.makeText((Context) cameraFragment.getActivity(), (CharSequence) "Unable to auto-focus!", 0).show();
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            this.q.getHolder().getSurface().release();
        } catch (Throwable unused) {
        }
        this.r = null;
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void onPause() {
        Camera camera = this.t;
        if (camera != null) {
            camera.lock();
        }
        super.onPause();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void onResume() {
        super.onResume();
        h();
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.rootFrame);
        this.r = relativeLayout;
        relativeLayout.setOnClickListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Camera.Size a(BaseCaptureActivity baseCaptureActivity, List list) {
        Iterator it = list.iterator();
        Camera.Size size = null;
        while (it.hasNext()) {
            Camera.Size size2 = (Camera.Size) it.next();
            if (size2.height <= baseCaptureActivity.getIntent().getIntExtra("video_preferred_height", 720)) {
                if (size2.width == baseCaptureActivity.getIntent().getFloatExtra("video_preferred_aspect", 1.3333334f) * size2.height) {
                    return size2;
                }
                if (baseCaptureActivity.getIntent().getIntExtra("video_preferred_height", 720) >= size2.height) {
                    size = size2;
                }
            }
        }
        if (size != null) {
            return size;
        }
        LogInstrumentation.d(CameraFragment.class.getSimpleName(), "Couldn't find any suitable video size");
        return (Camera.Size) list.get(list.size() - 1);
    }

    public static Camera.Size a(List list) {
        Collections.sort(list, new Comparator<Camera.Size>() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.2
            @Override // java.util.Comparator
            public final int compare(Camera.Size size, Camera.Size size2) {
                Camera.Size size3 = size;
                Camera.Size size4 = size2;
                return size3.height * size3.width > size4.height * size4.width ? -1 : 1;
            }
        });
        Camera.Size size = (Camera.Size) list.get(0);
        LogInstrumentation.d("CameraFragment", "Using resolution: " + size.width + "x" + size.height);
        return size;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    public final void a(Camera.Parameters parameters) {
        int i;
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(((Integer) (this.i.d2() == 2 ? this.i.M() : this.i.i1())).intValue(), cameraInfo);
        int iA = Degrees.a((Context) getActivity());
        int i2 = 0;
        this.v = Degrees.a(cameraInfo.orientation, iA, cameraInfo.facing == 1);
        LogInstrumentation.d("CameraFragment", String.format("Orientations: Sensor = %d˚, Device = %d˚, Display = %d˚", Integer.valueOf(cameraInfo.orientation), Integer.valueOf(iA), Integer.valueOf(this.v)));
        if (CameraUtil.a()) {
            i = 0;
        } else {
            i = this.v;
            if (Degrees.b(iA) && d() == 1) {
                int i3 = this.v;
                if (i3 == 0) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                } else if (i3 == 90) {
                    i2 = i;
                    i = 270;
                } else if (i3 != 270) {
                    i2 = i3 == 360 ? 180 : 0;
                    int i5 = i2;
                    i2 = i;
                    i = i5;
                } else {
                    i2 = i;
                    i = 90;
                }
            } else {
                i2 = i;
            }
        }
        parameters.setRotation(i2);
        this.t.setDisplayOrientation(i);
    }

    @Override // co.ujet.android.libs.materialcamera.internal.BaseCameraFragment
    public final void a(final boolean z) {
        getActivity().setRequestedOrientation(-1);
        if (this.i.q1() && this.i.h1() && (this.i.V1() < 0 || this.k == null)) {
            m();
            Camera camera = this.t;
            if (camera != null) {
                try {
                    camera.lock();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            i();
            c();
            this.c.postDelayed(new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.CameraFragment.6
                @Override // java.lang.Runnable
                public final void run() {
                    CameraFragment cameraFragment = CameraFragment.this;
                    cameraFragment.i.a(cameraFragment.h, z);
                }
            }, 100L);
            return;
        }
        Camera camera2 = this.t;
        if (camera2 != null) {
            camera2.lock();
        }
        i();
        c();
        if (!this.i.Q()) {
            this.h = null;
        }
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
