package xg0;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.os.Looper;
import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import com.microblink.blinkcard.hardware.camera.CameraType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class g6 implements q4 {
    public q1 b;
    public k2 c;
    public final n1 e;
    public n2 h;
    public eg0.a j;
    public p4 l;
    public j5 o;
    public final w4 s;
    public com.microblink.blinkcard.view.d u;
    public Camera a = null;
    public c3 d = null;
    public volatile boolean f = false;
    public e2 g = null;
    public eg0.a i = null;
    public Boolean k = null;
    public boolean m = false;
    public r5 n = null;
    public Camera.Size p = null;
    public CameraType q = null;
    public int r = 0;
    public final AtomicBoolean t = new AtomicBoolean(false);
    public Boolean v = null;
    public int w = -1;
    public boolean x = false;
    public volatile int y = 1;
    public final h4 z = new h4(this);
    public final f1 A = new f1(this);

    public g6(q1 q1Var, j5 j5Var, k2 k2Var, n2 n2Var) {
        this.b = null;
        this.c = null;
        this.h = null;
        this.o = null;
        this.b = q1Var;
        p4 p4VarC = p4.c();
        this.l = p4VarC;
        if (p4VarC.a == null) {
            throw new IllegalArgumentException("Provided device manager must have device lists loaded!");
        }
        this.c = k2Var;
        this.h = n2Var;
        this.o = j5Var;
        q1 q1Var2 = this.b;
        if (q1Var2 == null) {
            throw new NullPointerException("Camera manager requires accelerometer manager and camera strategy factory to be non-null");
        }
        if (k2Var == null) {
            throw new NullPointerException("Camera delegate can't be null.");
        }
        if (n2Var == null) {
            this.h = new n2();
        }
        q1Var2.b = new z4(this);
        this.j = n2Var.d;
        w4 w4Var = m6.INSTANCE.llIIlIlIIl;
        this.s = w4Var;
        this.e = new n1(p4VarC, w4Var, new u1(this));
    }

    public final void A(dg0.a aVar, boolean z) {
        if (this.a == null) {
            zg0.e.b(this, "Camera not yet initialized. Unable to change torch state!", new Object[0]);
            if (aVar != null) {
                aVar.a(false);
            }
        }
        r5 r5Var = this.n;
        if (r5Var != null && r5Var.g()) {
            r5Var.c();
        }
        try {
            n3 n3Var = new n3(this.a);
            if (!n3Var.h(z)) {
                new Exception("FLASH_MODE_OFF not supported");
            }
            this.a.setParameters(n3Var.a);
            j();
            if (aVar != null) {
                aVar.a(true);
            }
        } catch (RuntimeException unused) {
            if (aVar != null) {
                aVar.a(false);
            }
        }
    }

    public final void B(n1 n1Var) {
        Camera.Size sizeB = this.d.b(n1Var.d, n1Var.e, this.q);
        this.p = sizeB;
        if (sizeB == null) {
            throw new fg0.c("Camera preview size could not be chosen!");
        }
        zg0.e.g(this, "For surface size {}x{} and preset {}, selected preview size is {}x{}", Integer.valueOf(n1Var.d), Integer.valueOf(n1Var.e), this.h.a, Integer.valueOf(this.p.width), Integer.valueOf(this.p.height));
    }

    public final void C(m2 m2Var) {
        Camera camera = this.a;
        if (camera == null || this.m) {
            zg0.e.l(this, "Camera is released, cannot request another frame", new Object[0]);
            return;
        }
        byte[] bArr = m2Var.a;
        if (bArr != null) {
            camera.addCallbackBuffer(bArr);
        }
        r5 r5Var = this.n;
        if (r5Var != null) {
            r5Var.d();
        }
    }

    public final void D(n2 n2Var, Context context) {
        try {
            zg0.e.g(this, "Opening camera...", new Object[0]);
            Camera cameraW = w(n2Var.e);
            this.a = cameraW;
            c3 c3VarA = this.o.a(context, cameraW, n2Var);
            this.d = c3VarA;
            zg0.e.g(this, "Camera strategy: {}", c3VarA);
            zg0.e.g(this, "Camera sensor orientation is {}", Integer.valueOf(this.w));
            if (this.w == 0) {
                CameraType cameraType = this.q;
                if (cameraType == CameraType.CAMERA_BACKFACE) {
                    this.w = 90;
                } else if (cameraType == CameraType.CAMERA_FRONTFACE) {
                    this.w = 270;
                }
            }
            int i = this.r;
            if (i != 0) {
                zg0.e.g(this, "Rotating camera preview by {} degrees!", Integer.valueOf(i));
                b2.a(this.a, this.r, this.w, this.q == CameraType.CAMERA_FRONTFACE);
            }
            a();
        } catch (Throwable th) {
            Camera camera = this.a;
            if (camera != null) {
                camera.release();
                this.a = null;
            }
            if (this.t.get()) {
                return;
            }
            this.u.d(th);
        }
    }

    public final boolean E() {
        r5 r5Var = this.n;
        return r5Var != null && r5Var.b();
    }

    public final /* synthetic */ void F() {
        if (this.a == null || this.y == 2 || !this.f) {
            return;
        }
        this.y = 2;
        this.a.takePicture(null, null, this.z);
    }

    public final void a() {
        Camera camera;
        Boolean bool;
        if (this.f) {
            zg0.e.l(this, "Preview is already active", new Object[0]);
            return;
        }
        try {
            n1 n1Var = this.e;
            boolean z = true;
            try {
                if (n1Var.f != null || n1Var.g != null) {
                    if (n1Var.d > 0 && n1Var.e > 0 && !this.f && (camera = this.a) != null) {
                        n1Var.f(camera);
                        n3 n3Var = new n3(this.a);
                        if (this.p == null) {
                            B(n1Var);
                        }
                        com.microblink.blinkcard.view.d dVar = this.u;
                        Camera.Size size = this.p;
                        dVar.c(size.width, size.height);
                        zg0.e.a(this, "Resuming camera with preview size {}x{}", Integer.valueOf(this.p.width), Integer.valueOf(this.p.height));
                        Camera.Size size2 = this.p;
                        n3Var.a.setPreviewSize(size2.width, size2.height);
                        n3Var.f(this.l.e(this.h.f));
                        this.n = x(n3Var);
                        try {
                            zg0.e.k(this, "Setting following parameters to camera: {}", n3Var.a.flatten());
                            this.a.setParameters(n3Var.a);
                        } catch (RuntimeException e) {
                            zg0.e.c(this, e, "Setting camera parameters failed!", new Object[0]);
                            zg0.e.b(this, "Preview width: {} height: {}", Integer.valueOf(this.p.width), Integer.valueOf(this.p.height));
                        }
                        Camera.Size size3 = this.p;
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(n3Var.a.getPreviewFormat());
                        if (bitsPerPixel == -1) {
                            bitsPerPixel = 24;
                        }
                        int i = ((size3.width * size3.height) * bitsPerPixel) / 8;
                        this.a.setPreviewCallbackWithBuffer(this.A);
                        int i2 = p4.c == 1 ? 1 : 3;
                        Camera.Size size4 = this.p;
                        this.g = new e2(size4.width, size4.height, i, i2, this, this.h.i);
                        Camera1Frame[] camera1FrameArr = new Camera1Frame[i2];
                        for (int i3 = 0; i3 < i2; i3++) {
                            camera1FrameArr[i3] = (Camera1Frame) this.g.a.a();
                        }
                        for (int i4 = 0; i4 < i2; i4++) {
                            camera1FrameArr[i4].b();
                        }
                        r5 r5Var = this.n;
                        zg0.e.k(this, "Focus manager: {}", r5Var);
                        if (r5Var == null) {
                            throw new IllegalStateException("Method prepareCameraParametersAndFocusManager did not prepare focus manager!");
                        }
                        r5Var.k(this.a);
                        r5Var.f();
                        this.a.startPreview();
                        this.f = true;
                        if (this.a != null) {
                            n3 n3Var2 = new n3(this.a);
                            List<String> supportedFlashModes = n3Var2.a.getSupportedFlashModes();
                            if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
                                zg0.e.g(n3Var2, "Camera does not support torch!", new Object[0]);
                                bool = Boolean.FALSE;
                            } else {
                                zg0.e.g(n3Var2, "Camera supports torch!", new Object[0]);
                                bool = Boolean.TRUE;
                            }
                            this.v = bool;
                        }
                        int i5 = this.d.c;
                        if (i5 > 0) {
                            w4 w4Var = this.s;
                            Runnable runnable = new Runnable() { // from class: xg0.w5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.u();
                                }
                            };
                            long j = i5;
                            w4Var.e();
                            if (w4Var.e.get()) {
                                zg0.e.l(w4Var, "Processing queue {} is exiting, unable to post job to it", w4Var.d);
                            } else {
                                w4Var.a.postDelayed(runnable, j);
                            }
                        } else {
                            q1 q1Var = this.b;
                            if (q1Var != null) {
                                q1Var.a();
                            }
                        }
                        this.u.b();
                        return;
                    }
                }
                zg0.e.a(this, "Camera still hasn't got surface or preview already active or camera is null (due to error). Cannot start preview!", new Object[0]);
                n1 n1Var2 = this.e;
                if ((n1Var2.f == null && n1Var2.g == null) || n1Var2.d <= 0 || n1Var2.e <= 0) {
                    z = false;
                }
                zg0.e.a(this, "surface sane: {}; previewActive: {}, camera: {}", Boolean.valueOf(z), Boolean.valueOf(this.f), this.a);
            } catch (Throwable th) {
                th = th;
                if (this.t.get()) {
                    return;
                }
                this.u.d(th);
                this.f = false;
                this.a.release();
                this.a = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void b(float f) {
        if (this.a != null) {
            try {
                this.a.setParameters(new n3(this.a).f(this.l.e(f)).a);
            } catch (RuntimeException unused) {
                zg0.e.b(this, "Failed to set zoom level to {}", Float.valueOf(f));
            }
        }
    }

    @Override // xg0.q4
    public final int c() {
        return this.w;
    }

    @Override // xg0.q4
    public final b5 d() {
        return this.e;
    }

    @Override // xg0.q4
    public final void dispose() {
        if (this.t.compareAndSet(false, true)) {
            this.s.b(new Runnable() { // from class: xg0.d6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.t();
                }
            });
        }
    }

    @Override // xg0.q4
    public final boolean e() {
        return this.w == 270;
    }

    @Override // xg0.q4
    public final void f() {
        this.s.b(new Runnable() { // from class: xg0.f6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.F();
            }
        });
    }

    public final void finalize() throws Throwable {
        dispose();
        super.finalize();
    }

    @Override // xg0.q4
    public final Boolean g() {
        return this.k;
    }

    @Override // xg0.q4
    public final void h(final Rect[] rectArr) {
        p4 p4Var = this.l;
        u5 u5VarA = p4Var.a();
        if (u5VarA == null ? false : p4Var.h(u5VarA.k)) {
            zg0.e.b(this, "Setting metering areas not supported on this device", new Object[0]);
            return;
        }
        w4 w4Var = this.s;
        if (w4Var == null || this.n == null) {
            return;
        }
        w4Var.b(new Runnable() { // from class: xg0.z5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(rectArr);
            }
        });
    }

    @Override // xg0.q4
    public final CameraType i() {
        return this.q;
    }

    @Override // xg0.q4
    public final void j() {
        r5 r5Var = this.n;
        if (r5Var == null || r5Var.g()) {
            return;
        }
        this.s.b(new Runnable() { // from class: xg0.x5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s();
            }
        });
    }

    @Override // xg0.q4
    public final void k(eg0.a aVar) {
        this.i = aVar;
    }

    @Override // xg0.q4
    public final void l() {
        if (!this.x) {
            zg0.e.g(this, "Stop preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.x = false;
        zg0.e.g(this, "Camera1Manager.stopPreview", new Object[0]);
        this.m = true;
        this.s.b(new Runnable() { // from class: xg0.b6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v();
            }
        });
    }

    @Override // xg0.q4
    public final boolean m() {
        Boolean bool = this.v;
        if (bool != null) {
            return bool.booleanValue();
        }
        zg0.e.b(this, "Camera not yet initialized. Unable to determine if torch is supported!", new Object[0]);
        return false;
    }

    @Override // xg0.q4
    public final void n(final Context context, final n2 n2Var, com.microblink.blinkcard.view.d dVar) {
        if (this.x) {
            zg0.e.g(this, "Start preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        zg0.e.g(this, "Camera1Manager.startPreview", new Object[0]);
        this.x = true;
        this.u = dVar;
        this.h = n2Var;
        this.s.b(new Runnable() { // from class: xg0.v5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D(n2Var, context);
            }
        });
    }

    @Override // xg0.q4
    public final void o(final float f) {
        this.s.b(new Runnable() { // from class: xg0.a6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(f);
            }
        });
    }

    @Override // xg0.q4
    public final void p(final boolean z, final dg0.a aVar) {
        if (m()) {
            this.s.b(new Runnable() { // from class: xg0.e6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.A(aVar, z);
                }
            });
            return;
        }
        zg0.e.b(this, "Camera does not support torch! Cannot change torch state!", new Object[0]);
        if (aVar != null) {
            aVar.a(false);
        }
    }

    public final void q(final int i) {
        this.r = i;
        if (this.f) {
            this.s.b(new Runnable() { // from class: xg0.c6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.y(i);
                }
            });
        }
    }

    public final /* synthetic */ void r(Rect[] rectArr) {
        r5 r5Var = this.n;
        if (r5Var != null) {
            r5Var.h(rectArr);
        }
    }

    public final /* synthetic */ void s() {
        zg0.e.a(this, "Triggering autofocus", new Object[0]);
        r5 r5Var = this.n;
        if (r5Var == null || r5Var.g()) {
            return;
        }
        r5Var.l(true);
    }

    public final void t() {
        e2 e2Var = this.g;
        if (e2Var != null) {
            b1 b1Var = e2Var.a;
            HashMap map = b1Var.e;
            if (map != null) {
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    ((Camera1Frame) b1Var.e.get((byte[]) it.next())).i();
                }
                b1Var.e.clear();
            }
            b1Var.e = null;
            e2Var.a = null;
        }
        this.g = null;
        r5 r5Var = this.n;
        if (r5Var != null) {
            r5Var.dispose();
        }
        this.n = null;
        this.b = null;
        this.h = null;
        this.c = null;
        this.o = null;
        this.i = null;
        this.p = null;
        this.q = null;
        this.l = null;
        this.u = null;
        this.j = null;
    }

    public final /* synthetic */ void u() {
        q1 q1Var = this.b;
        if (q1Var != null) {
            q1Var.a();
        }
    }

    public final void v() {
        r5 r5Var = this.n;
        if (r5Var != null) {
            zg0.e.g(this, "Pausing focus manager", new Object[0]);
            r5Var.e();
        }
        q1 q1Var = this.b;
        if (q1Var != null) {
            zg0.e.g(this, "Pausing accelerometer", new Object[0]);
            zg0.e.k(q1Var, "Unregistering accelerometer sensor listener {}", q1Var);
            Timer timer = q1Var.h;
            if (timer != null) {
                timer.cancel();
                q1Var.h = null;
            }
            q1Var.e.unregisterListener(q1Var);
        }
        Camera camera = this.a;
        if (camera != null) {
            camera.setPreviewCallbackWithBuffer(null);
            zg0.e.g(this, "Stopping camera preview", new Object[0]);
            this.f = false;
            this.a.stopPreview();
            if (!this.t.get()) {
                this.u.a();
            }
            zg0.e.g(this, "Releasing camera", new Object[0]);
            this.a.release();
            zg0.e.g(this, "Camera released", new Object[0]);
            this.a = null;
            this.v = null;
            this.k = null;
        }
        this.d = null;
        this.m = false;
    }

    public final Camera w(CameraType cameraType) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        boolean z = false;
        boolean z2 = false;
        for (int i5 = 0; i5 < numberOfCameras; i5++) {
            Camera.getCameraInfo(i5, cameraInfo);
            int i6 = cameraInfo.facing;
            if (i6 == 1) {
                if (i2 == -1) {
                    i4 = cameraInfo.orientation;
                    zg0.e.g(this, "Front facing orientation: {}", Integer.valueOf(i4));
                    Camera cameraOpen = Camera.open(i5);
                    boolean zContains = new n3(cameraOpen).a.getSupportedFocusModes().contains("auto");
                    cameraOpen.release();
                    z = zContains;
                    i2 = i5;
                } else if (z) {
                    zg0.e.l(this, "Handling multiple front cameras with autofocus currently not supported! Will use the first found '{}'", Integer.valueOf(i2));
                } else {
                    Camera cameraOpen2 = Camera.open(i5);
                    boolean zContains2 = new n3(cameraOpen2).a.getSupportedFocusModes().contains("auto");
                    cameraOpen2.release();
                    if (zContains2) {
                        i4 = cameraInfo.orientation;
                        zg0.e.g(this, "Front facing orientation: {}", Integer.valueOf(i4));
                        i2 = i5;
                        z = true;
                    }
                }
            } else if (i6 == 0) {
                if (i == -1) {
                    i3 = cameraInfo.orientation;
                    zg0.e.g(this, "Back facing orientation: {}", Integer.valueOf(i3));
                    Camera cameraOpen3 = Camera.open(i5);
                    boolean zContains3 = new n3(cameraOpen3).a.getSupportedFocusModes().contains("auto");
                    cameraOpen3.release();
                    z2 = zContains3;
                    i = i5;
                } else if (z2) {
                    zg0.e.l(this, "Handling multiple back cameras with autofocus currently not supported. Will use the first found '{}'", Integer.valueOf(i));
                } else {
                    Camera cameraOpen4 = Camera.open(i5);
                    boolean zContains4 = new n3(cameraOpen4).a.getSupportedFocusModes().contains("auto");
                    cameraOpen4.release();
                    if (zContains4) {
                        i3 = cameraInfo.orientation;
                        i = i5;
                        z2 = true;
                    }
                }
            }
        }
        CameraType cameraType2 = CameraType.CAMERA_BACKFACE;
        if (cameraType == cameraType2) {
            if (i <= -1) {
                throw new RuntimeException("Device does not have back facing camera!");
            }
            this.q = cameraType2;
            this.w = i3;
            return Camera.open(i);
        }
        CameraType cameraType3 = CameraType.CAMERA_FRONTFACE;
        if (cameraType == cameraType3) {
            if (i2 <= -1) {
                throw new RuntimeException("Device does not have front facing camera!");
            }
            this.q = cameraType3;
            this.w = i4;
            return Camera.open(i2);
        }
        if (i > -1) {
            this.q = cameraType2;
            this.w = i3;
            return Camera.open(i);
        }
        if (i2 <= -1) {
            throw new RuntimeException("Device does not have cameras!");
        }
        this.q = cameraType3;
        this.w = i4;
        return Camera.open(i2);
    }

    public final r5 x(n3 n3Var) {
        String strE;
        r5 f3Var;
        n2 n2Var = this.h;
        boolean z = n2Var.b;
        if (z && n2Var.f == 0.0f) {
            n2Var.f = 0.2f;
        }
        if (z) {
            zg0.e.g(this, "Optimizing camera parameters for near scanning", new Object[0]);
            strE = n3Var.e(n3.b);
        } else {
            strE = n3Var.e(n3.c);
        }
        p4 p4Var = this.l;
        n2 n2Var2 = this.h;
        k2 k2Var = this.c;
        strE.getClass();
        switch (strE) {
            case "auto":
                zg0.e.k(null, "Activated autofocus", new Object[0]);
                f3Var = new f3(k2Var, p4Var);
                break;
            case "macro":
                zg0.e.k(null, "Activated macro focus mode", new Object[0]);
                f3Var = new f3(k2Var, p4Var);
                break;
            case "continuous-picture":
                zg0.e.a(null, "Activated continous picture autofocus", new Object[0]);
                f3Var = new q0(k2Var, p4Var, z);
                break;
            default:
                zg0.e.b(null, "Autofocus not supported", new Object[0]);
                if (n2Var2.c) {
                    throw new fg0.a("Autofocus is required, but not supported on this camera");
                }
                f3Var = new t4();
                break;
                break;
        }
        this.k = Boolean.valueOf(f3Var.a());
        n3Var.h(false);
        String str = n3Var.a.get("phase-af-values");
        zg0.e.g(n3Var, "Supported Phase AutoFocus modes: {}", str);
        if (str != null) {
            for (String str2 : str.split(",")) {
                if ("on".equals(str2)) {
                    zg0.e.g(n3Var, "Activating Phase Autofocus!", new Object[0]);
                    n3Var.a.set("phase-af", "on");
                }
            }
        }
        n3Var.a();
        n3Var.g();
        n3Var.b();
        int i = p4.c;
        String str3 = Build.MODEL;
        if ("Nexus 4".equals(str3)) {
            n3Var.d();
        } else if (str3.contains("Glass")) {
            n3Var.c();
        } else {
            n3Var.a.setPreviewFrameRate(30);
        }
        zg0.e.k(this, "Final parameters: {}", n3Var.a.flatten());
        return f3Var;
    }

    public final /* synthetic */ void y(int i) {
        r5 r5Var = this.n;
        if (r5Var.g()) {
            r5Var.c();
        }
        zg0.e.g(this, "Rotating camera preview by {} degrees!", Integer.valueOf(i));
        b2.a(this.a, i, this.w, this.q == CameraType.CAMERA_FRONTFACE);
        this.r = i;
    }

    public final void z(final Camera1Frame camera1Frame) {
        Runnable runnable = new Runnable() { // from class: xg0.y5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.C(camera1Frame);
            }
        };
        if (this.s != null) {
            Looper looperMyLooper = Looper.myLooper();
            w4 w4Var = this.s;
            w4Var.e();
            if (looperMyLooper == w4Var.a.getLooper()) {
                runnable.run();
            } else {
                this.s.b(runnable);
            }
        }
    }
}
