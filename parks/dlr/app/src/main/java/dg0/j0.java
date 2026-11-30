package dg0;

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

/* JADX INFO: loaded from: classes8.dex */
public final class j0 implements r4 {
    public final g1 A;
    public q1 a;
    public o2 b;
    public final k d;
    public final s1 e;
    public final m6 f;
    public final v1 g;
    public final s0 h;
    public final h2 i;
    public final l2 j;
    public com.microblink.blinkcard.view.d k;
    public final kf0.a m;
    public CameraCaptureSession n;
    public CaptureRequest.Builder o;
    public final k3 p;
    public CaptureRequest q;
    public final k3 r;
    public CaptureRequest s;
    public x4 t;
    public c1 u;
    public kf0.a l = kf0.a.a;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;
    public AtomicBoolean y = new AtomicBoolean(false);
    public boolean z = false;
    public final t4 B = new t4(this);
    public q4 c = q4.c();

    public j0(Context context, q1 q1Var, l2 l2Var, o2 o2Var) {
        this.a = null;
        this.b = null;
        this.j = null;
        this.a = q1Var;
        this.j = l2Var;
        this.b = o2Var;
        this.m = o2Var.d;
        if (l2Var == null) {
            throw new NullPointerException("Camera delegate can't be null.");
        }
        q1Var.b = new j1(this);
        x4 x4Var = new x4("Camera2Control " + hashCode());
        this.t = x4Var;
        x4Var.start();
        this.u = new c1();
        this.A = new g1(context, this.t);
        this.e = new s1();
        q4 q4Var = this.c;
        this.f = new m6(q4Var);
        this.g = new v1();
        this.h = new s0();
        this.i = new h2(q4Var);
        a3 a3Var = a3.INSTANCE;
        this.p = new k3(a3Var.llIIlIlIIl, new q2(this));
        this.r = new k3(a3Var.IlIllIlIIl, new s(this));
        this.d = new k(this.t, new m0(this));
    }

    public final void a() {
        if (this.a != null) {
            com.microblink.blinkcard.util.b.g(this, "Pausing accelerometer", new Object[0]);
            q1 q1Var = this.a;
            q1Var.getClass();
            com.microblink.blinkcard.util.b.k(q1Var, "Unregistering accelerometer sensor listener {}", q1Var);
            Timer timer = q1Var.h;
            if (timer != null) {
                timer.cancel();
                q1Var.h = null;
            }
            q1Var.e.unregisterListener(q1Var);
        }
        if (this.A.a != null) {
            if (this.n != null) {
                com.microblink.blinkcard.util.b.g(this, "Closing preview session", new Object[0]);
                this.n.close();
                this.n = null;
            }
            this.k.a();
            k3 k3Var = this.p;
            k3Var.f.set(true);
            if (k3Var.e.get() == 0) {
                k3Var.a();
            }
            k3 k3Var2 = this.r;
            k3Var2.f.set(true);
            if (k3Var2.e.get() == 0) {
                k3Var2.a();
            }
            com.microblink.blinkcard.util.b.g(this, "Closing camera device", new Object[0]);
            this.A.c();
            com.microblink.blinkcard.util.b.g(this, "Closed", new Object[0]);
        }
    }

    public final void b(boolean z, jf0.a aVar) {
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

    @Override // dg0.r4
    public final int c() {
        return this.A.d.b;
    }

    @Override // dg0.r4
    public final c5 d() {
        return this.d;
    }

    @Override // dg0.r4
    public final void dispose() {
        if (this.x) {
            return;
        }
        this.x = true;
        this.t.b(new Runnable() { // from class: dg0.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.y();
            }
        });
    }

    @Override // dg0.r4
    public final boolean e() {
        return this.A.d.b == 270;
    }

    @Override // dg0.r4
    public final void f() {
        w(this.s);
    }

    @Override // dg0.r4
    public final Boolean g() {
        if (this.y.get()) {
            return Boolean.valueOf(this.g.a);
        }
        return null;
    }

