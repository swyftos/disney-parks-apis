package p171n;

import android.content.Context;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.w;

/* JADX INFO: compiled from: Camera2UseCaseConfigFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class J0 implements E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C4581g1 f48163b;

    public J0(Context context) {
        this.f48163b = C4581g1.c(context);
    }

    @Override // androidx.camera.core.impl.E
    public k a(E.b bVar, int i10) {
        s sVarB0 = s.b0();
        w.b bVar2 = new w.b();
        bVar2.w(T1.b(bVar, i10));
        sVarB0.r(D.f16748x, bVar2.o());
        sVarB0.r(D.f16750z, I0.f48154a);
        i.a aVar = new i.a();
        aVar.u(T1.a(bVar, i10));
        sVarB0.r(D.f16749y, aVar.h());
        sVarB0.r(D.f16740A, bVar == E.b.IMAGE_CAPTURE ? C4616s1.f48591c : U.f48317a);
        if (bVar == E.b.PREVIEW) {
            sVarB0.r(q.f16878t, this.f48163b.f());
        }
        sVarB0.r(q.f16873o, Integer.valueOf(this.f48163b.d(true).getRotation()));
        if (bVar == E.b.VIDEO_CAPTURE || bVar == E.b.STREAM_SHARING) {
            sVarB0.r(D.f16743D, Boolean.TRUE);
        }
        return t.a0(sVarB0);
    }
}
