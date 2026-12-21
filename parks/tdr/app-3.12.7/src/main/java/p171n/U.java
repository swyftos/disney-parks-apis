package p171n;

import androidx.camera.core.impl.D;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.t;
import p158m.a;

/* JADX INFO: compiled from: Camera2CaptureOptionUnpacker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class U implements i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final U f48317a = new U();

    U() {
    }

    @Override // androidx.camera.core.impl.i.b
    public void a(D<?> d10, i.a aVar) {
        i iVarS = d10.s(null);
        k kVarZ = t.Z();
        int iK = i.b().k();
        if (iVarS != null) {
            iK = iVarS.k();
            aVar.a(iVarS.c());
            kVarZ = iVarS.g();
        }
        aVar.r(kVarZ);
        a aVar2 = new a(d10);
        aVar.u(aVar2.a0(iK));
        aVar.c(S0.f(aVar2.d0(T.c())));
        aVar.e(aVar2.Z());
    }
}
