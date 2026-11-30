package gf0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.google.zxing.c;
import com.google.zxing.e;
import com.google.zxing.m;
import com.google.zxing.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
public final class a {
    private static final int[] a = {0, 4, 1, 5};
    private static final int[] b = {6, 2, 7, 3};
    private static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};
    private static final int[] e = {0, 180, 270, 90};

    private static qe0.b a(qe0.b bVar, int i) {
        if (i % 360 == 0) {
            return bVar;
        }
        qe0.b bVarClone = bVar.clone();
        bVarClone.n(i);
        return bVarClone;
    }

    private static void b(t[] tVarArr, t[] tVarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            tVarArr[iArr[i]] = tVarArr2[i];
        }
    }

    public static b c(c cVar, Map<e, ?> map, boolean z) throws m {
        qe0.b bVarA = cVar.a();
        for (int i : e) {
            qe0.b bVarA2 = a(bVarA, i);
            List<t[]> listD = d(z, bVarA2);
            if (!listD.isEmpty()) {
                return new b(bVarA2, listD, i);
            }
        }
        return new b(bVarA, new ArrayList(), 0);
    }

    private static List<t[]> d(boolean z, qe0.b bVar) {
        int iC;
        float fD;
        ArrayList<t[]> arrayList = new ArrayList();
        int iMax = 0;
        int i = 0;
        loop0: while (true) {
            int i2 = i;
            while (iMax < bVar.i()) {
                t[] tVarArrG = g(bVar, iMax, i);
                if (tVarArrG[0] == null && tVarArrG[3] == null) {
                    if (i2 == 0) {
                        break;
                    }
                    for (t[] tVarArr : arrayList) {
                        t tVar = tVarArr[1];
                        if (tVar != null) {
                            iMax = (int) Math.max(iMax, tVar.d());
                        }
                        t tVar2 = tVarArr[3];
                        if (tVar2 != null) {
                            iMax = Math.max(iMax, (int) tVar2.d());
                        }
                    }
                    iMax += 5;
                    i = 0;
                } else {
                    arrayList.add(tVarArrG);
                    if (!z) {
                        break loop0;
                    }
                    t tVar3 = tVarArrG[2];
                    if (tVar3 != null) {
                        iC = (int) tVar3.c();
                        fD = tVarArrG[2].d();
                    } else {
                        iC = (int) tVarArrG[4].c();
                        fD = tVarArrG[4].d();
                    }
                    iMax = (int) fD;
                    i = iC;
                    i2 = 1;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    private static int[] e(qe0.b bVar, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bVar.f(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        int i6 = i;
        int i7 = 0;
        boolean z = false;
        while (i < i3) {
            if (bVar.f(i, i2) != z) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                if (i7 != length - 1) {
                    i7++;
                } else {
                    if (h(iArr2, iArr) < 0.42f) {
                        return new int[]{i6, i};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i8 = i7 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i7] = 0;
                    i7--;
                }
                iArr2[i7] = 1;
                z = !z;
            }
            i++;
        }
        if (i7 != length - 1 || h(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i6, i - 1};
    }

    private static t[] f(qe0.b bVar, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        int i6;
        boolean z;
        int[] iArrE;
        t[] tVarArr = new t[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i7 = i3;
        while (true) {
            if (i7 >= i) {
                i6 = i7;
                z = false;
                break;
            }
            int[] iArrE2 = e(bVar, i4, i7, i2, iArr2, iArr3);
            if (iArrE2 != null) {
                int[] iArr4 = iArrE2;
                while (true) {
                    i6 = i7;
                    if (i6 <= 0 || (iArrE = e(bVar, i4, (i7 = i6 - 1), i2, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrE;
                }
                float f = i6;
                tVarArr[0] = new t(iArr4[0], f);
                tVarArr[1] = new t(iArr4[1], f);
                z = true;
                break;
            }
            i7 += 5;
            iArr2 = iArr;
        }
        int i8 = i6 + 1;
        if (z) {
            int[] iArr5 = {(int) tVarArr[0].c(), (int) tVarArr[1].c()};
            int i9 = i8;
            int i10 = 0;
            while (i9 < i) {
                int[] iArrE3 = e(bVar, iArr5[0], i9, i2, iArr, iArr3);
                if (iArrE3 != null && Math.abs(iArr5[0] - iArrE3[0]) < 5 && Math.abs(iArr5[1] - iArrE3[1]) < 5) {
                    iArr5 = iArrE3;
                    i10 = 0;
                } else {
                    if (i10 > 25) {
                        break;
                    }
                    i10++;
                }
                i9++;
            }
            i8 = i9 - (i10 + 1);
            float f2 = i8;
            tVarArr[2] = new t(iArr5[0], f2);
            tVarArr[3] = new t(iArr5[1], f2);
        }
        if (i8 - i6 < i5) {
            Arrays.fill(tVarArr, (Object) null);
        }
        return tVarArr;
    }

    private static t[] g(qe0.b bVar, int i, int i2) {
        int i3 = bVar.i();
        int iM = bVar.m();
        t[] tVarArr = new t[8];
        int iMax = 10;
        int i4 = i;
        int i5 = i2;
        b(tVarArr, f(bVar, i3, iM, i4, i5, 10, c), a);
        t tVar = tVarArr[4];
        if (tVar != null) {
            int iC = (int) tVar.c();
            int iD = (int) tVarArr[4].d();
            t tVar2 = tVarArr[5];
            iMax = tVar2 != null ? (int) Math.max((((int) tVar2.d()) - iD) * 0.5f, 10.0f) : 10;
            i4 = iD;
            i5 = iC;
        }
        b(tVarArr, f(bVar, i3, iM, i4, i5, iMax, d), b);
        return tVarArr;
    }

    private static float h(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f = i;
        float f2 = f / i2;
        float f3 = 0.8f * f2;
        float f4 = CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f5 = iArr2[i4] * f2;
            float f6 = i5;
            float f7 = f6 > f5 ? f6 - f5 : f5 - f6;
            if (f7 > f3) {
                return Float.POSITIVE_INFINITY;
            }
            f4 += f7;
        }
        return f4 / f;
    }
}
