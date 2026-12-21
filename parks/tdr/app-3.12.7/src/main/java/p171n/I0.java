package p171n;

import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.w;
import p158m.a;
import p222r.o;

/* JADX INFO: compiled from: Camera2SessionOptionUnpacker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class I0 implements w.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final I0 f48154a = new I0();

    I0() {
    }

    @Override // androidx.camera.core.impl.w.e
    public void a(Size size, D<?> d10, w.b bVar) {
        w wVarO = d10.o(null);
        k kVarZ = t.Z();
        int iP = w.b().p();
        if (wVarO != null) {
            iP = wVarO.p();
            bVar.b(wVarO.c());
            bVar.d(wVarO.l());
            bVar.c(wVarO.j());
            kVarZ = wVarO.f();
        }
        bVar.s(kVarZ);
        if (d10 instanceof u) {
            o.b(size, bVar);
        }
        a aVar = new a(d10);
        bVar.w(aVar.a0(iP));
        bVar.f(aVar.b0(M0.b()));
        bVar.k(aVar.e0(L0.b()));
        bVar.e(S0.f(aVar.d0(T.c())));
        bVar.x(d10.x());
        bVar.v(d10.F());
        s sVarB0 = s.b0();
        sVarB0.r(a.f47665P, aVar.c0(null));
        sVarB0.r(a.f47660K, Long.valueOf(aVar.f0(-1L)));
        bVar.g(sVarB0);
        bVar.g(aVar.Z());
    }
}
