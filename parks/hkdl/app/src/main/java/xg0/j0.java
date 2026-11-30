package xg0;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import com.microblink.blinkcard.hardware.camera.CameraType;
import java.util.ArrayList;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j0 implements q4 {
    public final g1 A;
    public q1 a;
    public n2 b;
    public final k d;
    public final s1 e;
    public final l6 f;
    public final v1 g;
    public final s0 h;
    public final g2 i;
    public final k2 j;
    public com.microblink.blinkcard.view.d k;
    public final eg0.a m;
    public CameraCaptureSession n;
    public CaptureRequest.Builder o;
    public final j3 p;
    public CaptureRequest q;
    public final j3 r;
    public CaptureRequest s;
    public w4 t;
    public c1 u;
    public eg0.a l = eg0.a.a;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;
    public AtomicBoolean y = new AtomicBoolean(false);
    public boolean z = false;
    public final s4 B = new s4(this);
    public p4 c = p4.c();

    public j0(Context context, q1 q1Var, k2 k2Var, n2 n2Var) {
        this.a = null;
        this.b = null;
        this.j = null;
        this.a = q1Var;
        this.j = k2Var;
        this.b = n2Var;
        this.m = n2Var.d;
        if (k2Var == null) {
            throw new NullPointerException("Camera delegate can't be null.");
        }
        q1Var.b = new j1(this);
        w4 w4Var = new w4("Camera2Control " + hashCode());
        this.t = w4Var;
        w4Var.start();
        this.u = new c1();
        this.A = new g1(context, this.t);
        this.e = new s1();
        p4 p4Var = this.c;
        this.f = new l6(p4Var);
        this.g = new v1();
        this.h = new s0();
        this.i = new g2(p4Var);
        z2 z2Var = z2.INSTANCE;
        this.p = new j3(z2Var.llIIlIlIIl, new p2(this));
        this.r = new j3(z2Var.IlIllIlIIl, new s(this));
        this.d = new k(this.t, new m0(this));
    }

    public final void a() {
        if (this.a != null) {
            zg0.e.g(this, "Pausing accelerometer", new Object[0]);
            q1 q1Var = this.a;
            q1Var.getClass();
            zg0.e.k(q1Var, "Unregistering accelerometer sensor listener {}", q1Var);
            Timer timer = q1Var.h;
            if (timer != null) {
                timer.cancel();
                q1Var.h = null;
            }
            q1Var.e.unregisterListener(q1Var);
        }
        if (this.A.a != null) {
            if (this.n != null) {
                zg0.e.g(this, "Closing preview session", new Object[0]);
                this.n.close();
                this.n = null;
            }
            this.k.a();
            j3 j3Var = this.p;
            j3Var.f.set(true);
            if (j3Var.e.get() == 0) {
                j3Var.a();
            }
            j3 j3Var2 = this.r;
            j3Var2.f.set(true);
            if (j3Var2.e.get() == 0) {
                j3Var2.a();
            }
            zg0.e.g(this, "Closing camera device", new Object[0]);
            this.A.c();
            zg0.e.g(this, "Closed", new Object[0]);
        }
    }

    public final void b(boolean z, dg0.a aVar) {
        CaptureRequest.Builder builder = this.o;
        if (builder == null || this.n == null) {
            return;
        }
        this.e.getClass();
        if (z) {
            builder.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            builder.set(CaptureRequest.FLASH_MODE, 0);
        }
        try {
            u();
            s1 s1Var = this.e;
            s1Var.c.set(z);
            s1Var.b.set(aVar);
            s1Var.d.set(0);
        } catch (CameraAccessException | IllegalStateException unused) {
            aVar.a(false);
        }
    }

    @Override // xg0.q4
    public final int c() {
        return this.A.d.b;
    }

    @Override // xg0.q4
    public final b5 d() {
        return this.d;
    }

    @Override // xg0.q4
    public final void dispose() {
        if (this.x) {
            return;
        }
        this.x = true;
        this.t.b(new Runnable() { // from class: xg0.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.y();
            }
        });
    }

    @Override // xg0.q4
    public final boolean e() {
        return this.A.d.b == 270;
    }

    @Override // xg0.q4
    public final void f() {
        w(this.s);
    }

    @Override // xg0.q4
    public final Boolean g() {
        if (this.y.get()) {
            return Boolean.valueOf(this.g.a);
        }
        return null;
    }

    @Override // xg0.q4
    public final void h(Rect[] rectArr) {
        if (this.o == null || this.n == null) {
            return;
        }
        p4 p4Var = this.c;
        u5 u5VarA = p4Var.a();
        if (u5VarA == null ? false : p4Var.h(u5VarA.k)) {
            return;
        }
        this.f.d(this.o, rectArr);
        this.t.b(new Runnable() { // from class: xg0.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        });
    }

    @Override // xg0.q4
    public final CameraType i() {
        return this.A.d.a;
    }

    @Override // xg0.q4
    public final void j() {
        w4 w4Var;
        if (!this.g.a) {
            zg0.e.l(this, "Autofocus not supported, unable to trigger it", new Object[0]);
        } else if (this.o == null || this.n == null || (w4Var = this.t) == null) {
            zg0.e.l(this, "Cannot trigger autofocus. Camera session is closed!", new Object[0]);
        } else {
            w4Var.b(new Runnable() { // from class: xg0.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.s();
                }
            });
        }
    }

    @Override // xg0.q4
    public final void k(eg0.a aVar) {
        if (aVar == null) {
            this.l = eg0.a.a;
        } else {
            this.l = aVar;
        }
    }

    @Override // xg0.q4
    public final void l() {
        if (!this.w) {
            zg0.e.g(this, "Stop preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.w = false;
        g1 g1Var = this.A;
        if (g1Var.g == 2) {
            g1Var.d(4);
        } else {
            g1Var.d(3);
        }
        zg0.e.g(this, "Camera2Manager.stopPreview", new Object[0]);
        this.t.b(new Runnable() { // from class: xg0.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
    }

    @Override // xg0.q4
    public final boolean m() {
        return this.e.a;
    }

    @Override // xg0.q4
    public final void n(Context context, n2 n2Var, com.microblink.blinkcard.view.d dVar) {
        if (this.w) {
            zg0.e.g(this, "Start preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.p.a();
        this.r.a();
        zg0.e.g(this, "Camera2Manager.startPreview", new Object[0]);
        this.w = true;
        this.k = dVar;
        this.b = n2Var;
        this.y = new AtomicBoolean(false);
        j3 j3Var = this.p;
        j3Var.getClass();
        j3Var.f = new AtomicBoolean(false);
        j3 j3Var2 = this.r;
        j3Var2.getClass();
        j3Var2.f = new AtomicBoolean(false);
        this.z = false;
        s1 s1Var = this.e;
        s1Var.getClass();
        s1Var.c = new AtomicBoolean(false);
        s1Var.d = new AtomicInteger(0);
        v1 v1Var = this.g;
        v1Var.getClass();
        v1Var.d = new AtomicBoolean(true);
        v1Var.c = 0;
        this.t.b(new Runnable() { // from class: xg0.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v();
            }
        });
    }

    @Override // xg0.q4
    public final void o(float f) {
        CaptureRequest.Builder builder = this.o;
        if (builder == null || this.n == null) {
            return;
        }
        this.f.c(builder, f);
        h(this.f.e);
    }

    @Override // xg0.q4
    public final void p(final boolean z, final dg0.a aVar) {
        if (this.o == null || this.n == null) {
            return;
        }
        this.t.b(new Runnable() { // from class: xg0.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(z, aVar);
            }
        });
    }

    public final /* synthetic */ void q() {
        if (this.n == null || this.o == null) {
            return;
        }
        try {
            u();
        } catch (CameraAccessException e) {
            zg0.e.m(this, e, "Failed to set capture request with new parameters", new Object[0]);
        } catch (IllegalStateException e2) {
            zg0.e.m(this, e2, "Failed to set capture request with new parameters - capture session is already closed", new Object[0]);
        }
    }

    public final void s() {
        if (this.o == null || this.n == null || this.t == null || !this.v) {
            zg0.e.l(this, "Cannot trigger autofocus. Camera session is closed!", new Object[0]);
            return;
        }
        zg0.e.a(this, "Triggering autofocus", new Object[0]);
        n2 n2Var = this.b;
        if (n2Var == null || !n2Var.b) {
            this.o.set(CaptureRequest.CONTROL_AF_MODE, 1);
        } else {
            this.o.set(CaptureRequest.CONTROL_AF_MODE, 2);
        }
        try {
            CaptureRequest.Builder builder = this.o;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
            builder.set(key, 0);
            u();
            this.g.d.set(false);
            this.o.set(key, 1);
            CameraCaptureSession cameraCaptureSession = this.n;
            CaptureRequest captureRequestBuild = this.o.build();
            s4 s4Var = this.B;
            w4 w4Var = this.t;
            w4Var.e();
            cameraCaptureSession.capture(captureRequestBuild, s4Var, w4Var.a);
            this.o.set(key, 0);
        } catch (Exception unused) {
            this.j.a();
        }
    }

    public final void t() {
        g1 g1Var = this.A;
        if (g1Var.a == null || g1Var.g != 5 || this.n == null) {
            return;
        }
        try {
            this.o.set(CaptureRequest.CONTROL_MODE, 1);
            this.g.b(this.o);
            this.o.set(CaptureRequest.CONTROL_AE_MODE, 1);
            this.o.set(CaptureRequest.CONTROL_AWB_MODE, 1);
            this.h.b(this.o);
            n2 n2Var = this.b;
            if (n2Var.b && n2Var.f == 0.0f) {
                n2Var.f = 0.2f;
            }
            this.f.c(this.o, n2Var.f);
            u();
            q1 q1Var = this.a;
            if (q1Var != null) {
                q1Var.a();
            }
            for (int i = 0; i < 3; i++) {
                w(this.q);
            }
        } catch (CameraAccessException e) {
            zg0.e.c(this, e, "Failed to start capturing frames", new Object[0]);
            this.k.d(e);
        } catch (IllegalStateException e2) {
            zg0.e.o(this, e2, "Camera session was just created and is already invalid?!?", new Object[0]);
            this.k.d(e2);
        }
    }

    public final void u() throws CameraAccessException {
        ImageReader imageReader = this.p.a;
        Surface surface = imageReader == null ? null : imageReader.getSurface();
        if (surface != null) {
            this.o.addTarget(surface);
            this.q = this.o.build();
            this.o.removeTarget(surface);
        }
        ImageReader imageReader2 = this.r.a;
        Surface surface2 = imageReader2 != null ? imageReader2.getSurface() : null;
        if (surface2 != null) {
            this.o.addTarget(surface2);
            this.s = this.o.build();
            this.o.removeTarget(surface2);
        }
        CameraCaptureSession cameraCaptureSession = this.n;
        CaptureRequest captureRequestBuild = this.o.build();
        s4 s4Var = this.B;
        w4 w4Var = this.t;
        w4Var.e();
        cameraCaptureSession.setRepeatingRequest(captureRequestBuild, s4Var, w4Var.a);
    }

    public final void v() {
        try {
            z();
        } catch (Throwable th) {
            g1 g1Var = this.A;
            g1Var.d.a = null;
            g1Var.d(1);
            this.k.d(th);
        }
    }

    public final void w(CaptureRequest captureRequest) {
        try {
            CameraCaptureSession cameraCaptureSession = this.n;
            if (cameraCaptureSession == null) {
                zg0.e.k(this, "Session is already closed. Cannot capture another frame.", new Object[0]);
                return;
            }
            w4 w4Var = this.t;
            w4Var.e();
            cameraCaptureSession.capture(captureRequest, null, w4Var.a);
        } catch (Exception e) {
            zg0.e.c(this, e, "Failed to capture frame", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final void r() {
        if (this.z) {
            zg0.e.g(this, "Preview is already starting... Ignoring this call...", new Object[0]);
            return;
        }
        CameraDevice cameraDevice = this.A.a;
        if (cameraDevice != null) {
            k kVar = this.d;
            if ((kVar.c != null && kVar.d) || kVar.e != null) {
                try {
                    this.z = true;
                    Surface surfaceC = kVar.c();
                    j3 j3Var = this.p;
                    g2 g2Var = this.i;
                    t0 t0Var = this.b.i;
                    j3Var.getClass();
                    Size size = g2Var.c;
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, 3);
                    j3Var.a = imageReaderNewInstance;
                    j2 j2Var = j3Var.h;
                    w4 w4Var = j3Var.b;
                    w4Var.e();
                    imageReaderNewInstance.setOnImageAvailableListener(j2Var, w4Var.a);
                    j3Var.c = new a(3, t0Var);
                    n2 n2Var = this.b;
                    if (n2Var.l) {
                        j3 j3Var2 = this.r;
                        g2 g2Var2 = this.i;
                        int i = n2Var.k;
                        t0 t0Var2 = n2Var.i;
                        j3Var2.getClass();
                        Size size2 = g2Var2.d;
                        ImageReader imageReaderNewInstance2 = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), g2Var2.e, i);
                        j3Var2.a = imageReaderNewInstance2;
                        j2 j2Var2 = j3Var2.h;
                        w4 w4Var2 = j3Var2.b;
                        w4Var2.e();
                        imageReaderNewInstance2.setOnImageAvailableListener(j2Var2, w4Var2.a);
                        j3Var2.c = new a(i, t0Var2);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(surfaceC);
                    ImageReader imageReader = this.p.a;
                    Surface surface = null;
                    Surface surface2 = imageReader == null ? null : imageReader.getSurface();
                    if (surface2 != null) {
                        arrayList.add(surface2);
                    }
                    ImageReader imageReader2 = this.r.a;
                    if (imageReader2 != null) {
                        surface = imageReader2.getSurface();
                    }
                    if (surface != null) {
                        arrayList.add(surface);
                    }
                    CaptureRequest.Builder builderA = this.A.a();
                    this.o = builderA;
                    builderA.addTarget(surfaceC);
                    this.v = false;
                    this.A.e(arrayList, new i3(this));
                    return;
                } catch (CameraAccessException e) {
                    this.z = false;
                    this.k.d(e);
                    return;
                } catch (IllegalStateException e2) {
                    this.z = false;
                    this.k.d(e2);
                    return;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(cameraDevice != null);
        k kVar2 = this.d;
        zg0.e.l(this, "Cannot start preview. CameraDevice: {}, surface ready: {}, PreviewSize: {}", boolValueOf, Boolean.valueOf((kVar2.c != null && kVar2.d) || kVar2.e != null), this.i.c);
    }

    public final /* synthetic */ void y() {
        this.a = null;
        this.b = null;
        this.u = null;
        this.c = null;
        this.p.a();
        this.r.a();
        this.t.d();
        this.t = null;
    }

    public final void z() {
        g1 g1Var = this.A;
        if (g1Var.g != 1) {
            zg0.e.g(this, "Camera is already being opened.", new Object[0]);
            return;
        }
        g1Var.d(2);
        try {
            CameraCharacteristics cameraCharacteristicsB = this.A.b(this.b.e, this.k, new m4() { // from class: xg0.i0
                @Override // xg0.m4
                public final void a() {
                    this.a.r();
                }
            });
            if (cameraCharacteristicsB == null) {
                return;
            }
            this.g.a(cameraCharacteristicsB, this.c);
            if (!this.g.a && this.b.c) {
                throw new fg0.a("Autofocus is required, but not supported on this device");
            }
            this.h.a(cameraCharacteristicsB);
            this.f.b(cameraCharacteristicsB);
            this.e.a(cameraCharacteristicsB);
            this.i.d(cameraCharacteristicsB, this.b);
            Size size = this.i.c;
            this.k.c(size.getWidth(), size.getHeight());
            this.d.e(this.i.c(), this.u);
        } catch (CameraAccessException e) {
            this.k.d(e);
        } catch (NullPointerException e2) {
            int i = p4.c;
            zg0.e.c(this, e2, "Camera2 API not supported on this device: {}", new u5(Build.DEVICE, Build.MODEL));
            this.k.d(e2);
        } catch (SecurityException e3) {
            zg0.e.c(this, e3, "User has not granted permission to use camera!", new Object[0]);
            this.k.d(e3);
        }
    }
}
