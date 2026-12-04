package p066n;

import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.w;
import p061m.a;
import p084r.o;

/* JADX INFO: compiled from: Camera2SessionOptionUnpacker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class I0 implements w.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final I0 f18406a = new I0();

    I0() {
    }

    @Override // androidx.camera.core.impl.w.e
    public void a(Size size, D<?> d5, w.b bVar) {
        w wVarO = d5.o(null);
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
        if (d5 instanceof u) {
            o.b(size, bVar);
        }
        a aVar = new a(d5);
        bVar.w(aVar.a0(iP));
        bVar.f(aVar.b0(M0.b()));
        bVar.k(aVar.e0(L0.b()));
        bVar.e(S0.f(aVar.d0(T.c())));
        bVar.x(d5.x());
        bVar.v(d5.F());
        s sVarB0 = s.b0();
        sVarB0.r(a.f18200P, aVar.c0(null));
        sVarB0.r(a.f18195K, Long.valueOf(aVar.f0(-1L)));
        bVar.g(sVarB0);
        bVar.g(aVar.Z());
    }
}
