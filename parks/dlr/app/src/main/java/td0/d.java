package td0;

import com.google.zxing.e;
import com.google.zxing.h;
import com.google.zxing.m;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import com.looksery.sdk.touch.Gestures;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sd0.f;
import ud0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class d extends sd0.a {
    private static final int[] k = {7, 5, 4, 3, 1};
    private static final int[] l = {4, 20, 52, 104, 204};
    private static final int[] m = {0, 348, 1388, 2948, 3988};
    private static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    private static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, Gestures.TYPE_LONG_PRESS, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    private static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    private final List<b> g = new ArrayList(11);
    private final List<c> h = new ArrayList();
    private final int[] i = new int[2];
    private boolean j;

    private static boolean A(sd0.c cVar, boolean z, boolean z2) {
        return (cVar.c() == 0 && z && z2) ? false : true;
    }

    private static boolean B(Iterable<b> iterable, Iterable<c> iterable2) {
        for (c cVar : iterable2) {
            for (b bVar : iterable) {
                Iterator<b> it = cVar.a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (bVar.equals(it.next())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    private static boolean C(List<b> list) {
        for (int[] iArr : p) {
            if (list.size() <= iArr.length) {
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).a().c() == iArr[i]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private sd0.c D(id0.a aVar, int i, boolean z) {
        int iJ;
        int i2;
        int i3;
        if (z) {
            int i4 = this.i[0] - 1;
            while (i4 >= 0 && !aVar.g(i4)) {
                i4--;
            }
            int i5 = i4 + 1;
            int[] iArr = this.i;
            i3 = iArr[0] - i5;
            iJ = iArr[1];
            i2 = i5;
        } else {
            int[] iArr2 = this.i;
            int i6 = iArr2[0];
            iJ = aVar.j(iArr2[1] + 1);
            i2 = i6;
            i3 = iJ - this.i[1];
        }
        int i7 = iJ;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i3;
        try {
            return new sd0.c(sd0.a.q(iArrJ, n), new int[]{i2, i7}, i2, i7, i);
        } catch (m unused) {
            return null;
        }
    }

    private static void E(Collection<b> collection, Collection<c> collection2) {
        Iterator<c> it = collection2.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.a().size() != collection.size()) {
                Iterator<b> it2 = next.a().iterator();
                do {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    }
                } while (collection.contains(it2.next()));
            }
        }
    }

    private static void G(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    private void H(int i) {
        boolean zC = false;
        int i2 = 0;
        boolean zC2 = false;
        while (i2 < this.h.size()) {
            c cVar = this.h.get(i2);
            if (cVar.b() > i) {
                zC = cVar.c(this.g);
                break;
            } else {
                zC2 = cVar.c(this.g);
                i2++;
            }
        }
        if (zC || zC2 || B(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new c(this.g, i));
        E(this.g, this.h);
    }

    private void r(int i) throws m {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iD = jd0.a.d(m());
        int iD2 = jd0.a.d(k());
        boolean z5 = true;
        if (iD > 13) {
            z2 = true;
            z = false;
        } else if (iD < 4) {
            z = true;
            z2 = false;
        } else {
            z = false;
            z2 = false;
        }
        if (iD2 > 13) {
            z4 = true;
            z3 = false;
        } else if (iD2 < 4) {
            z3 = true;
            z4 = false;
        } else {
            z3 = false;
            z4 = false;
        }
        int i2 = (iD + iD2) - i;
        boolean z6 = (iD & 1) == 1;
        boolean z7 = (iD2 & 1) == 0;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw m.a();
                }
                if (z6) {
                    if (z7) {
                        throw m.a();
                    }
                    z2 = true;
                } else {
                    if (!z7) {
                        throw m.a();
                    }
                    z4 = true;
                }
            } else if (z6) {
                if (!z7) {
                    throw m.a();
                }
                if (iD < iD2) {
                    z4 = true;
                } else {
                    z3 = true;
                    z2 = true;
                }
            } else if (z7) {
                throw m.a();
            }
            z5 = z;
        } else if (z6) {
            if (z7) {
                throw m.a();
            }
        } else {
            if (!z7) {
                throw m.a();
            }
            z3 = true;
            z5 = z;
        }
        if (z5) {
            if (z2) {
                throw m.a();
            }
            sd0.a.o(m(), n());
        }
        if (z2) {
            sd0.a.h(m(), n());
        }
        if (z3) {
            if (z4) {
                throw m.a();
            }
            sd0.a.o(k(), n());
        }
        if (z4) {
            sd0.a.h(k(), l());
        }
    }

    private boolean s() {
        b bVar = this.g.get(0);
        sd0.b bVarB = bVar.b();
        sd0.b bVarC = bVar.c();
        if (bVarC == null) {
            return false;
        }
        int iA = bVarC.a();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            b bVar2 = this.g.get(i2);
            iA += bVar2.b().a();
            int i3 = i + 1;
            sd0.b bVarC2 = bVar2.c();
            if (bVarC2 != null) {
                iA += bVarC2.a();
                i += 2;
            } else {
                i = i3;
            }
        }
        return ((i + (-4)) * 211) + (iA % 211) == bVarB.b();
    }

    private List<b> t(List<c> list, int i) throws m {
        while (i < this.h.size()) {
            c cVar = this.h.get(i);
            this.g.clear();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(it.next().a());
            }
            this.g.addAll(cVar.a());
            if (C(this.g)) {
                if (this.s()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return this.t(arrayList, i + 1);
                } catch (m unused) {
                    continue;
                }
            }
            i++;
        }
        throw m.a();
    }

    private List<b> u(boolean z) {
        List<b> listT = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listT = t(new ArrayList(), 0);
        } catch (m unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listT;
    }

    static r v(List<b> list) throws m, h {
        String strD = j.a(a.a(list)).d();
        t[] tVarArrA = list.get(0).a().a();
        t[] tVarArrA2 = list.get(list.size() - 1).a().a();
        r rVar = new r(strD, null, new t[]{tVarArrA[0], tVarArrA[1], tVarArrA2[0], tVarArrA2[1]}, com.google.zxing.a.RSS_EXPANDED);
        rVar.i(s.SYMBOLOGY_IDENTIFIER, "]e0");
        return rVar;
    }

    private void y(id0.a aVar, List<b> list, int i) throws m {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iK = aVar.k();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).a().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < iK) {
            boolean zG = aVar.g(i);
            boolean z3 = !zG;
            if (zG) {
                z2 = z3;
                break;
            } else {
                i++;
                z2 = z3;
            }
        }
        int i2 = 0;
        boolean z4 = z2;
        int i3 = i;
        while (i < iK) {
            if (aVar.g(i) != z4) {
                iArrJ[i2] = iArrJ[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        G(iArrJ);
                    }
                    if (sd0.a.p(iArrJ)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        G(iArrJ);
                    }
                    i3 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArrJ[i2] = 1;
                z4 = !z4;
            }
            i++;
        }
        throw m.a();
    }

    private static int z(id0.a aVar, int i) {
        return aVar.g(i) ? aVar.i(aVar.j(i)) : aVar.j(aVar.i(i));
    }

    b F(id0.a aVar, List<b> list, int i) throws m {
        sd0.c cVarD;
        sd0.b bVarW;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int iZ = -1;
        boolean z2 = true;
        do {
            y(aVar, list, iZ);
            cVarD = D(aVar, i, z);
            if (cVarD == null) {
                iZ = z(aVar, this.i[0]);
            } else {
                z2 = false;
            }
        } while (z2);
        sd0.b bVarW2 = w(aVar, cVarD, z, true);
        if (!list.isEmpty() && list.get(list.size() - 1).d()) {
            throw m.a();
        }
        try {
            bVarW = w(aVar, cVarD, z, false);
        } catch (m unused) {
            bVarW = null;
        }
        return new b(bVarW2, bVarW, cVarD);
    }

    @Override // rd0.r
    public r c(int i, id0.a aVar, Map<e, ?> map) throws m, h {
        this.g.clear();
        this.j = false;
        try {
            return v(x(i, aVar));
        } catch (m unused) {
            this.g.clear();
            this.j = true;
            return v(x(i, aVar));
        }
    }

    @Override // rd0.r, com.google.zxing.p
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    sd0.b w(id0.a aVar, sd0.c cVar, boolean z, boolean z2) throws m {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z2) {
            rd0.r.g(aVar, cVar.b()[0], iArrI);
        } else {
            rd0.r.f(aVar, cVar.b()[1], iArrI);
            int i = 0;
            for (int length = iArrI.length - 1; i < length; length--) {
                int i2 = iArrI[i];
                iArrI[i] = iArrI[length];
                iArrI[length] = i2;
                i++;
            }
        }
        float fD = jd0.a.d(iArrI) / 17;
        float f = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(fD - f) / f > 0.3f) {
            throw m.a();
        }
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i3 = 0; i3 < iArrI.length; i3++) {
            float f2 = (iArrI[i3] * 1.0f) / fD;
            int i4 = (int) (0.5f + f2);
            if (i4 < 1) {
                if (f2 < 0.3f) {
                    throw m.a();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f2 > 8.7f) {
                    throw m.a();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                iArrM[i5] = i4;
                fArrN[i5] = f2 - i4;
            } else {
                iArrK[i5] = i4;
                fArrL[i5] = f2 - i4;
            }
        }
        r(17);
        int iC = (((cVar.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            if (A(cVar, z, z2)) {
                i6 += iArrM[length2] * o[iC][length2 * 2];
            }
            i7 += iArrM[length2];
        }
        int i8 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            if (A(cVar, z, z2)) {
                i8 += iArrK[length3] * o[iC][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw m.a();
        }
        int i10 = (13 - i7) / 2;
        int i11 = k[i10];
        return new sd0.b((f.b(iArrM, i11, true) * l[i10]) + f.b(iArrK, 9 - i11, false) + m[i10], i9);
    }

    List<b> x(int i, id0.a aVar) throws m {
        boolean z = false;
        while (!z) {
            try {
                List<b> list = this.g;
                list.add(F(aVar, list, i));
            } catch (m e) {
                if (this.g.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (s()) {
            return this.g;
        }
        boolean zIsEmpty = this.h.isEmpty();
        H(i);
        if (!zIsEmpty) {
            List<b> listU = u(false);
            if (listU != null) {
                return listU;
            }
            List<b> listU2 = u(true);
            if (listU2 != null) {
                return listU2;
            }
        }
        throw m.a();
    }
}
