package p094t;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v;
import p098u.InterfaceC1403y;

/* JADX INFO: compiled from: CaptureRequestOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements v {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final k f19838I;

    /* JADX INFO: compiled from: CaptureRequestOptions.java */
    public static final class a implements InterfaceC1403y<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f19839a = s.b0();

        public static /* synthetic */ boolean c(a aVar, k kVar, k.a aVar2) {
            aVar.a().p(aVar2, kVar.h(aVar2), kVar.a(aVar2));
            return true;
        }

        public static a e(final k kVar) {
            final a aVar = new a();
            kVar.c("camera2.captureRequest.option.", new k.b() { // from class: t.i
                @Override // androidx.camera.core.impl.k.b
                public final boolean a(k.a aVar2) {
                    return j.a.c(this.f19836a, kVar, aVar2);
                }
            });
            return aVar;
        }

        @Override // p098u.InterfaceC1403y
        public r a() {
            return this.f19839a;
        }

        public j d() {
            return new j(t.a0(this.f19839a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f19839a.r(p061m.a.Y(key), valuet);
            return this;
        }
    }

    public j(k kVar) {
        this.f19838I = kVar;
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.f19838I;
    }
}
