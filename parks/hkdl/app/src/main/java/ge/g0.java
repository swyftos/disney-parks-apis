package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class g0 implements n0<je.d> {
    public static final g0 a = new g0();

    private g0() {
    }

    @Override // ge.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public je.d a(he.c cVar, float f) throws IOException {
        boolean z = cVar.M() == he.c.b.BEGIN_ARRAY;
        if (z) {
            cVar.b();
        }
        float fS = (float) cVar.s();
        float fS2 = (float) cVar.s();
        while (cVar.l()) {
            cVar.V();
        }
        if (z) {
            cVar.i();
        }
        return new je.d((fS / 100.0f) * f, (fS2 / 100.0f) * f);
    }
}
