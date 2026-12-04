package p061m;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import p094t.j;
import p098u.InterfaceC1403y;

/* JADX INFO: compiled from: Camera2ImplConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final k.a<Integer> f18194J = k.a.a("camera2.captureRequest.templateType", Integer.TYPE);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final k.a<Long> f18195K = k.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k.a<CameraDevice.StateCallback> f18196L = k.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k.a<CameraCaptureSession.StateCallback> f18197M = k.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final k.a<CameraCaptureSession.CaptureCallback> f18198N = k.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final k.a<Object> f18199O = k.a.a("camera2.captureRequest.tag", Object.class);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final k.a<String> f18200P = k.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: m.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Camera2ImplConfig.java */
    public static final class C0191a implements InterfaceC1403y<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f18201a = s.b0();

        @Override // p098u.InterfaceC1403y
        public r a() {
            return this.f18201a;
        }

        public a c() {
            return new a(t.a0(this.f18201a));
        }

        public C0191a d(k kVar) {
            e(kVar, k.c.OPTIONAL);
            return this;
        }

        public C0191a e(k kVar, k.c cVar) {
            for (k.a<?> aVar : kVar.e()) {
                this.f18201a.p(aVar, cVar, kVar.a(aVar));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0191a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f18201a.r(a.Y(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0191a g(CaptureRequest.Key<ValueT> key, ValueT valuet, k.c cVar) {
            this.f18201a.p(a.Y(key), cVar, valuet);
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

    public int a0(int i5) {
        return ((Integer) m().g(f18194J, Integer.valueOf(i5))).intValue();
    }

    public CameraDevice.StateCallback b0(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) m().g(f18196L, stateCallback);
    }

    public String c0(String str) {
        return (String) m().g(f18200P, str);
    }

    public CameraCaptureSession.CaptureCallback d0(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) m().g(f18198N, captureCallback);
    }

    public CameraCaptureSession.StateCallback e0(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) m().g(f18197M, stateCallback);
    }

    public long f0(long j5) {
        return ((Long) m().g(f18195K, Long.valueOf(j5))).longValue();
    }
}
