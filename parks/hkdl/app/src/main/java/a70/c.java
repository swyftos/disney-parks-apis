package a70;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.TextureView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.List;
import vd0.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
public final class c {
    private static final String TAG = "c";
    private a70.a autoFocusManager;
    private Camera camera;
    private final a70.b configManager;
    private Rect framingRect;
    private Rect framingRectInPreview;
    private Bundle prefs;
    private final e previewCallback;
    private boolean previewing;
    private int requestedCameraId = -1;
    private final c70.c scanAreaManager;

    private static class b {
        float x;
        float y;

        private b(float f, float f2) {
            this.x = f;
            this.y = f2;
        }
    }

    public c(c70.c cVar, Bundle bundle) {
        this.scanAreaManager = cVar;
        this.prefs = bundle;
        a70.b bVar = new a70.b(bundle);
        this.configManager = bVar;
        this.previewCallback = new e(bVar);
    }

    private b f() {
        Point pointE = this.configManager.e();
        Point pointF = this.configManager.f();
        if (pointE == null || pointF == null) {
            return null;
        }
        int iG = this.configManager.g();
        if (iG != 0) {
            if (iG != 1) {
                if (iG != 8) {
                    if (iG != 9) {
                        LogInstrumentation.e(TAG, "Unknown screen orientation. Defaulting to portrait.");
                        return new b(pointE.y / pointF.x, pointE.x / pointF.y);
                    }
                }
            }
            return new b(pointE.y / pointF.x, pointE.x / pointF.y);
        }
        return new b(pointE.x / pointF.x, pointE.y / pointF.y);
    }

    private byte[] k(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
            }
        }
        return bArr2;
    }

    private Rect l(Rect rect, int i, int i2) {
        int iHeight = rect.height();
        int iWidth = rect.width();
        int i3 = rect.top;
        int i4 = i - rect.right;
        return new Rect(i3, i4, iHeight + i3, iWidth + i4);
    }

    public n a(byte[] bArr, int i, int i2) {
        byte[] bArrK;
        int i3;
        int i4;
        Rect rectD = d();
        if (rectD == null) {
            return null;
        }
        int iG = this.configManager.g();
        if (iG == 0 || iG == 8) {
            bArrK = bArr;
            i3 = i;
            i4 = i2;
        } else if (this.scanAreaManager.b()) {
            bArrK = k(bArr, i, i2);
            i4 = i;
            i3 = i2;
        } else {
            rectD = l(rectD, i2, i);
            bArrK = bArr;
            i3 = i;
            i4 = i2;
        }
        return new n(bArrK, i3, i4, rectD.left, rectD.top, rectD.width(), rectD.height(), false);
    }

    public synchronized void b() {
        Camera camera = this.camera;
        if (camera != null) {
            camera.release();
            this.camera = null;
            this.framingRect = null;
            this.framingRectInPreview = null;
        }
    }

    public synchronized Rect c() {
        try {
            if (this.framingRect == null) {
                if (this.camera == null) {
                    return null;
                }
                this.framingRect = this.scanAreaManager.a(this.configManager.f());
            }
            return this.framingRect;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Rect d() {
        try {
            if (this.framingRectInPreview == null) {
                Rect rectC = c();
                if (rectC == null) {
                    return null;
                }
                Rect rect = new Rect(rectC);
                b bVarF = f();
                if (bVarF == null) {
                    return null;
                }
                float f = rect.left;
                float f2 = bVarF.x;
                rect.left = (int) (f * f2);
                rect.right = (int) (rect.right * f2);
                float f3 = rect.top;
                float f4 = bVarF.y;
                rect.top = (int) (f3 * f4);
                rect.bottom = (int) (rect.bottom * f4);
                this.framingRectInPreview = rect;
            }
            return this.framingRectInPreview;
        } catch (Throwable th) {
            throw th;
        }
    }

    public Matrix e(int i, int i2) {
        int i3;
        int i4;
        float f;
        float f2;
        Camera camera = this.camera;
        if (camera == null) {
            return null;
        }
        this.configManager.a(camera, i, i2);
        LogInstrumentation.i(TAG, String.format("adjustCameraResolution(w, h) = (%d, %d)", Integer.valueOf(i), Integer.valueOf(i2)));
        Camera.Size previewSize = this.camera.getParameters().getPreviewSize();
        int iG = this.configManager.g();
        if (iG == 1 || iG == 9) {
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

    public boolean g() {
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

    public synchronized boolean h() {
        return this.camera != null;
    }

    public synchronized void i(Context context, TextureView textureView, int i, int i2) throws IOException {
        try {
            Camera camera = this.camera;
            if (camera == null) {
                Pair<Camera, Integer> pairA = b70.a.a(this.requestedCameraId);
                Camera camera2 = (Camera) pairA.first;
                this.requestedCameraId = ((Integer) pairA.second).intValue();
                if (camera2 == null) {
                    throw new IOException();
                }
                this.camera = camera2;
                camera = camera2;
            }
            camera.setPreviewTexture(textureView.getSurfaceTexture());
            String strFlatten = null;
            try {
                this.configManager.o(context, camera, this.requestedCameraId);
                Camera.Parameters parameters = camera.getParameters();
                if (parameters != null) {
                    strFlatten = parameters.flatten();
                }
                this.configManager.m(camera, false);
            } catch (RuntimeException unused) {
                String str = TAG;
                LogInstrumentation.w(str, "Camera rejected parameters. Setting only minimal safe-mode parameters.");
                LogInstrumentation.i(str, "Resetting to saved camera params: " + strFlatten);
                if (strFlatten != null) {
                    try {
                        Camera.Parameters parameters2 = camera.getParameters();
                        parameters2.unflatten(strFlatten);
                        camera.setParameters(parameters2);
                        this.configManager.m(camera, true);
                    } catch (RuntimeException unused2) {
                        LogInstrumentation.w(TAG, "Camera rejected even safe-mode parameters! No configuration");
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void j(Handler handler, int i) {
        Camera camera = this.camera;
        if (camera != null && this.previewing) {
            this.previewCallback.a(handler, i);
            camera.setOneShotPreviewCallback(this.previewCallback);
        }
    }

    public synchronized void m(boolean z) {
        Camera camera;
        if (z != this.configManager.i(this.camera) && (camera = this.camera) != null) {
            this.configManager.n(camera, z);
        }
    }

    public synchronized void n() {
        Camera camera = this.camera;
        if (camera != null && !this.previewing) {
            camera.startPreview();
            this.previewing = true;
            this.autoFocusManager = new a70.a(this.camera, this.prefs);
        }
    }

    public synchronized void o() {
        try {
            a70.a aVar = this.autoFocusManager;
            if (aVar != null) {
                aVar.e();
                this.autoFocusManager = null;
            }
            Camera camera = this.camera;
            if (camera != null && this.previewing) {
                try {
                    camera.stopPreview();
                    this.previewCallback.a(null, 0);
                    this.previewing = false;
                } catch (Throwable th) {
                    this.previewCallback.a(null, 0);
                    this.previewing = false;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
