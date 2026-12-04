package p066n;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.t;
import p061m.a;

/* JADX INFO: compiled from: Camera2CaptureOptionUnpacker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class U implements i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final U f18569a = new U();

    U() {
    }

    @Override // androidx.camera.core.impl.i.b
    public void a(D<?> d5, i.a aVar) {
        i iVarS = d5.s(null);
        k kVarZ = t.Z();
        int iK = i.b().k();
        if (iVarS != null) {
            iK = iVarS.k();
            aVar.a(iVarS.c());
            kVarZ = iVarS.g();
        }
        aVar.r(kVarZ);
        a aVar2 = new a(d5);
        aVar.u(aVar2.a0(iK));
        aVar.c(S0.f(aVar2.d0(T.c())));
        aVar.e(aVar2.Z());
    }
}
