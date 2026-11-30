package ue0;

import ce0.g;
import com.google.zxing.qrcode.decoder.e;
import com.google.zxing.qrcode.decoder.i;
import java.util.List;
import java.util.Map;
import vd0.c;
import vd0.d;
import vd0.h;
import vd0.m;
import vd0.o;
import vd0.q;
import vd0.r;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class a implements o {
    private static final s[] b = new s[0];
    private final e a = new e();

    private static ce0.b c(ce0.b bVar) throws m {
        int[] iArrM = bVar.m();
        int[] iArrH = bVar.h();
        if (iArrM == null || iArrH == null) {
            throw m.a();
        }
        float fD = d(iArrM, bVar);
        int i = iArrM[1];
        int i2 = iArrH[1];
        int i3 = iArrM[0];
        int i4 = iArrH[0];
        if (i3 >= i4 || i >= i2) {
            throw m.a();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= bVar.n()) {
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
        ce0.b bVar2 = new ce0.b(iRound, iRound2);
        for (int i11 = 0; i11 < iRound2; i11++) {
            int i12 = ((int) (i11 * fD)) + i7;
            for (int i13 = 0; i13 < iRound; i13++) {
                if (bVar.g(((int) (i13 * fD)) + i8, i12)) {
                    bVar2.s(i13, i11);
                }
            }
        }
        return bVar2;
    }

    private static float d(int[] iArr, ce0.b bVar) throws m {
        int iK = bVar.k();
        int iN = bVar.n();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < iN && i2 < iK) {
            if (z != bVar.g(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == iN || i2 == iK) {
            throw m.a();
        }
        return (i - iArr[0]) / 7.0f;
    }

    @Override // vd0.o
    public final q a(c cVar, Map<vd0.e, ?> map) throws h, d, m {
        ce0.e eVarB;
        s[] sVarArrB;
        if (map == null || !map.containsKey(vd0.e.PURE_BARCODE)) {
            g gVarE = new ve0.c(cVar.a()).e(map);
            eVarB = this.a.b(gVarE.a(), map);
            sVarArrB = gVarE.b();
        } else {
            eVarB = this.a.b(c(cVar.a()), map);
            sVarArrB = b;
        }
        if (eVarB.f() instanceof i) {
            ((i) eVarB.f()).a(sVarArrB);
        }
        q qVar = new q(eVarB.k(), eVarB.g(), sVarArrB, vd0.a.QR_CODE);
        List<byte[]> listA = eVarB.a();
        if (listA != null) {
            qVar.h(r.BYTE_SEGMENTS, listA);
        }
        String strB = eVarB.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        if (eVarB.l()) {
            qVar.h(r.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(eVarB.i()));
            qVar.h(r.STRUCTURED_APPEND_PARITY, Integer.valueOf(eVarB.h()));
        }
        qVar.h(r.ERRORS_CORRECTED, eVarB.d());
        qVar.h(r.SYMBOLOGY_IDENTIFIER, "]Q" + eVarB.j());
        return qVar;
    }

    @Override // vd0.o
    public q b(c cVar) throws h, d, m {
        return a(cVar, null);
    }

    @Override // vd0.o
    public void reset() {
    }
}
