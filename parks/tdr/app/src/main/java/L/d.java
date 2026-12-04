package L;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v;

/* JADX INFO: compiled from: RequestOptionConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements v {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private k f2678I;

    /* JADX INFO: compiled from: RequestOptionConfig.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f2679a = s.b0();

        public d a() {
            return new d(t.a0(this.f2679a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> b b(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f2679a.r(d.Y(key), valuet);
            return this;
        }
    }

    static k.a<Object> Y(CaptureRequest.Key<?> key) {
        return k.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f2678I;
    }

    private d(k kVar) {
        this.f2678I = kVar;
    }
}
