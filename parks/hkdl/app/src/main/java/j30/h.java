package j30;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public final class h {
    private static final String TAG = "h";
    private k30.b ambientLightManager;
    private j30.a autoFocusManager;
    private Camera camera;
    private Camera.CameraInfo cameraInfo;
    private Context context;
    private String defaultParameters;
    private m displayConfiguration;
    private i30.k previewSize;
    private boolean previewing;
    private i30.k requestedPreviewSize;
    private i settings = new i();
    private int rotationDegrees = -1;
    private final a cameraPreviewCallback = new a();

    @Instrumented
    private final class a implements Camera.PreviewCallback {
        private p callback;
        private i30.k resolution;

        public a() {
        }

        public void a(p pVar) {
            this.callback = pVar;
        }

        public void b(i30.k kVar) {
            this.resolution = kVar;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            i30.k kVar = this.resolution;
            p pVar = this.callback;
            if (kVar == null || pVar == null) {
                LogInstrumentation.d(h.TAG, "Got preview callback, but no handler or resolution available");
                if (pVar != null) {
                    pVar.b(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                i30.l lVar = new i30.l(bArr, kVar.width, kVar.height, camera.getParameters().getPreviewFormat(), h.this.f());
                if (h.this.cameraInfo.facing == 1) {
                    lVar.e(true);
                }
                pVar.a(lVar);
            } catch (RuntimeException e) {
                LogInstrumentation.e(h.TAG, "Camera preview failed", e);
                pVar.b(e);
            }
        }
    }

    public h(Context context) {
        this.context = context;
    }

    private int c() {
        int iC = this.displayConfiguration.c();
        int i = 0;
        if (iC != 0) {
            if (iC == 1) {
                i = 90;
            } else if (iC == 2) {
                i = 180;
            } else if (iC == 3) {
                i = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.cameraInfo;
        int i2 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
        LogInstrumentation.i(TAG, "Camera Display Orientation: " + i2);
        return i2;
    }

    private Camera.Parameters g() {
        Camera.Parameters parameters = this.camera.getParameters();
        String str = this.defaultParameters;
        if (str == null) {
            this.defaultParameters = parameters.flatten();
            return parameters;
        }
        parameters.unflatten(str);
        return parameters;
    }

    private static List<i30.k> i(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new i30.k(previewSize.width, previewSize.height);
                arrayList.add(new i30.k(previewSize.width, previewSize.height));
                return arrayList;
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new i30.k(size.width, size.height));
            }
        }
        return arrayList;
    }

    private void n(int i) {
        this.camera.setDisplayOrientation(i);
    }

    private void p(boolean z) {
        Camera.Parameters parametersG = g();
        if (parametersG == null) {
            LogInstrumentation.w(TAG, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = TAG;
        LogInstrumentation.i(str, "Initial camera parameters: " + parametersG.flatten());
        if (z) {
            LogInstrumentation.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        c.g(parametersG, this.settings.a(), z);
        if (!z) {
            c.k(parametersG, false);
            if (this.settings.h()) {
                c.i(parametersG);
            }
            if (this.settings.e()) {
                c.c(parametersG);
            }
            if (this.settings.g()) {
                c.l(parametersG);
                c.h(parametersG);
                c.j(parametersG);
            }
        }
        List<i30.k> listI = i(parametersG);
        if (listI.size() == 0) {
            this.requestedPreviewSize = null;
        } else {
            i30.k kVarA = this.displayConfiguration.a(listI, j());
            this.requestedPreviewSize = kVarA;
            parametersG.setPreviewSize(kVarA.width, kVarA.height);
        }
        if (Build.DEVICE.equals("glass-1")) {
            c.e(parametersG);
        }
        LogInstrumentation.i(str, "Final camera parameters: " + parametersG.flatten());
        this.camera.setParameters(parametersG);
    }

    private void r() {
        try {
            int iC = c();
            this.rotationDegrees = iC;
            n(iC);
        } catch (Exception unused) {
            LogInstrumentation.w(TAG, "Failed to set rotation.");
        }
        try {
            p(false);
        } catch (Exception unused2) {
            try {
                p(true);
            } catch (Exception unused3) {
                LogInstrumentation.w(TAG, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.camera.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.previewSize = this.requestedPreviewSize;
        } else {
            this.previewSize = new i30.k(previewSize.width, previewSize.height);
        }
        this.cameraPreviewCallback.b(this.previewSize);
    }

    public void d() {
        Camera camera = this.camera;
        if (camera != null) {
            camera.release();
            this.camera = null;
        }
    }

    public void e() {
        if (this.camera == null) {
            throw new RuntimeException("Camera not open");
        }
        r();
    }

    public int f() {
        return this.rotationDegrees;
    }

    public i30.k h() {
        if (this.previewSize == null) {
            return null;
        }
        return j() ? this.previewSize.c() : this.previewSize;
    }

    public boolean j() {
        int i = this.rotationDegrees;
        if (i != -1) {
            return i % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    public boolean k() {
        String flashMode;
        Camera.Parameters parameters = this.camera.getParameters();
        return (parameters == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    public void l() {
        Camera cameraB = l30.a.b(this.settings.b());
        this.camera = cameraB;
        if (cameraB == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iA = l30.a.a(this.settings.b());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.cameraInfo = cameraInfo;
        Camera.getCameraInfo(iA, cameraInfo);
    }

    public void m(p pVar) {
        Camera camera = this.camera;
        if (camera == null || !this.previewing) {
            return;
        }
        this.cameraPreviewCallback.a(pVar);
        camera.setOneShotPreviewCallback(this.cameraPreviewCallback);
    }

    public void o(i iVar) {
        this.settings = iVar;
    }

    public void q(m mVar) {
        this.displayConfiguration = mVar;
    }

    public void s(j jVar) throws IOException {
        jVar.a(this.camera);
    }

    public void t(boolean z) {
        if (this.camera != null) {
            try {
                if (z != k()) {
                    j30.a aVar = this.autoFocusManager;
                    if (aVar != null) {
                        aVar.j();
                    }
                    Camera.Parameters parameters = this.camera.getParameters();
                    c.k(parameters, z);
                    if (this.settings.f()) {
                        c.d(parameters, z);
                    }
                    this.camera.setParameters(parameters);
                    j30.a aVar2 = this.autoFocusManager;
                    if (aVar2 != null) {
                        aVar2.i();
                    }
                }
            } catch (RuntimeException e) {
                LogInstrumentation.e(TAG, "Failed to set torch", e);
            }
        }
    }

    public void u() {
        Camera camera = this.camera;
        if (camera == null || this.previewing) {
            return;
        }
        camera.startPreview();
        this.previewing = true;
        this.autoFocusManager = new j30.a(this.camera, this.settings);
        k30.b bVar = new k30.b(this.context, this, this.settings);
        this.ambientLightManager = bVar;
        bVar.d();
    }

    public void v() {
        j30.a aVar = this.autoFocusManager;
        if (aVar != null) {
            aVar.j();
            this.autoFocusManager = null;
        }
        k30.b bVar = this.ambientLightManager;
        if (bVar != null) {
            bVar.e();
            this.ambientLightManager = null;
        }
        Camera camera = this.camera;
        if (camera == null || !this.previewing) {
            return;
        }
        camera.stopPreview();
        this.cameraPreviewCallback.a(null);
        this.previewing = false;
    }
}
