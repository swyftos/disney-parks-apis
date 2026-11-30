package je0;

import ce0.b;
import java.util.Map;
import ke0.c;
import vd0.d;
import vd0.e;
import vd0.h;
import vd0.m;
import vd0.o;
import vd0.q;
import vd0.r;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a implements o {
    private static final s[] b = new s[0];
    private final c a = new c();

    private static b c(b bVar) throws m {
        int[] iArrJ = bVar.j();
        if (iArrJ == null) {
            throw m.a();
        }
        int i = iArrJ[0];
        int i2 = iArrJ[1];
        int i3 = iArrJ[2];
        int i4 = iArrJ[3];
        b bVar2 = new b(30, 33);
        for (int i5 = 0; i5 < 33; i5++) {
            int iMin = Math.min((((i5 * i4) + (i4 / 2)) / 33) + i2, i4 - 1);
            for (int i6 = 0; i6 < 30; i6++) {
                if (bVar.g(Math.min((((i6 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30, i3 - 1) + i, iMin)) {
                    bVar2.s(i6, i5);
                }
            }
        }
        return bVar2;
    }

    @Override // vd0.o
    public q a(vd0.c cVar, Map<e, ?> map) throws h, d, m {
        ce0.e eVarB = this.a.b(c(cVar.a()), map);
        q qVar = new q(eVarB.k(), eVarB.g(), b, vd0.a.MAXICODE);
        qVar.h(r.ERRORS_CORRECTED, eVarB.d());
        String strB = eVarB.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        return qVar;
    }

    @Override // vd0.o
    public q b(vd0.c cVar) throws h, d, m {
        return a(cVar, null);
    }

    @Override // vd0.o
    public void reset() {
    }
}