    @Override // dg0.r4
    public final void h(Rect[] rectArr) {
        if (this.o == null || this.n == null) {
            return;
        }
        q4 q4Var = this.c;
        v5 v5VarA = q4Var.a();
        if (v5VarA == null ? false : q4Var.h(v5VarA.k)) {
            return;
        }
        this.f.d(this.o, rectArr);
        this.t.b(new Runnable() { // from class: dg0.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        });
    }

    @Override // dg0.r4
    public final CameraType i() {
        return this.A.d.a;
    }

    @Override // dg0.r4
    public final void j() {
        x4 x4Var;
        if (!this.g.a) {
            com.microblink.blinkcard.util.b.l(this, "Autofocus not supported, unable to trigger it", new Object[0]);
        } else if (this.o == null || this.n == null || (x4Var = this.t) == null) {
            com.microblink.blinkcard.util.b.l(this, "Cannot trigger autofocus. Camera session is closed!", new Object[0]);
        } else {
            x4Var.b(new Runnable() { // from class: dg0.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.s();
                }
            });
        }
    }

    @Override // dg0.r4
    public final void k(final boolean z, final jf0.a aVar) {
        if (this.o == null || this.n == null) {
            return;
        }
        this.t.b(new Runnable() { // from class: dg0.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(z, aVar);
            }
        });
    }

