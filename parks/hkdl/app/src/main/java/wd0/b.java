package wd0;

import java.util.List;
import java.util.Map;
import vd0.e;
import vd0.h;
import vd0.m;
import vd0.o;
import vd0.q;
import vd0.r;
import vd0.s;
import vd0.t;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b implements o {
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073 A[LOOP:0: B:36:0x0071->B:37:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    @Override // vd0.o
    public q a(vd0.c cVar, Map<e, ?> map) throws h, m {
        s[] sVarArrB;
        int iC;
        m mVar;
        s[] sVarArrB2;
        int iC2;
        h hVar;
        s[] sVarArr;
        q qVar;
        List<byte[]> listA;
        String strB;
        t tVar;
        yd0.a aVar = new yd0.a(cVar.a());
        ce0.e eVarC = null;
        try {
            a aVarA = aVar.a(false);
            sVarArrB = aVarA.b();
            try {
                iC = aVarA.c();
                try {
                    iC2 = iC;
                    hVar = null;
                    eVarC = new xd0.a().c(aVarA);
                    sVarArrB2 = sVarArrB;
                    mVar = null;
                } catch (h e) {
                    e = e;
                    iC2 = iC;
                    hVar = e;
                    sVarArrB2 = sVarArrB;
                    mVar = null;
                } catch (m e2) {
                    e = e2;
                    s[] sVarArr2 = sVarArrB;
                    mVar = e;
                    sVarArrB2 = sVarArr2;
                    iC2 = iC;
                    hVar = null;
                }
            } catch (h e3) {
                e = e3;
                iC = 0;
                iC2 = iC;
                hVar = e;
                sVarArrB2 = sVarArrB;
                mVar = null;
                if (eVarC == null) {
                    try {
                        a aVarA2 = aVar.a(true);
                        sVarArrB2 = aVarA2.b();
                        iC2 = aVarA2.c();
                        eVarC = new xd0.a().c(aVarA2);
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
                sVarArr = sVarArrB2;
                int i = iC2;
                if (map != null) {
                    for (s sVar : sVarArr) {
                        tVar.a(sVar);
                    }
                }
                qVar = new q(eVarC.k(), eVarC.g(), eVarC.e(), sVarArr, vd0.a.AZTEC, System.currentTimeMillis());
                listA = eVarC.a();
                if (listA != null) {
                    qVar.h(r.BYTE_SEGMENTS, listA);
                }
                strB = eVarC.b();
                if (strB != null) {
                    qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
                }
                qVar.h(r.ERRORS_CORRECTED, Integer.valueOf(i + eVarC.d().intValue()));
                qVar.h(r.SYMBOLOGY_IDENTIFIER, "]z" + eVarC.j());
                return qVar;
            } catch (m e5) {
                e = e5;
                iC = 0;
                s[] sVarArr3 = sVarArrB;
                mVar = e;
                sVarArrB2 = sVarArr3;
                iC2 = iC;
                hVar = null;
                if (eVarC == null) {
                    a aVarA3 = aVar.a(true);
                    sVarArrB2 = aVarA3.b();
                    iC2 = aVarA3.c();
                    eVarC = new xd0.a().c(aVarA3);
                }
                sVarArr = sVarArrB2;
                int i2 = iC2;
                if (map != null) {
                    while (i < r0) {
                        tVar.a(sVar);
                    }
                }
                qVar = new q(eVarC.k(), eVarC.g(), eVarC.e(), sVarArr, vd0.a.AZTEC, System.currentTimeMillis());
                listA = eVarC.a();
                if (listA != null) {
                    qVar.h(r.BYTE_SEGMENTS, listA);
                }
                strB = eVarC.b();
                if (strB != null) {
                    qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
                }
                qVar.h(r.ERRORS_CORRECTED, Integer.valueOf(i2 + eVarC.d().intValue()));
                qVar.h(r.SYMBOLOGY_IDENTIFIER, "]z" + eVarC.j());
                return qVar;
            }
        } catch (h e6) {
            e = e6;
            sVarArrB = null;
        } catch (m e7) {
            e = e7;
            sVarArrB = null;
        }
        if (eVarC == null) {
            a aVarA4 = aVar.a(true);
            sVarArrB2 = aVarA4.b();
            iC2 = aVarA4.c();
            eVarC = new xd0.a().c(aVarA4);
        }
        sVarArr = sVarArrB2;
        int i3 = iC2;
        if (map != null && (tVar = (t) map.get(e.NEED_RESULT_POINT_CALLBACK)) != null) {
            while (i < r0) {
                tVar.a(sVar);
            }
        }
        qVar = new q(eVarC.k(), eVarC.g(), eVarC.e(), sVarArr, vd0.a.AZTEC, System.currentTimeMillis());
        listA = eVarC.a();
        if (listA != null) {
            qVar.h(r.BYTE_SEGMENTS, listA);
        }
        strB = eVarC.b();
        if (strB != null) {
            qVar.h(r.ERROR_CORRECTION_LEVEL, strB);
        }
        qVar.h(r.ERRORS_CORRECTED, Integer.valueOf(i3 + eVarC.d().intValue()));
        qVar.h(r.SYMBOLOGY_IDENTIFIER, "]z" + eVarC.j());
        return qVar;
    }

    @Override // vd0.o
    public q b(vd0.c cVar) throws h, m {
        return a(cVar, null);
    }

    @Override // vd0.o
    public void reset() {
    }
}
