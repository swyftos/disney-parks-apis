package p158m;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import p248t.j;
import p261u.InterfaceC5152y;

/* JADX INFO: compiled from: Camera2ImplConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final k.a<Integer> f47659J = k.a.a("camera2.captureRequest.templateType", Integer.TYPE);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final k.a<Long> f47660K = k.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k.a<CameraDevice.StateCallback> f47661L = k.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k.a<CameraCaptureSession.StateCallback> f47662M = k.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final k.a<CameraCaptureSession.CaptureCallback> f47663N = k.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final k.a<Object> f47664O = k.a.a("camera2.captureRequest.tag", Object.class);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final k.a<String> f47665P = k.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: m.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Camera2ImplConfig.java */
    public static final class C0445a implements InterfaceC5152y<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f47666a = s.b0();

        @Override // p261u.InterfaceC5152y
        public r a() {
            return this.f47666a;
        }

        public a c() {
            return new a(t.a0(this.f47666a));
        }

        public C0445a d(k kVar) {
            e(kVar, k.c.OPTIONAL);
            return this;
        }

        public C0445a e(k kVar, k.c cVar) {
            for (k.a<?> aVar : kVar.e()) {
                this.f47666a.p(aVar, cVar, kVar.a(aVar));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0445a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f47666a.r(a.Y(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0445a g(CaptureRequest.Key<ValueT> key, ValueT valuet, k.c cVar) {
            this.f47666a.p(a.Y(key), cVar, valuet);
            return this;
        }
    }

    public a(k kVar) {
        super(kVar);
    }

    public static k.a<Object> Y(CaptureRequest.Key<?> key) {
        return k.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    public j Z() {
        return j.a.e(m()).d();
    }

    public int a0(int i10) {
        return ((Integer) m().g(f47659J, Integer.valueOf(i10))).intValue();
    }

    public CameraDevice.StateCallback b0(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) m().g(f47661L, stateCallback);
    }

    public String c0(String str) {
        return (String) m().g(f47665P, str);
    }

    public CameraCaptureSession.CaptureCallback d0(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) m().g(f47663N, captureCallback);
    }

    public CameraCaptureSession.StateCallback e0(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) m().g(f47662M, stateCallback);
    }

    public long f0(long j10) {
        return ((Long) m().g(f47660K, Long.valueOf(j10))).longValue();
    }
}
