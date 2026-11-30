package ld0;

import com.google.zxing.c;
import com.google.zxing.e;
import com.google.zxing.h;
import com.google.zxing.m;
import com.google.zxing.p;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import id0.g;
import java.util.List;
import java.util.Map;
import md0.d;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class a implements p {
    private static final t[] b = new t[0];
    private final d a = new d();

    private static id0.b c(id0.b bVar) throws m {
        int[] iArrK = bVar.k();
        int[] iArrG = bVar.g();
        if (iArrK == null || iArrG == null) {
            throw m.a();
        }
        int iD = d(iArrK, bVar);
        int i = iArrK[1];
        int i2 = iArrG[1];
        int i3 = iArrK[0];
        int i4 = ((iArrG[0] - i3) + 1) / iD;
        int i5 = ((i2 - i) + 1) / iD;
        if (i4 <= 0 || i5 <= 0) {
            throw m.a();
        }
        int i6 = iD / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        id0.b bVar2 = new id0.b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * iD) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (bVar.f((i11 * iD) + i8, i10)) {
                    bVar2.r(i11, i9);
                }
            }
        }
        return bVar2;
    }

    private static int d(int[] iArr, id0.b bVar) throws m {
        int iL = bVar.l();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < iL && bVar.f(i, i2)) {
            i++;
        }
        if (i == iL) {
            throw m.a();
        }
        int i3 = i - iArr[0];
        if (i3 != 0) {
            return i3;
        }
        throw m.a();
    }

    @Override // com.google.zxing.p
    public r a(c cVar, Map<e, ?> map) throws m, com.google.zxing.d, h {
        id0.e eVarB;
        t[] tVarArrB;
        if (map == null || !map.containsKey(e.PURE_BARCODE)) {
            g gVarB = new nd0.a(cVar.a()).b();
            eVarB = this.a.b(gVarB.a());
            tVarArrB = gVarB.b();
        } else {
            eVarB = this.a.b(c(cVar.a()));
            tVarArrB = b;
        }
        r rVar = new r(eVarB.k(), eVarB.g(), tVarArrB, com.google.zxing.a.DATA_MATRIX);
        List<byte[]> listA = eVarB.a();
        if (listA != null) {
            rVar.i(s.BYTE_SEGMENTS, listA);
        }
        String strB = eVarB.b();
        if (strB != null) {
            rVar.i(s.ERROR_CORRECTION_LEVEL, strB);
        }
        rVar.i(s.ERRORS_CORRECTED, eVarB.d());
        rVar.i(s.SYMBOLOGY_IDENTIFIER, "]d" + eVarB.j());
        return rVar;
    }

    @Override // com.google.zxing.p
    public r b(c cVar) throws m, com.google.zxing.d, h {
        return a(cVar, null);
    }

    @Override // com.google.zxing.p
    public void reset() {
    }
}
