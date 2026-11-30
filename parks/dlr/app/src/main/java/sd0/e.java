package sd0;

import com.google.zxing.m;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import com.google.zxing.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class e extends a {
    private static final int[] i = {1, 10, 34, 70, 126};
    private static final int[] j = {4, 20, 48, 81};
    private static final int[] k = {0, 161, 961, 2015, 2715};
    private static final int[] l = {0, 336, 1036, 1516};
    private static final int[] m = {8, 6, 4, 3, 1};
    private static final int[] n = {2, 4, 6, 8};
    private static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    private final List<d> g = new ArrayList();
    private final List<d> h = new ArrayList();

    private static void r(Collection<d> collection, d dVar) {
        if (dVar == null) {
            return;
        }
        for (d dVar2 : collection) {
            if (dVar2.b() == dVar.b()) {
                dVar2.e();
                return;
            }
        }
        collection.add(dVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[PHI: r6 r7
  0x0025: PHI (r6v7 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0025: PHI (r7v11 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[PHI: r6 r7
  0x002a: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002a: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r6 r7
  0x002d: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    private void s(boolean z, int i2) throws m {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iD = jd0.a.d(m());
        int iD2 = jd0.a.d(k());
        boolean z6 = true;
        if (z) {
            if (iD > 12) {
                z3 = true;
                z2 = false;
            } else if (iD < 4) {
                z2 = true;
                z3 = false;
            } else {
                z2 = false;
                z3 = false;
            }
            if (iD2 > 12) {
                z5 = true;
                z4 = false;
            } else if (iD2 < 4) {
                z4 = true;
                z5 = false;
            } else {
                z4 = false;
                z5 = false;
            }
        } else {
            if (iD > 11) {
                z3 = true;
                z2 = false;
            } else if (iD < 5) {
                z2 = true;
                z3 = false;
            } else {
                z2 = false;
                z3 = false;
            }
            if (iD2 > 10) {
                z5 = true;
                z4 = false;
            } else if (iD2 < 4) {
                z4 = true;
                z5 = false;
            } else {
                z4 = false;
                z5 = false;
            }
        }
        int i3 = (iD + iD2) - i2;
        boolean z7 = (iD & 1) == z;
        boolean z8 = (iD2 & 1) == 1;
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw m.a();
                }
                if (z7) {
                    if (z8) {
                        throw m.a();
                    }
                    z3 = true;
                } else {
                    if (!z8) {
                        throw m.a();
                    }
                    z5 = true;
                }
            } else if (z7) {
                if (!z8) {
                    throw m.a();
                }
                if (iD < iD2) {
                    z5 = true;
                } else {
                    z4 = true;
                    z3 = true;
                }
            } else if (z8) {
                throw m.a();
            }
            z6 = z2;
        } else if (z7) {
            if (z8) {
                throw m.a();
            }
        } else {
            if (!z8) {
                throw m.a();
            }
            z4 = true;
            z6 = z2;
        }
        if (z6) {
            if (z3) {
                throw m.a();
            }
            a.o(m(), n());
        }
        if (z3) {
            a.h(m(), n());
        }
        if (z4) {
            if (z5) {
                throw m.a();
            }
            a.o(k(), n());
        }
        if (z5) {
            a.h(k(), l());
        }
    }

    private static boolean t(d dVar, d dVar2) {
        int iA = (dVar.a() + (dVar2.a() * 16)) % 79;
        int iC = (dVar.d().c() * 9) + dVar2.d().c();
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        return iA == iC;
    }

    private static r u(d dVar, d dVar2) {
        String strValueOf = String.valueOf((((long) dVar.b()) * 4537077) + ((long) dVar2.b()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i2 = 0;
        for (int i3 = 0; i3 < 13; i3++) {
            int iCharAt = sb.charAt(i3) - '0';
            if ((i3 & 1) == 0) {
                iCharAt *= 3;
            }
            i2 += iCharAt;
        }
        int i4 = 10 - (i2 % 10);
        if (i4 == 10) {
            i4 = 0;
        }
        sb.append(i4);
        t[] tVarArrA = dVar.d().a();
        t[] tVarArrA2 = dVar2.d().a();
        r rVar = new r(sb.toString(), null, new t[]{tVarArrA[0], tVarArrA[1], tVarArrA2[0], tVarArrA2[1]}, com.google.zxing.a.RSS_14);
        rVar.i(s.SYMBOLOGY_IDENTIFIER, "]e0");
        return rVar;
    }

    private b v(id0.a aVar, c cVar, boolean z) throws m {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z) {
            rd0.r.g(aVar, cVar.b()[0], iArrI);
        } else {
            rd0.r.f(aVar, cVar.b()[1], iArrI);
            int i2 = 0;
            for (int length = iArrI.length - 1; i2 < length; length--) {
                int i3 = iArrI[i2];
                iArrI[i2] = iArrI[length];
                iArrI[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float fD = jd0.a.d(iArrI) / i4;
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i5 = 0; i5 < iArrI.length; i5++) {
            float f = iArrI[i5] / fD;
            int i6 = (int) (0.5f + f);
            if (i6 < 1) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                iArrM[i7] = i6;
                fArrN[i7] = f - i6;
            } else {
                iArrK[i7] = i6;
                fArrL[i7] = f - i6;
            }
        }
        s(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            int i10 = iArrM[length2];
            i8 = (i8 * 9) + i10;
            i9 += i10;
        }
        int i11 = 0;
        int i12 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            int i13 = iArrK[length3];
            i11 = (i11 * 9) + i13;
            i12 += i13;
        }
        int i14 = i8 + (i11 * 3);
        if (!z) {
            if ((i12 & 1) != 0 || i12 > 10 || i12 < 4) {
                throw m.a();
            }
            int i15 = (10 - i12) / 2;
            int i16 = n[i15];
            return new b((f.b(iArrK, 9 - i16, false) * j[i15]) + f.b(iArrM, i16, true) + l[i15], i14);
        }
        if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw m.a();
        }
        int i17 = (12 - i9) / 2;
        int i18 = m[i17];
        return new b((f.b(iArrM, i18, false) * i[i17]) + f.b(iArrK, 9 - i18, true) + k[i17], i14);
    }

    private d w(id0.a aVar, boolean z, int i2, Map<com.google.zxing.e, ?> map) {
        try {
            c cVarY = y(aVar, i2, z, x(aVar, z));
            u uVar = map == null ? null : (u) map.get(com.google.zxing.e.NEED_RESULT_POINT_CALLBACK);
            if (uVar != null) {
                int[] iArrB = cVarY.b();
                float fK = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z) {
                    fK = (aVar.k() - 1) - fK;
                }
                uVar.foundPossibleResultPoint(new t(fK, i2));
            }
            b bVarV = v(aVar, cVarY, true);
            b bVarV2 = v(aVar, cVarY, false);
            return new d((bVarV.b() * 1597) + bVarV2.b(), bVarV.a() + (bVarV2.a() * 4), cVarY);
        } catch (m unused) {
            return null;
        }
    }

    private int[] x(id0.a aVar, boolean z) throws m {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iK = aVar.k();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < iK) {
            z2 = !aVar.g(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i3 = 0;
        int i4 = i2;
        while (i2 < iK) {
            if (aVar.g(i2) != z2) {
                iArrJ[i3] = iArrJ[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else {
                    if (a.p(iArrJ)) {
                        return new int[]{i4, i2};
                    }
                    i4 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i3--;
                }
                iArrJ[i3] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw m.a();
    }

    private c y(id0.a aVar, int i2, boolean z, int[] iArr) throws m {
        int i3;
        boolean zG = aVar.g(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && zG != aVar.g(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int i6 = iArr[0] - i5;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i6;
        int iQ = a.q(iArrJ, o);
        int iK = iArr[1];
        if (z) {
            int iK2 = (aVar.k() - 1) - i5;
            iK = (aVar.k() - 1) - iK;
            i3 = iK2;
        } else {
            i3 = i5;
        }
        return new c(iQ, new int[]{i5, iArr[1]}, i3, iK, i2);
    }

    @Override // rd0.r
    public r c(int i2, id0.a aVar, Map<com.google.zxing.e, ?> map) throws m {
        r(this.g, w(aVar, false, i2, map));
        aVar.p();
        r(this.h, w(aVar, true, i2, map));
        aVar.p();
        for (d dVar : this.g) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.h) {
                    if (dVar2.c() > 1 && t(dVar, dVar2)) {
                        return u(dVar, dVar2);
                    }
                }
            }
        }
        throw m.a();
    }

    @Override // rd0.r, com.google.zxing.p
    public void reset() {
        this.g.clear();
        this.h.clear();
    }
}
