package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class g0 implements n0<qe.d> {
    public static final g0 a = new g0();

    private g0() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qe.d a(oe.c cVar, float f) throws IOException {
        boolean z = cVar.V() == oe.c.b.BEGIN_ARRAY;
        if (z) {
            cVar.b();
        }
        float fH = (float) cVar.H();
        float fH2 = (float) cVar.H();
        while (cVar.w()) {
            cVar.c0();
        }
        if (z) {
            cVar.q();
        }
        return new qe.d((fH / 100.0f) * f, (fH2 / 100.0f) * f);
    }
}
