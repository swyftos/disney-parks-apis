package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public class g0 implements n0<qe.d> {
    public static final g0 a = new g0();

    private g0() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qe.d a(oe.c cVar, float f) throws IOException {
        boolean z = cVar.X() == oe.c.b.BEGIN_ARRAY;
        if (z) {
            cVar.b();
        }
        float fK = (float) cVar.K();
        float fK2 = (float) cVar.K();
        while (cVar.F()) {
            cVar.j0();
        }
        if (z) {
            cVar.q();
        }
        return new qe.d((fK / 100.0f) * f, (fK2 / 100.0f) * f);
    }
}
