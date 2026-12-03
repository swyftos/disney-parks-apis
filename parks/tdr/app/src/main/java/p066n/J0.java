package p066n;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class J0 implements E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C1235g1 f18415b;

    public J0(Context context) {
        this.f18415b = C1235g1.c(context);
    }

    @Override // androidx.camera.core.impl.E
    public k a(E.b bVar, int i5) {
        s sVarB0 = s.b0();
        w.b bVar2 = new w.b();
        bVar2.w(T1.b(bVar, i5));
        sVarB0.r(D.f7396x, bVar2.o());
        sVarB0.r(D.f7398z, I0.f18406a);
        i.a aVar = new i.a();
        aVar.u(T1.a(bVar, i5));
        sVarB0.r(D.f7397y, aVar.h());
        sVarB0.r(D.f7388A, bVar == E.b.IMAGE_CAPTURE ? C1270s1.f18843c : U.f18569a);
        if (bVar == E.b.PREVIEW) {
            sVarB0.r(q.f7526t, this.f18415b.f());
        }
        sVarB0.r(q.f7521o, Integer.valueOf(this.f18415b.d(true).getRotation()));
        if (bVar == E.b.VIDEO_CAPTURE || bVar == E.b.STREAM_SHARING) {
            sVarB0.r(D.f7391D, Boolean.TRUE);
        }
        return t.a0(sVarB0);
    }
}