    @Override // dg0.r4
    public final void l(Context context, o2 o2Var, com.microblink.blinkcard.view.d dVar) {
        if (this.w) {
            com.microblink.blinkcard.util.b.g(this, "Start preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.p.a();
        this.r.a();
        com.microblink.blinkcard.util.b.g(this, "Camera2Manager.startPreview", new Object[0]);
        this.w = true;
        this.k = dVar;
        this.b = o2Var;
        this.y = new AtomicBoolean(false);
        k3 k3Var = this.p;
        k3Var.getClass();
        k3Var.f = new AtomicBoolean(false);
        k3 k3Var2 = this.r;
        k3Var2.getClass();
        k3Var2.f = new AtomicBoolean(false);
        this.z = false;
        s1 s1Var = this.e;
        s1Var.getClass();
        s1Var.c = new AtomicBoolean(false);
        s1Var.d = new AtomicInteger(0);
        v1 v1Var = this.g;
        v1Var.getClass();
        v1Var.d = new AtomicBoolean(true);
        v1Var.c = 0;
        this.t.b(new Runnable() { // from class: dg0.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v();
            }
        });
    }

    @Override // dg0.r4
    public final void m() {
        if (!this.w) {
            com.microblink.blinkcard.util.b.g(this, "Stop preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.w = false;
        g1 g1Var = this.A;
        if (g1Var.g == 2) {
            g1Var.d(4);
        } else {
            g1Var.d(3);
        }
        com.microblink.blinkcard.util.b.g(this, "Camera2Manager.stopPreview", new Object[0]);
        this.t.b(new Runnable() { // from class: dg0.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
    }

    @Override // dg0.r4
    public final boolean n() {
        return this.e.a;
    }

    @Override // dg0.r4
    public final void o(kf0.a aVar) {
        if (aVar == null) {
            this.l = kf0.a.a;
        } else {
            this.l = aVar;
        }
    }

    @Override // dg0.r4
    public final void p(float f) {
        CaptureRequest.Builder builder = this.o;
        if (builder == null || this.n == null) {
            return;
        }
        this.f.c(builder, f);
        h(this.f.e);
    }

    public final /* synthetic */ void q() {
        if (this.n == null || this.o == null) {
            return;
        }
        try {
            u();
        } catch (CameraAccessException e) {
            com.microblink.blinkcard.util.b.m(this, e, "Failed to set capture request with new parameters", new Object[0]);
        } catch (IllegalStateException e2) {
            com.microblink.blinkcard.util.b.m(this, e2, "Failed to set capture request with new parameters - capture session is already closed", new Object[0]);
        }
    }

    public final void s() {
        if (this.o == null || this.n == null || this.t == null || !this.v) {
            com.microblink.blinkcard.util.b.l(this, "Cannot trigger autofocus. Camera session is closed!", new Object[0]);
            return;
        }
        com.microblink.blinkcard.util.b.a(this, "Triggering autofocus", new Object[0]);
        o2 o2Var = this.b;
        if (o2Var == null || !o2Var.b) {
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
            t4 t4Var = this.B;
            x4 x4Var = this.t;
            x4Var.e();
            cameraCaptureSession.capture(captureRequestBuild, t4Var, x4Var.a);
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
            o2 o2Var = this.b;
            if (o2Var.b && o2Var.f == 0.0f) {
                o2Var.f = 0.2f;
            }
            this.f.c(this.o, o2Var.f);
            u();
            q1 q1Var = this.a;
            if (q1Var != null) {
                q1Var.a();
            }
            for (int i = 0; i < 3; i++) {
                w(this.q);
            }
        } catch (CameraAccessException e) {
            com.microblink.blinkcard.util.b.c(this, e, "Failed to start capturing frames", new Object[0]);
            this.k.d(e);
        } catch (IllegalStateException e2) {
            com.microblink.blinkcard.util.b.o(this, e2, "Camera session was just created and is already invalid?!?", new Object[0]);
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
        t4 t4Var = this.B;
        x4 x4Var = this.t;
        x4Var.e();
        cameraCaptureSession.setRepeatingRequest(captureRequestBuild, t4Var, x4Var.a);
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
                com.microblink.blinkcard.util.b.k(this, "Session is already closed. Cannot capture another frame.", new Object[0]);
                return;
            }
            x4 x4Var = this.t;
            x4Var.e();
            cameraCaptureSession.capture(captureRequest, null, x4Var.a);
        } catch (Exception e) {
            com.microblink.blinkcard.util.b.c(this, e, "Failed to capture frame", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final void r() {
        if (this.z) {
            com.microblink.blinkcard.util.b.g(this, "Preview is already starting... Ignoring this call...", new Object[0]);
            return;
        }
        CameraDevice cameraDevice = this.A.a;
        if (cameraDevice != null) {
            k kVar = this.d;
            if ((kVar.c != null && kVar.d) || kVar.e != null) {
                try {
                    this.z = true;
                    Surface surfaceC = kVar.c();
                    k3 k3Var = this.p;
                    h2 h2Var = this.i;
                    t0 t0Var = this.b.i;
                    k3Var.getClass();
                    Size size = h2Var.c;
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, 3);
                    k3Var.a = imageReaderNewInstance;
                    k2 k2Var = k3Var.h;
                    x4 x4Var = k3Var.b;
                    x4Var.e();
                    imageReaderNewInstance.setOnImageAvailableListener(k2Var, x4Var.a);
                    k3Var.c = new a(3, t0Var);
                    o2 o2Var = this.b;
                    if (o2Var.l) {
                        k3 k3Var2 = this.r;
                        h2 h2Var2 = this.i;
                        int i = o2Var.k;
                        t0 t0Var2 = o2Var.i;
                        k3Var2.getClass();
                        Size size2 = h2Var2.d;
                        ImageReader imageReaderNewInstance2 = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), h2Var2.e, i);
                        k3Var2.a = imageReaderNewInstance2;
                        k2 k2Var2 = k3Var2.h;
                        x4 x4Var2 = k3Var2.b;
                        x4Var2.e();
                        imageReaderNewInstance2.setOnImageAvailableListener(k2Var2, x4Var2.a);
                        k3Var2.c = new a(i, t0Var2);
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
                    this.A.e(arrayList, new j3(this));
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
        com.microblink.blinkcard.util.b.l(this, "Cannot start preview. CameraDevice: {}, surface ready: {}, PreviewSize: {}", boolValueOf, Boolean.valueOf((kVar2.c != null && kVar2.d) || kVar2.e != null), this.i.c);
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
            com.microblink.blinkcard.util.b.g(this, "Camera is already being opened.", new Object[0]);
            return;
        }
        g1Var.d(2);
        try {
            CameraCharacteristics cameraCharacteristicsB = this.A.b(this.b.e, this.k, new n4() { // from class: dg0.i0
                @Override // dg0.n4
                public final void a() {
                    this.a.r();
                }
            });
            if (cameraCharacteristicsB == null) {
                return;
            }
            this.g.a(cameraCharacteristicsB, this.c);
            if (!this.g.a && this.b.c) {
                throw new lf0.a("Autofocus is required, but not supported on this device");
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
            int i = q4.c;
            com.microblink.blinkcard.util.b.c(this, e2, "Camera2 API not supported on this device: {}", new v5(Build.DEVICE, Build.MODEL));
            this.k.d(e2);
        } catch (SecurityException e3) {
            com.microblink.blinkcard.util.b.c(this, e3, "User has not granted permission to use camera!", new Object[0]);
            this.k.d(e3);
        }
    }
}
