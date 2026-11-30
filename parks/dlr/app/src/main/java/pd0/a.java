package pd0;

import com.google.zxing.d;
import com.google.zxing.e;
import com.google.zxing.h;
import com.google.zxing.m;
import com.google.zxing.p;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import id0.b;
import java.util.Map;
import qd0.c;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class a implements p {
    private static final t[] b = new t[0];
    private final c a = new c();

    private static b c(b bVar) throws m {
        int[] iArrH = bVar.h();
        if (iArrH == null) {
            throw m.a();
        }
        int i = iArrH[0];
        int i2 = iArrH[1];
        int i3 = iArrH[2];
        int i4 = iArrH[3];
        b bVar2 = new b(30, 33);
        for (int i5 = 0; i5 < 33; i5++) {
            int iMin = Math.min((((i5 * i4) + (i4 / 2)) / 33) + i2, i4 - 1);
            for (int i6 = 0; i6 < 30; i6++) {
                if (bVar.f(Math.min((((i6 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30, i3 - 1) + i, iMin)) {
                    bVar2.r(i6, i5);
                }
            }
        }
        return bVar2;
    }

    @Override // com.google.zxing.p
    public r a(com.google.zxing.c cVar, Map<e, ?> map) throws m, d, h {
        id0.e eVarB = this.a.b(c(cVar.a()), map);
        r rVar = new r(eVarB.k(), eVarB.g(), b, com.google.zxing.a.MAXICODE);
        rVar.i(s.ERRORS_CORRECTED, eVarB.d());
        String strB = eVarB.b();
        if (strB != null) {
            rVar.i(s.ERROR_CORRECTION_LEVEL, strB);
        }
        return rVar;
    }

    @Override // com.google.zxing.p
    public r b(com.google.zxing.c cVar) throws m, d, h {
        return a(cVar, null);
    }

    @Override // com.google.zxing.p
    public void reset() {
    }
}
