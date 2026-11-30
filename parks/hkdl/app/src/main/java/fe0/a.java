package fe0;

import ce0.g;
import ge0.d;
import java.util.List;
import java.util.Map;
import vd0.c;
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
    private final d a = new d();

    private static ce0.b c(ce0.b bVar) throws m {
        int[] iArrM = bVar.m();
        int[] iArrH = bVar.h();
        if (iArrM == null || iArrH == null) {
            throw m.a();
        }
        int iD = d(iArrM, bVar);
        int i = iArrM[1];
        int i2 = iArrH[1];
        int i3 = iArrM[0];
        int i4 = ((iArrH[0] - i3) + 1) / iD;
        int i5 = ((i2 - i) + 1) / iD;
        if (i4 <= 0 || i5 <= 0) {
            throw m.a();
        }
        int i6 = iD / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        ce0.b bVar2 = new ce0.b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * iD) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (bVar.g((i11 * iD) + i8, i10)) {
                    bVar2.s(i11, i9);
                }
            }
        }
        return bVar2;
    }

    private static int d(int[] iArr, ce0.b bVar) throws m {
        int iN = bVar.n();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < iN && bVar.g(i, i2)) {
            i++;
        }
        if (i == iN) {
            throw m.a();
        }
        int i3 = i - iArr[0];
        if (i3 != 0) {
            return i3;
        }
        throw m.a();
    }

    @Override // vd0.o
    public q a(c cVar, Map<e, ?> map) throws h, vd0.d, m {
        ce0.e eVarB;
        s[] sVarArrB;
        if (map == null || !map.containsKey(e.PURE_BARCODE)) {
            g gVarB = new he0.a(cVar.a()).b();
            eVarB = this.a.b(gVarB.a());
            sVarArrB = gVarB.b();
        } else {
            eVarB = this.a.b(c(cVar.a()));
            sVarArrB = b;
        }
        q qVar = new q(eVarB.k(), eVarB.g(), sVarArrB, vd0.a.DATA_MATRIX);
        List<byte[]> listA = eVarB.a();
        if (listA != null) {
            qVar.h(r.BYTE_SEGMENTS, listA);
        }
        String strB = eVarB.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        qVar.h(r.ERRORS_CORRECTED, eVarB.d());
        qVar.h(r.SYMBOLOGY_IDENTIFIER, "]d" + eVarB.j());
        return qVar;
    }

    @Override // vd0.o
    public q b(c cVar) throws h, vd0.d, m {
        return a(cVar, null);
    }

    @Override // vd0.o
    public void reset() {
    }
}
