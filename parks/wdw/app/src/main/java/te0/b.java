package te0;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.google.zxing.f;
import com.google.zxing.g;
import com.google.zxing.v;
import java.nio.charset.Charset;
import java.util.Map;
import we0.e;
import we0.i;
import we0.j;
import we0.k;
import we0.l;
import we0.m;

/* JADX INFO: loaded from: classes36.dex */
public final class b implements v {
    private static qe0.b b(kf0.b bVar, int i, int i2) {
        qe0.b bVar2;
        int iE = bVar.e();
        int iD = bVar.d();
        int iMax = Math.max(i, iE);
        int iMax2 = Math.max(i2, iD);
        int iMin = Math.min(iMax / iE, iMax2 / iD);
        int i3 = (iMax - (iE * iMin)) / 2;
        int i4 = (iMax2 - (iD * iMin)) / 2;
        if (i2 < iD || i < iE) {
            bVar2 = new qe0.b(iE, iD);
            i3 = 0;
            i4 = 0;
        } else {
            bVar2 = new qe0.b(i, i2);
        }
        bVar2.b();
        int i5 = 0;
        while (i5 < iD) {
            int i6 = i3;
            int i7 = 0;
            while (i7 < iE) {
                if (bVar.b(i7, i5) == 1) {
                    bVar2.s(i6, i4, iMin, iMin);
                }
                i7++;
                i6 += iMin;
            }
            i5++;
            i4 += iMin;
        }
        return bVar2;
    }

    private static qe0.b c(e eVar, l lVar, int i, int i2) {
        int iH = lVar.h();
        int iG = lVar.g();
        kf0.b bVar = new kf0.b(lVar.j(), lVar.i());
        int i3 = 0;
        for (int i4 = 0; i4 < iG; i4++) {
            if (i4 % lVar.e == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < lVar.j(); i6++) {
                    bVar.g(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < iH; i8++) {
                if (i8 % lVar.d == 0) {
                    bVar.g(i7, i3, true);
                    i7++;
                }
                bVar.g(i7, i3, eVar.e(i8, i4));
                int i9 = i7 + 1;
                int i10 = lVar.d;
                if (i8 % i10 == i10 - 1) {
                    bVar.g(i9, i3, i4 % 2 == 0);
                    i7 += 2;
                } else {
                    i7 = i9;
                }
            }
            int i11 = i3 + 1;
            int i12 = lVar.e;
            if (i4 % i12 == i12 - 1) {
                int i13 = 0;
                for (int i14 = 0; i14 < lVar.j(); i14++) {
                    bVar.g(i13, i11, true);
                    i13++;
                }
                i3 += 2;
            } else {
                i3 = i11;
            }
        }
        return b(bVar, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    @Override // com.google.zxing.v
    public qe0.b a(String str, com.google.zxing.a aVar, int i, int i2, Map<g, ?> map) {
        f fVar;
        f fVar2;
        String strB;
        g gVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.zxing.a.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + aVar);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + Constants.X_CHARACTER + i2);
        }
        m mVar = m.FORCE_NONE;
        if (map != null) {
            m mVar2 = (m) map.get(g.DATA_MATRIX_SHAPE);
            if (mVar2 != null) {
                mVar = mVar2;
            }
            fVar = (f) map.get(g.MIN_SIZE);
            if (fVar == null) {
                fVar = null;
            }
            fVar2 = (f) map.get(g.MAX_SIZE);
            if (fVar2 == null) {
                fVar2 = null;
            }
        } else {
            fVar = null;
            fVar2 = null;
        }
        boolean z = false;
        if (map != null) {
            g gVar2 = g.DATA_MATRIX_COMPACT;
            if (map.containsKey(gVar2) && Boolean.parseBoolean(map.get(gVar2).toString())) {
                g gVar3 = g.GS1_FORMAT;
                if (map.containsKey(gVar3) && Boolean.parseBoolean(map.get(gVar3).toString())) {
                    z = true;
                }
                g gVar4 = g.CHARACTER_SET;
                strB = k.h(str, map.containsKey(gVar4) ? Charset.forName(map.get(gVar4).toString()) : null, z ? 29 : -1, mVar);
            } else {
                if (map != null) {
                    gVar = g.FORCE_C40;
                    if (map.containsKey(gVar) && Boolean.parseBoolean(map.get(gVar).toString())) {
                        z = true;
                    }
                }
                strB = j.b(str, mVar, fVar, fVar2, z);
            }
        } else {
            if (map != null) {
                gVar = g.FORCE_C40;
                if (map.containsKey(gVar)) {
                    z = true;
                }
            }
            strB = j.b(str, mVar, fVar, fVar2, z);
        }
        l lVarL = l.l(strB.length(), mVar, fVar, fVar2, true);
        e eVar = new e(i.b(strB, lVarL), lVarL.h(), lVarL.g());
        eVar.h();
        return c(eVar, lVarL, i, i2);
    }
}
