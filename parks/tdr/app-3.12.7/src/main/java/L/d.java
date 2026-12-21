package L;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v;

/* JADX INFO: compiled from: RequestOptionConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements v {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private k f5084I;

    /* JADX INFO: compiled from: RequestOptionConfig.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f5085a = s.b0();

        public d a() {
            return new d(t.a0(this.f5085a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> b b(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f5085a.r(d.Y(key), valuet);
            return this;
        }
    }

    static k.a<Object> Y(CaptureRequest.Key<?> key) {
        return k.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f5084I;
    }

    private d(k kVar) {
        this.f5084I = kVar;
    }
}
