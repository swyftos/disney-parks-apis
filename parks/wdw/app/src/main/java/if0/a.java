package if0;

import com.google.zxing.c;
import com.google.zxing.d;
import com.google.zxing.h;
import com.google.zxing.m;
import com.google.zxing.p;
import com.google.zxing.qrcode.decoder.e;
import com.google.zxing.qrcode.decoder.i;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import java.util.List;
import java.util.Map;
import qe0.g;

/* JADX INFO: loaded from: classes36.dex */
public class a implements p {
    private static final t[] b = new t[0];
    private final e a = new e();

    private static qe0.b c(qe0.b bVar) throws m {
        int[] iArrK = bVar.k();
        int[] iArrG = bVar.g();
        if (iArrK == null || iArrG == null) {
            throw m.a();
        }
        float fD = d(iArrK, bVar);
        int i = iArrK[1];
        int i2 = iArrG[1];
        int i3 = iArrK[0];
        int i4 = iArrG[0];
        if (i3 >= i4 || i >= i2) {
            throw m.a();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= bVar.m()) {
            throw m.a();
        }
        int iRound = Math.round(((i4 - i3) + 1) / fD);
        int iRound2 = Math.round((i5 + 1) / fD);
        if (iRound <= 0 || iRound2 <= 0) {
            throw m.a();
        }
        if (iRound2 != iRound) {
            throw m.a();
        }
        int i6 = (int) (fD / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((iRound - 1) * fD)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw m.a();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((iRound2 - 1) * fD)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw m.a();
            }
            i7 -= i10;
        }
        qe0.b bVar2 = new qe0.b(iRound, iRound2);
        for (int i11 = 0; i11 < iRound2; i11++) {
            int i12 = ((int) (i11 * fD)) + i7;
            for (int i13 = 0; i13 < iRound; i13++) {
                if (bVar.f(((int) (i13 * fD)) + i8, i12)) {
                    bVar2.r(i13, i11);
                }
            }
        }
        return bVar2;
    }

    private static float d(int[] iArr, qe0.b bVar) throws m {
        int i = bVar.i();
        int iM = bVar.m();
        int i2 = iArr[0];
        boolean z = true;
        int i3 = iArr[1];
        int i4 = 0;
        while (i2 < iM && i3 < i) {
            if (z != bVar.f(i2, i3)) {
                i4++;
                if (i4 == 5) {
                    break;
                }
                z = !z;
            }
            i2++;
            i3++;
        }
        if (i2 == iM || i3 == i) {
            throw m.a();
        }
        return (i2 - iArr[0]) / 7.0f;
    }

    @Override // com.google.zxing.p
    public final r a(c cVar, Map<com.google.zxing.e, ?> map) throws m, d, h {
        qe0.e eVarC;
        t[] tVarArrB;
        if (map == null || !map.containsKey(com.google.zxing.e.PURE_BARCODE)) {
            g gVarE = new jf0.c(cVar.a()).e(map);
            eVarC = this.a.c(gVarE.a(), map);
            tVarArrB = gVarE.b();
        } else {
            eVarC = this.a.c(c(cVar.a()), map);
            tVarArrB = b;
        }
        if (eVarC.f() instanceof i) {
            ((i) eVarC.f()).a(tVarArrB);
        }
        r rVar = new r(eVarC.k(), eVarC.g(), tVarArrB, com.google.zxing.a.QR_CODE);
        List<byte[]> listA = eVarC.a();
        if (listA != null) {
            rVar.i(s.BYTE_SEGMENTS, listA);
        }
        String strB = eVarC.b();
        if (strB != null) {
            rVar.i(s.ERROR_CORRECTION_LEVEL, strB);
        }
        if (eVarC.l()) {
            rVar.i(s.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(eVarC.i()));
            rVar.i(s.STRUCTURED_APPEND_PARITY, Integer.valueOf(eVarC.h()));
        }
        rVar.i(s.ERRORS_CORRECTED, eVarC.d());
        rVar.i(s.SYMBOLOGY_IDENTIFIER, "]Q" + eVarC.j());
        return rVar;
    }

    @Override // com.google.zxing.p
    public r b(c cVar) throws m, d, h {
        return a(cVar, null);
    }

    @Override // com.google.zxing.p
    public void reset() {
    }
}
