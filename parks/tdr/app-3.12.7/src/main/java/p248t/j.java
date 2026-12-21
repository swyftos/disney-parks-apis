package p248t;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v;
import p261u.InterfaceC5152y;

/* JADX INFO: compiled from: CaptureRequestOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements v {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final k f51715I;

    /* JADX INFO: compiled from: CaptureRequestOptions.java */
    public static final class a implements InterfaceC5152y<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f51716a = s.b0();

        public static /* synthetic */ boolean c(a aVar, k kVar, k.a aVar2) {
            aVar.a().p(aVar2, kVar.h(aVar2), kVar.a(aVar2));
            return true;
        }

        public static a e(final k kVar) {
            final a aVar = new a();
            kVar.c("camera2.captureRequest.option.", new k.b() { // from class: t.i
                @Override // androidx.camera.core.impl.k.b
                public final boolean a(k.a aVar2) {
                    return j.a.c(this.f51713a, kVar, aVar2);
                }
            });
            return aVar;
        }

        @Override // p261u.InterfaceC5152y
        public r a() {
            return this.f51716a;
        }

        public j d() {
            return new j(t.a0(this.f51716a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f51716a.r(p158m.a.Y(key), valuet);
            return this;
        }
    }

    public j(k kVar) {
        this.f51715I = kVar;
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f51715I;
    }
}
