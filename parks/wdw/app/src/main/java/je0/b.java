package je0;

import com.google.zxing.e;
import com.google.zxing.h;
import com.google.zxing.m;
import com.google.zxing.p;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import com.google.zxing.u;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
public final class b implements p {
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073 A[LOOP:0: B:36:0x0071->B:37:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    @Override // com.google.zxing.p
    public r a(com.google.zxing.c cVar, Map<e, ?> map) throws m, h {
        t[] tVarArrB;
        int iC;
        m mVar;
        t[] tVarArrB2;
        int iC2;
        h hVar;
        t[] tVarArr;
        r rVar;
        List<byte[]> listA;
        String strB;
        u uVar;
        le0.a aVar = new le0.a(cVar.a());
        qe0.e eVarC = null;
        try {
            a aVarA = aVar.a(false);
            tVarArrB = aVarA.b();
            try {
                iC = aVarA.c();
                try {
                    iC2 = iC;
                    hVar = null;
                    eVarC = new ke0.a().c(aVarA);
                    tVarArrB2 = tVarArrB;
                    mVar = null;
                } catch (h e) {
                    e = e;
                    iC2 = iC;
                    hVar = e;
                    tVarArrB2 = tVarArrB;
                    mVar = null;
                } catch (m e2) {
                    e = e2;
                    t[] tVarArr2 = tVarArrB;
                    mVar = e;
                    tVarArrB2 = tVarArr2;
                    iC2 = iC;
                    hVar = null;
                }
            } catch (h e3) {
                e = e3;
                iC = 0;
                iC2 = iC;
                hVar = e;
                tVarArrB2 = tVarArrB;
                mVar = null;
                if (eVarC == null) {
                    try {
                        a aVarA2 = aVar.a(true);
                        tVarArrB2 = aVarA2.b();
                        iC2 = aVarA2.c();
                        eVarC = new ke0.a().c(aVarA2);
                    } catch (h | m e4) {
                        if (mVar != null) {
                            throw mVar;
                        }
                        if (hVar != null) {
                            throw hVar;
                        }
                        throw e4;
                    }
                }
                tVarArr = tVarArrB2;
                int i = iC2;
                if (map != null) {
                    for (t tVar : tVarArr) {
                        uVar.foundPossibleResultPoint(tVar);
                    }
                }
                rVar = new r(eVarC.k(), eVarC.g(), eVarC.e(), tVarArr, com.google.zxing.a.AZTEC, System.currentTimeMillis());
                listA = eVarC.a();
                if (listA != null) {
                    rVar.i(s.BYTE_SEGMENTS, listA);
                }
                strB = eVarC.b();
                if (strB != null) {
                    rVar.i(s.ERROR_CORRECTION_LEVEL, strB);
                }
                rVar.i(s.ERRORS_CORRECTED, Integer.valueOf(i + eVarC.d().intValue()));
                rVar.i(s.SYMBOLOGY_IDENTIFIER, "]z" + eVarC.j());
                return rVar;
            } catch (m e5) {
                e = e5;
                iC = 0;
                t[] tVarArr3 = tVarArrB;
                mVar = e;
                tVarArrB2 = tVarArr3;
                iC2 = iC;
                hVar = null;
                if (eVarC == null) {
                    a aVarA3 = aVar.a(true);
                    tVarArrB2 = aVarA3.b();
                    iC2 = aVarA3.c();
                    eVarC = new ke0.a().c(aVarA3);
                }
                tVarArr = tVarArrB2;
                int i2 = iC2;
                if (map != null) {
                    while (i < r0) {
                        uVar.foundPossibleResultPoint(tVar);
                    }
                }
                rVar = new r(eVarC.k(), eVarC.g(), eVarC.e(), tVarArr, com.google.zxing.a.AZTEC, System.currentTimeMillis());
                listA = eVarC.a();
                if (listA != null) {
                    rVar.i(s.BYTE_SEGMENTS, listA);
                }
                strB = eVarC.b();
                if (strB != null) {
                    rVar.i(s.ERROR_CORRECTION_LEVEL, strB);
                }
                rVar.i(s.ERRORS_CORRECTED, Integer.valueOf(i2 + eVarC.d().intValue()));
                rVar.i(s.SYMBOLOGY_IDENTIFIER, "]z" + eVarC.j());
                return rVar;
            }
        } catch (h e6) {
            e = e6;
            tVarArrB = null;
        } catch (m e7) {
            e = e7;
            tVarArrB = null;
        }
        if (eVarC == null) {
            a aVarA4 = aVar.a(true);
            tVarArrB2 = aVarA4.b();
            iC2 = aVarA4.c();
            eVarC = new ke0.a().c(aVarA4);
        }
        tVarArr = tVarArrB2;
        int i3 = iC2;
        if (map != null && (uVar = (u) map.get(e.NEED_RESULT_POINT_CALLBACK)) != null) {
            while (i < r0) {
                uVar.foundPossibleResultPoint(tVar);
            }
        }
        rVar = new r(eVarC.k(), eVarC.g(), eVarC.e(), tVarArr, com.google.zxing.a.AZTEC, System.currentTimeMillis());
        listA = eVarC.a();
        if (listA != null) {
            rVar.i(s.BYTE_SEGMENTS, listA);
        }
        strB = eVarC.b();
        if (strB != null) {
            rVar.i(s.ERROR_CORRECTION_LEVEL, strB);
        }
        rVar.i(s.ERRORS_CORRECTED, Integer.valueOf(i3 + eVarC.d().intValue()));
        rVar.i(s.SYMBOLOGY_IDENTIFIER, "]z" + eVarC.j());
        return rVar;
    }

    @Override // com.google.zxing.p
    public r b(com.google.zxing.c cVar) throws m, h {
        return a(cVar, null);
    }

    @Override // com.google.zxing.p
    public void reset() {
    }
}
