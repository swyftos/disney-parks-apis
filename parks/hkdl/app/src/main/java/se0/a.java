package se0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import vd0.c;
import vd0.e;
import vd0.m;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a {
    private static final int[] a = {0, 4, 1, 5};
    private static final int[] b = {6, 2, 7, 3};
    private static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};
    private static final int[] e = {0, 180, 270, 90};

    private static ce0.b a(ce0.b bVar, int i) {
        if (i % 360 == 0) {
            return bVar;
        }
        ce0.b bVarClone = bVar.clone();
        bVarClone.o(i);
        return bVarClone;
    }

    private static void b(s[] sVarArr, s[] sVarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            sVarArr[iArr[i]] = sVarArr2[i];
        }
    }

    private static List<s[]> c(boolean z, ce0.b bVar) {
        int iC;
        float fD;
        ArrayList<s[]> arrayList = new ArrayList();
        int iMax = 0;
        int i = 0;
        loop0: while (true) {
            int i2 = i;
            while (iMax < bVar.k()) {
                s[] sVarArrG = g(bVar, iMax, i);
                if (sVarArrG[0] == null && sVarArrG[3] == null) {
                    if (i2 == 0) {
                        break;
                    }
                    for (s[] sVarArr : arrayList) {
                        s sVar = sVarArr[1];
                        if (sVar != null) {
                            iMax = (int) Math.max(iMax, sVar.d());
                        }
                        s sVar2 = sVarArr[3];
                        if (sVar2 != null) {
                            iMax = Math.max(iMax, (int) sVar2.d());
                        }
                    }
                    iMax += 5;
                    i = 0;
                } else {
                    arrayList.add(sVarArrG);
                    if (!z) {
                        break loop0;
                    }
                    s sVar3 = sVarArrG[2];
                    if (sVar3 != null) {
                        iC = (int) sVar3.c();
                        fD = sVarArrG[2].d();
                    } else {
                        iC = (int) sVarArrG[4].c();
                        fD = sVarArrG[4].d();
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

    public static b d(c cVar, Map<e, ?> map, boolean z) throws m {
        ce0.b bVarA = cVar.a();
        for (int i : e) {
            ce0.b bVarA2 = a(bVarA, i);
            List<s[]> listC = c(z, bVarA2);
            if (!listC.isEmpty()) {
                return new b(bVarA2, listC, i);
            }
        }
        return new b(bVarA, new ArrayList(), 0);
    }

    private static int[] e(ce0.b bVar, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bVar.g(i, i2) && i > 0) {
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
            if (bVar.g(i, i2) != z) {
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

    private static s[] f(ce0.b bVar, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        int i6;
        boolean z;
        int[] iArrE;
        s[] sVarArr = new s[4];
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
                sVarArr[0] = new s(iArr4[0], f);
                sVarArr[1] = new s(iArr4[1], f);
                z = true;
                break;
            }
            i7 += 5;
            iArr2 = iArr;
        }
        int i8 = i6 + 1;
        if (z) {
            int[] iArr5 = {(int) sVarArr[0].c(), (int) sVarArr[1].c()};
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
            sVarArr[2] = new s(iArr5[0], f2);
            sVarArr[3] = new s(iArr5[1], f2);
        }
        if (i8 - i6 < i5) {
            Arrays.fill(sVarArr, (Object) null);
        }
        return sVarArr;
    }

    private static s[] g(ce0.b bVar, int i, int i2) {
        int iK = bVar.k();
        int iN = bVar.n();
        s[] sVarArr = new s[8];
        int iMax = 10;
        int i3 = i;
        int i4 = i2;
        b(sVarArr, f(bVar, iK, iN, i3, i4, 10, c), a);
        s sVar = sVarArr[4];
        if (sVar != null) {
            int iC = (int) sVar.c();
            int iD = (int) sVarArr[4].d();
            s sVar2 = sVarArr[5];
            iMax = sVar2 != null ? (int) Math.max((((int) sVar2.d()) - iD) * 0.5f, 10.0f) : 10;
            i3 = iD;
            i4 = iC;
        }
        b(sVarArr, f(bVar, iK, iN, i3, i4, iMax, d), b);
        return sVarArr;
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
        float f4 = 0.0f;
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
