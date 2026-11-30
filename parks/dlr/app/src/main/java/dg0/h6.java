package dg0;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.os.Looper;
import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public final class h6 implements r4 {
    public q1 b;
    public l2 c;
    public final n1 e;
    public o2 h;
    public kf0.a j;
    public q4 l;
    public k5 o;
    public final x4 s;
    public com.microblink.blinkcard.view.d u;
    public Camera a = null;
    public d3 d = null;
    public volatile boolean f = false;
    public f2 g = null;
    public kf0.a i = null;
    public Boolean k = null;
    public boolean m = false;
    public s5 n = null;
    public Camera.Size p = null;
    public CameraType q = null;
    public int r = 0;
    public final AtomicBoolean t = new AtomicBoolean(false);
    public Boolean v = null;
    public int w = -1;
    public boolean x = false;
    public volatile int y = 1;
    public final i4 z = new i4(this);
    public final f1 A = new f1(this);

    public h6(q1 q1Var, k5 k5Var, l2 l2Var, o2 o2Var) {
        this.b = null;
        this.c = null;
        this.h = null;
        this.o = null;
        this.b = q1Var;
        q4 q4VarC = q4.c();
        this.l = q4VarC;
        if (q4VarC.a == null) {
            throw new IllegalArgumentException("Provided device manager must have device lists loaded!");
        }
        this.c = l2Var;
        this.h = o2Var;
        this.o = k5Var;
        q1 q1Var2 = this.b;
        if (q1Var2 == null) {
            throw new NullPointerException("Camera manager requires accelerometer manager and camera strategy factory to be non-null");
        }
        if (l2Var == null) {
            throw new NullPointerException("Camera delegate can't be null.");
        }
        if (o2Var == null) {
            this.h = new o2();
        }
        q1Var2.b = new a5(this);
        this.j = o2Var.d;
        x4 x4Var = n6.INSTANCE.llIIlIlIIl;
        this.s = x4Var;
        this.e = new n1(q4VarC, x4Var, new u1(this));
    }

    public final void A(n1 n1Var) {
        Camera.Size sizeB = this.d.b(n1Var.d, n1Var.e, this.q);
        this.p = sizeB;
        if (sizeB == null) {
            throw new lf0.c("Camera preview size could not be chosen!");
        }
        com.microblink.blinkcard.util.b.g(this, "For surface size {}x{} and preset {}, selected preview size is {}x{}", Integer.valueOf(n1Var.d), Integer.valueOf(n1Var.e), this.h.a, Integer.valueOf(this.p.width), Integer.valueOf(this.p.height));
    }

    public final void B(n2 n2Var) {
        Camera camera = this.a;
        if (camera == null || this.m) {
            com.microblink.blinkcard.util.b.l(this, "Camera is released, cannot request another frame", new Object[0]);
            return;
        }
        byte[] bArr = n2Var.a;
        if (bArr != null) {
            camera.addCallbackBuffer(bArr);
        }
        s5 s5Var = this.n;
        if (s5Var != null) {
            s5Var.d();
        }
    }

    public final void C(o2 o2Var, Context context) {
        try {
            com.microblink.blinkcard.util.b.g(this, "Opening camera...", new Object[0]);
            Camera cameraW = w(o2Var.e);
            this.a = cameraW;
            d3 d3VarA = this.o.a(context, cameraW, o2Var);
            this.d = d3VarA;
            com.microblink.blinkcard.util.b.g(this, "Camera strategy: {}", d3VarA);
            com.microblink.blinkcard.util.b.g(this, "Camera sensor orientation is {}", Integer.valueOf(this.w));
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
                com.microblink.blinkcard.util.b.g(this, "Rotating camera preview by {} degrees!", Integer.valueOf(i));
                c2.a(this.a, this.r, this.w, this.q == CameraType.CAMERA_FRONTFACE);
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

    public final void D(jf0.a aVar, boolean z) {
        if (this.a == null) {
            com.microblink.blinkcard.util.b.b(this, "Camera not yet initialized. Unable to change torch state!", new Object[0]);
            if (aVar != null) {
                aVar.a(false);
            }
        }
        s5 s5Var = this.n;
        if (s5Var != null && s5Var.g()) {
            s5Var.c();
        }
        try {
            o3 o3Var = new o3(this.a);
            if (!o3Var.h(z)) {
                new Exception("FLASH_MODE_OFF not supported");
            }
            this.a.setParameters(o3Var.a);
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

    public final boolean E() {
        s5 s5Var = this.n;
        return s5Var != null && s5Var.b();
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
            com.microblink.blinkcard.util.b.l(this, "Preview is already active", new Object[0]);
            return;
        }
        try {
            n1 n1Var = this.e;
            boolean z = true;
            try {
                if (n1Var.f != null || n1Var.g != null) {
                    if (n1Var.d > 0 && n1Var.e > 0 && !this.f && (camera = this.a) != null) {
                        n1Var.f(camera);
                        o3 o3Var = new o3(this.a);
                        if (this.p == null) {
                            A(n1Var);
                        }
                        com.microblink.blinkcard.view.d dVar = this.u;
                        Camera.Size size = this.p;
                        dVar.c(size.width, size.height);
                        com.microblink.blinkcard.util.b.a(this, "Resuming camera with preview size {}x{}", Integer.valueOf(this.p.width), Integer.valueOf(this.p.height));
                        Camera.Size size2 = this.p;
                        o3Var.a.setPreviewSize(size2.width, size2.height);
                        o3Var.e(this.l.e(this.h.f));
                        this.n = x(o3Var);
                        try {
                            com.microblink.blinkcard.util.b.k(this, "Setting following parameters to camera: {}", o3Var.a.flatten());
                            this.a.setParameters(o3Var.a);
                        } catch (RuntimeException e) {
                            com.microblink.blinkcard.util.b.c(this, e, "Setting camera parameters failed!", new Object[0]);
                            com.microblink.blinkcard.util.b.b(this, "Preview width: {} height: {}", Integer.valueOf(this.p.width), Integer.valueOf(this.p.height));
                        }
                        Camera.Size size3 = this.p;
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(o3Var.a.getPreviewFormat());
                        if (bitsPerPixel == -1) {
                            bitsPerPixel = 24;
                        }
                        int i = ((size3.width * size3.height) * bitsPerPixel) / 8;
                        this.a.setPreviewCallbackWithBuffer(this.A);
                        int i2 = q4.c == 1 ? 1 : 3;
                        Camera.Size size4 = this.p;
                        this.g = new f2(size4.width, size4.height, i, i2, this, this.h.i);
                        Camera1Frame[] camera1FrameArr = new Camera1Frame[i2];
                        for (int i3 = 0; i3 < i2; i3++) {
                            camera1FrameArr[i3] = (Camera1Frame) this.g.a.a();
                        }
                        for (int i4 = 0; i4 < i2; i4++) {
                            camera1FrameArr[i4].b();
                        }
                        s5 s5Var = this.n;
                        com.microblink.blinkcard.util.b.k(this, "Focus manager: {}", s5Var);
                        if (s5Var == null) {
                            throw new IllegalStateException("Method prepareCameraParametersAndFocusManager did not prepare focus manager!");
                        }
                        s5Var.k(this.a);
                        s5Var.f();
                        this.a.startPreview();
                        this.f = true;
                        if (this.a != null) {
                            o3 o3Var2 = new o3(this.a);
                            List<String> supportedFlashModes = o3Var2.a.getSupportedFlashModes();
                            if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
                                com.microblink.blinkcard.util.b.g(o3Var2, "Camera does not support torch!", new Object[0]);
                                bool = Boolean.FALSE;
                            } else {
                                com.microblink.blinkcard.util.b.g(o3Var2, "Camera supports torch!", new Object[0]);
                                bool = Boolean.TRUE;
                            }
                            this.v = bool;
                        }
                        int i5 = this.d.c;
                        if (i5 > 0) {
                            x4 x4Var = this.s;
                            Runnable runnable = new Runnable() { // from class: dg0.x5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.u();
                                }
                            };
                            long j = i5;
                            x4Var.e();
                            if (x4Var.e.get()) {
                                com.microblink.blinkcard.util.b.l(x4Var, "Processing queue {} is exiting, unable to post job to it", x4Var.d);
                            } else {
                                x4Var.a.postDelayed(runnable, j);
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
                com.microblink.blinkcard.util.b.a(this, "Camera still hasn't got surface or preview already active or camera is null (due to error). Cannot start preview!", new Object[0]);
                n1 n1Var2 = this.e;
                if ((n1Var2.f == null && n1Var2.g == null) || n1Var2.d <= 0 || n1Var2.e <= 0) {
                    z = false;
                }
                com.microblink.blinkcard.util.b.a(this, "surface sane: {}; previewActive: {}, camera: {}", Boolean.valueOf(z), Boolean.valueOf(this.f), this.a);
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
                this.a.setParameters(new o3(this.a).e(this.l.e(f)).a);
            } catch (RuntimeException unused) {
                com.microblink.blinkcard.util.b.b(this, "Failed to set zoom level to {}", Float.valueOf(f));
            }
        }
    }

    @Override // dg0.r4
    public final int c() {
        return this.w;
    }

    @Override // dg0.r4
    public final c5 d() {
        return this.e;
    }

    @Override // dg0.r4
    public final void dispose() {
        if (this.t.compareAndSet(false, true)) {
            this.s.b(new Runnable() { // from class: dg0.e6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.t();
                }
            });
        }
    }

    @Override // dg0.r4
    public final boolean e() {
        return this.w == 270;
    }

    @Override // dg0.r4
    public final void f() {
        this.s.b(new Runnable() { // from class: dg0.g6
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

    @Override // dg0.r4
    public final Boolean g() {
        return this.k;
    }

    @Override // dg0.r4
    public final void h(final Rect[] rectArr) {
        q4 q4Var = this.l;
        v5 v5VarA = q4Var.a();
        if (v5VarA == null ? false : q4Var.h(v5VarA.k)) {
            com.microblink.blinkcard.util.b.b(this, "Setting metering areas not supported on this device", new Object[0]);
            return;
        }
        x4 x4Var = this.s;
        if (x4Var == null || this.n == null) {
            return;
        }
        x4Var.b(new Runnable() { // from class: dg0.a6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(rectArr);
            }
        });
    }

    @Override // dg0.r4
    public final CameraType i() {
        return this.q;
    }

    @Override // dg0.r4
    public final void j() {
        s5 s5Var = this.n;
        if (s5Var == null || s5Var.g()) {
            return;
        }
        this.s.b(new Runnable() { // from class: dg0.y5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s();
            }
        });
    }

    @Override // dg0.r4
    public final void k(final boolean z, final jf0.a aVar) {
        if (n()) {
            this.s.b(new Runnable() { // from class: dg0.f6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.D(aVar, z);
                }
            });
            return;
        }
        com.microblink.blinkcard.util.b.b(this, "Camera does not support torch! Cannot change torch state!", new Object[0]);
        if (aVar != null) {
            aVar.a(false);
        }
    }

    @Override // dg0.r4
    public final void l(final Context context, final o2 o2Var, com.microblink.blinkcard.view.d dVar) {
        if (this.x) {
            com.microblink.blinkcard.util.b.g(this, "Start preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        com.microblink.blinkcard.util.b.g(this, "Camera1Manager.startPreview", new Object[0]);
        this.x = true;
        this.u = dVar;
        this.h = o2Var;
        this.s.b(new Runnable() { // from class: dg0.w5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.C(o2Var, context);
            }
        });
    }

    @Override // dg0.r4
    public final void m() {
        if (!this.x) {
            com.microblink.blinkcard.util.b.g(this, "Stop preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.x = false;
        com.microblink.blinkcard.util.b.g(this, "Camera1Manager.stopPreview", new Object[0]);
        this.m = true;
        this.s.b(new Runnable() { // from class: dg0.c6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v();
            }
        });
    }

    @Override // dg0.r4
    public final boolean n() {
        Boolean bool = this.v;
        if (bool != null) {
            return bool.booleanValue();
        }
        com.microblink.blinkcard.util.b.b(this, "Camera not yet initialized. Unable to determine if torch is supported!", new Object[0]);
        return false;
    }

    @Override // dg0.r4
    public final void o(kf0.a aVar) {
        this.i = aVar;
    }

    @Override // dg0.r4
    public final void p(final float f) {
        this.s.b(new Runnable() { // from class: dg0.b6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(f);
            }
        });
    }

    public final void q(final int i) {
        this.r = i;
        if (this.f) {
            this.s.b(new Runnable() { // from class: dg0.d6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.y(i);
                }
            });
        }
    }

    public final /* synthetic */ void r(Rect[] rectArr) {
        s5 s5Var = this.n;
        if (s5Var != null) {
            s5Var.h(rectArr);
        }
    }

    public final /* synthetic */ void s() {
        com.microblink.blinkcard.util.b.a(this, "Triggering autofocus", new Object[0]);
        s5 s5Var = this.n;
        if (s5Var == null || s5Var.g()) {
            return;
        }
        s5Var.l(true);
    }

    public final void t() {
        f2 f2Var = this.g;
        if (f2Var != null) {
            b1 b1Var = f2Var.a;
            HashMap map = b1Var.e;
            if (map != null) {
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    ((Camera1Frame) b1Var.e.get((byte[]) it.next())).i();
                }
                b1Var.e.clear();
            }
            b1Var.e = null;
            f2Var.a = null;
        }
        this.g = null;
        s5 s5Var = this.n;
        if (s5Var != null) {
            s5Var.dispose();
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
        s5 s5Var = this.n;
        if (s5Var != null) {
            com.microblink.blinkcard.util.b.g(this, "Pausing focus manager", new Object[0]);
            s5Var.e();
        }
        q1 q1Var = this.b;
        if (q1Var != null) {
            com.microblink.blinkcard.util.b.g(this, "Pausing accelerometer", new Object[0]);
            com.microblink.blinkcard.util.b.k(q1Var, "Unregistering accelerometer sensor listener {}", q1Var);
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
            com.microblink.blinkcard.util.b.g(this, "Stopping camera preview", new Object[0]);
            this.f = false;
            this.a.stopPreview();
            if (!this.t.get()) {
                this.u.a();
            }
            com.microblink.blinkcard.util.b.g(this, "Releasing camera", new Object[0]);
            this.a.release();
            com.microblink.blinkcard.util.b.g(this, "Camera released", new Object[0]);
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
                    com.microblink.blinkcard.util.b.g(this, "Front facing orientation: {}", Integer.valueOf(i4));
                    Camera cameraOpen = Camera.open(i5);
                    boolean zContains = new o3(cameraOpen).a.getSupportedFocusModes().contains(ComposeSessionReplayConstants.CSS.AUTO);
                    cameraOpen.release();
                    z = zContains;
                    i2 = i5;
                } else if (z) {
                    com.microblink.blinkcard.util.b.l(this, "Handling multiple front cameras with autofocus currently not supported! Will use the first found '{}'", Integer.valueOf(i2));
                } else {
                    Camera cameraOpen2 = Camera.open(i5);
                    boolean zContains2 = new o3(cameraOpen2).a.getSupportedFocusModes().contains(ComposeSessionReplayConstants.CSS.AUTO);
                    cameraOpen2.release();
                    if (zContains2) {
                        i4 = cameraInfo.orientation;
                        com.microblink.blinkcard.util.b.g(this, "Front facing orientation: {}", Integer.valueOf(i4));
                        i2 = i5;
                        z = true;
                    }
                }
            } else if (i6 == 0) {
                if (i == -1) {
                    i3 = cameraInfo.orientation;
                    com.microblink.blinkcard.util.b.g(this, "Back facing orientation: {}", Integer.valueOf(i3));
                    Camera cameraOpen3 = Camera.open(i5);
                    boolean zContains3 = new o3(cameraOpen3).a.getSupportedFocusModes().contains(ComposeSessionReplayConstants.CSS.AUTO);
                    cameraOpen3.release();
                    z2 = zContains3;
                    i = i5;
                } else if (z2) {
                    com.microblink.blinkcard.util.b.l(this, "Handling multiple back cameras with autofocus currently not supported. Will use the first found '{}'", Integer.valueOf(i));
                } else {
                    Camera cameraOpen4 = Camera.open(i5);
                    boolean zContains4 = new o3(cameraOpen4).a.getSupportedFocusModes().contains(ComposeSessionReplayConstants.CSS.AUTO);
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

    public final s5 x(o3 o3Var) {
        String strF;
        s5 g3Var;
        o2 o2Var = this.h;
        boolean z = o2Var.b;
        if (z && o2Var.f == 0.0f) {
            o2Var.f = 0.2f;
        }
        if (z) {
            com.microblink.blinkcard.util.b.g(this, "Optimizing camera parameters for near scanning", new Object[0]);
            strF = o3Var.f(o3.b);
        } else {
            strF = o3Var.f(o3.c);
        }
        q4 q4Var = this.l;
        o2 o2Var2 = this.h;
        l2 l2Var = this.c;
        strF.getClass();
        switch (strF) {
            case "auto":
                com.microblink.blinkcard.util.b.k(null, "Activated autofocus", new Object[0]);
                g3Var = new g3(l2Var, q4Var);
                break;
            case "macro":
                com.microblink.blinkcard.util.b.k(null, "Activated macro focus mode", new Object[0]);
                g3Var = new g3(l2Var, q4Var);
                break;
            case "continuous-picture":
                com.microblink.blinkcard.util.b.a(null, "Activated continous picture autofocus", new Object[0]);
                g3Var = new q0(l2Var, q4Var, z);
                break;
            default:
                com.microblink.blinkcard.util.b.b(null, "Autofocus not supported", new Object[0]);
                if (o2Var2.c) {
                    throw new lf0.a("Autofocus is required, but not supported on this camera");
                }
                g3Var = new u4();
                break;
                break;
        }
        this.k = Boolean.valueOf(g3Var.a());
        o3Var.h(false);
        String str = o3Var.a.get("phase-af-values");
        com.microblink.blinkcard.util.b.g(o3Var, "Supported Phase AutoFocus modes: {}", str);
        if (str != null) {
            for (String str2 : str.split(",")) {
                if ("on".equals(str2)) {
                    com.microblink.blinkcard.util.b.g(o3Var, "Activating Phase Autofocus!", new Object[0]);
                    o3Var.a.set("phase-af", "on");
                }
            }
        }
        o3Var.a();
        o3Var.g();
        o3Var.b();
        int i = q4.c;
        String str3 = Build.MODEL;
        if ("Nexus 4".equals(str3)) {
            o3Var.d();
        } else if (str3.contains("Glass")) {
            o3Var.c();
        } else {
            o3Var.a.setPreviewFrameRate(30);
        }
        com.microblink.blinkcard.util.b.k(this, "Final parameters: {}", o3Var.a.flatten());
        return g3Var;
    }

    public final /* synthetic */ void y(int i) {
        s5 s5Var = this.n;
        if (s5Var.g()) {
            s5Var.c();
        }
        com.microblink.blinkcard.util.b.g(this, "Rotating camera preview by {} degrees!", Integer.valueOf(i));
        c2.a(this.a, i, this.w, this.q == CameraType.CAMERA_FRONTFACE);
        this.r = i;
    }

    public final void z(final Camera1Frame camera1Frame) {
        Runnable runnable = new Runnable() { // from class: dg0.z5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.B(camera1Frame);
            }
        };
        if (this.s != null) {
            Looper looperMyLooper = Looper.myLooper();
            x4 x4Var = this.s;
            x4Var.e();
            if (looperMyLooper == x4Var.a.getLooper()) {
                runnable.run();
            } else {
                this.s.b(runnable);
            }
        }
    }
}
