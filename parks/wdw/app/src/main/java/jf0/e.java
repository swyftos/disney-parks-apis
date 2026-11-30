package jf0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.google.zxing.m;
import com.google.zxing.t;
import com.google.zxing.u;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
public class e {
    private static final b f = new b();
    private final qe0.b a;
    private boolean c;
    private final u e;
    private final List<d> b = new ArrayList();
    private final int[] d = new int[5];

    private static final class b implements Comparator<d>, Serializable {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return Float.compare(dVar.i(), dVar2.i());
        }
    }

    public e(qe0.b bVar, u uVar) {
        this.a = bVar;
        this.e = uVar;
    }

    private static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    private boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] iArrK = k();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.a.f(i2 - i6, i - i6)) {
            iArrK[2] = iArrK[2] + 1;
            i6++;
        }
        if (iArrK[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.a.f(i2 - i6, i - i6)) {
            iArrK[1] = iArrK[1] + 1;
            i6++;
        }
        if (iArrK[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.a.f(i2 - i6, i - i6)) {
            iArrK[0] = iArrK[0] + 1;
            i6++;
        }
        if (iArrK[0] == 0) {
            return false;
        }
        int i7 = this.a.i();
        int iM = this.a.m();
        int i8 = 1;
        while (true) {
            int i9 = i + i8;
            if (i9 >= i7 || (i5 = i2 + i8) >= iM || !this.a.f(i5, i9)) {
                break;
            }
            iArrK[2] = iArrK[2] + 1;
            i8++;
        }
        while (true) {
            int i10 = i + i8;
            if (i10 >= i7 || (i4 = i2 + i8) >= iM || this.a.f(i4, i10)) {
                break;
            }
            iArrK[3] = iArrK[3] + 1;
            i8++;
        }
        if (iArrK[3] == 0) {
            return false;
        }
        while (true) {
            int i11 = i + i8;
            if (i11 >= i7 || (i3 = i2 + i8) >= iM || !this.a.f(i3, i11)) {
                break;
            }
            iArrK[4] = iArrK[4] + 1;
            i8++;
        }
        if (iArrK[4] == 0) {
            return false;
        }
        return j(iArrK);
    }

    private float c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        qe0.b bVar = this.a;
        int iM = bVar.m();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && bVar.f(i8, i2)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !bVar.f(i8, i2)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && bVar.f(i8, i2) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iM && bVar.f(i10, i2)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iM) {
                return Float.NaN;
            }
            while (i10 < iM && !bVar.f(i10, i2) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iM && iArrK[3] < i3) {
                while (i10 < iM && bVar.f(i10, i2) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrK[4];
                if (i11 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i11) - i4) * 5 < i4 && i(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    private float d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        qe0.b bVar = this.a;
        int i8 = bVar.i();
        int[] iArrK = k();
        int i9 = i;
        while (i9 >= 0 && bVar.f(i2, i9)) {
            iArrK[2] = iArrK[2] + 1;
            i9--;
        }
        if (i9 < 0) {
            return Float.NaN;
        }
        while (i9 >= 0 && !bVar.f(i2, i9)) {
            int i10 = iArrK[1];
            if (i10 > i3) {
                break;
            }
            iArrK[1] = i10 + 1;
            i9--;
        }
        if (i9 >= 0 && iArrK[1] <= i3) {
            while (i9 >= 0 && bVar.f(i2, i9) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i9--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i11 = i + 1;
            while (i11 < i8 && bVar.f(i2, i11)) {
                iArrK[2] = iArrK[2] + 1;
                i11++;
            }
            if (i11 == i8) {
                return Float.NaN;
            }
            while (i11 < i8 && !bVar.f(i2, i11) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i11++;
            }
            if (i11 != i8 && iArrK[3] < i3) {
                while (i11 < i8 && bVar.f(i2, i11) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i11++;
                }
                int i12 = iArrK[4];
                if (i12 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i12) - i4) * 5 < i4 * 2 && i(iArrK)) {
                    return a(iArrK, i11);
                }
            }
        }
        return Float.NaN;
    }

    protected static void e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    protected static void f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    private int h() {
        if (this.b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.b) {
            if (dVar2.h() >= 2) {
                if (dVar != null) {
                    this.c = true;
                    return ((int) (Math.abs(dVar.c() - dVar2.c()) - Math.abs(dVar.d() - dVar2.d()))) / 2;
                }
                dVar = dVar2;
            }
        }
        return 0;
    }

    protected static boolean i(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 2.0f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    protected static boolean j(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 1.333f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    private int[] k() {
        e(this.d);
        return this.d;
    }

    private boolean m() {
        int size = this.b.size();
        float fAbs = CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA;
        int i = 0;
        float fI = 0.0f;
        for (d dVar : this.b) {
            if (dVar.h() >= 2) {
                i++;
                fI += dVar.i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f2 = fI / size;
        Iterator<d> it = this.b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().i() - f2);
        }
        return fAbs <= fI * 0.05f;
    }

    private d[] n() throws m {
        int i;
        double d;
        if (this.b.size() < 3) {
            throw m.a();
        }
        Iterator<d> it = this.b.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            if (it.next().h() < 2) {
                it.remove();
            }
        }
        Collections.sort(this.b, f);
        d[] dVarArr = new d[3];
        double d2 = Double.MAX_VALUE;
        int i2 = 0;
        while (i2 < this.b.size() - i) {
            d dVar = this.b.get(i2);
            float fI = dVar.i();
            i2++;
            int i3 = i2;
            while (i3 < this.b.size() - 1) {
                d dVar2 = this.b.get(i3);
                double dO = o(dVar, dVar2);
                i3++;
                int i4 = i;
                for (int i5 = i3; i5 < this.b.size(); i5++) {
                    d dVar3 = this.b.get(i5);
                    if (dVar3.i() <= 1.4f * fI) {
                        double dO2 = o(dVar2, dVar3);
                        double dO3 = o(dVar, dVar3);
                        if (dO < dO2) {
                            if (dO2 <= dO3) {
                                dO3 = dO2;
                                dO2 = dO3;
                            } else if (dO >= dO3) {
                                d = dO3;
                                dO3 = dO;
                            }
                            d = dO;
                        } else {
                            if (dO2 >= dO3) {
                                d = dO3;
                                dO3 = dO2;
                            } else if (dO < dO3) {
                                d = dO2;
                                dO2 = dO3;
                                dO3 = dO;
                            } else {
                                d = dO2;
                            }
                            dO2 = dO;
                        }
                        double dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d * 2.0d));
                        if (dAbs < d2) {
                            dVarArr[0] = dVar;
                            dVarArr[1] = dVar2;
                            dVarArr[i4] = dVar3;
                            d2 = dAbs;
                        }
                    }
                }
                i = i4;
            }
        }
        if (d2 != Double.MAX_VALUE) {
            return dVarArr;
        }
        throw m.a();
    }

    private static double o(d dVar, d dVar2) {
        double dC = dVar.c() - dVar2.c();
        double d = dVar.d() - dVar2.d();
        return (dC * dC) + (d * d);
    }

    final f g(Map<com.google.zxing.e, ?> map) throws m {
        boolean z = map != null && map.containsKey(com.google.zxing.e.TRY_HARDER);
        int i = this.a.i();
        int iM = this.a.m();
        int i2 = (i * 3) / 388;
        if (i2 < 3 || z) {
            i2 = 3;
        }
        int[] iArr = new int[5];
        int i3 = i2 - 1;
        boolean zM = false;
        while (i3 < i && !zM) {
            e(iArr);
            int i4 = 0;
            int i5 = 0;
            while (i4 < iM) {
                if (this.a.f(i4, i3)) {
                    if ((i5 & 1) == 1) {
                        i5++;
                    }
                    iArr[i5] = iArr[i5] + 1;
                } else if ((i5 & 1) != 0) {
                    iArr[i5] = iArr[i5] + 1;
                } else if (i5 != 4) {
                    i5++;
                    iArr[i5] = iArr[i5] + 1;
                } else if (i(iArr) && l(iArr, i3, i4)) {
                    if (this.c) {
                        zM = m();
                    } else {
                        int iH = h();
                        int i6 = iArr[2];
                        if (iH > i6) {
                            i3 += (iH - i6) - 2;
                            i4 = iM - 1;
                        }
                    }
                    e(iArr);
                    i2 = 2;
                    i5 = 0;
                } else {
                    f(iArr);
                    i5 = 3;
                }
                i4++;
            }
            if (i(iArr) && l(iArr, i3, iM)) {
                i2 = iArr[0];
                if (this.c) {
                    zM = m();
                }
            }
            i3 += i2;
        }
        d[] dVarArrN = n();
        t.e(dVarArrN);
        return new f(dVarArrN);
    }

    protected final boolean l(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i2);
        float fD = d(i, iA, iArr[2], i3);
        if (!Float.isNaN(fD)) {
            int i4 = (int) fD;
            float fC = c(iA, i4, iArr[2], i3);
            if (!Float.isNaN(fC) && b(i4, (int) fC)) {
                float f2 = i3 / 7.0f;
                for (int i5 = 0; i5 < this.b.size(); i5++) {
                    d dVar = this.b.get(i5);
                    if (dVar.f(f2, fD, fC)) {
                        this.b.set(i5, dVar.g(fD, fC, f2));
                        return true;
                    }
                }
                d dVar2 = new d(fC, fD, f2);
                this.b.add(dVar2);
                u uVar = this.e;
                if (uVar != null) {
                    uVar.foundPossibleResultPoint(dVar2);
                }
                return true;
            }
        }
        return false;
    }
}
