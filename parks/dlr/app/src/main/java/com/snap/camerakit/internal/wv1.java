package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wv1 {
    public static void a(long j, ox3 ox3Var, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((yn3) arrayList4.get(i8)).h() < i7) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        yn3 yn3Var = (yn3) arrayList.get(i2);
        yn3 yn3Var2 = (yn3) arrayList4.get(i3 - 1);
        if (i7 == yn3Var.h()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            yn3 yn3Var3 = (yn3) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            yn3Var = yn3Var3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (yn3Var.a(i7) == yn3Var2.a(i7)) {
            int iMin = Math.min(yn3Var.h(), yn3Var2.h());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && yn3Var.a(i11) == yn3Var2.a(i11); i11++) {
                i10++;
            }
            long j3 = 4;
            long j4 = (ox3Var.b / j3) + j + ((long) 2) + ((long) i10) + 1;
            ox3Var.p0(-i10);
            ox3Var.p0(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                ox3Var.p0(yn3Var.a(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 != ((yn3) arrayList4.get(i4)).h()) {
                    throw new IllegalStateException("Check failed.");
                }
                ox3Var.p0(((Number) arrayList5.get(i4)).intValue());
                return;
            } else {
                ox3 ox3Var2 = new ox3();
                ox3Var.p0(((int) ((ox3Var2.b / j3) + j4)) * (-1));
                a(j4, ox3Var2, i12, arrayList4, i4, i3, arrayList5);
                ox3Var.O(ox3Var2);
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((yn3) arrayList4.get(i14 - 1)).a(i7) != ((yn3) arrayList4.get(i14)).a(i7)) {
                i13++;
            }
        }
        long j5 = 4;
        long j6 = (ox3Var.b / j5) + j + ((long) 2) + ((long) (i13 * 2));
        ox3Var.p0(i13);
        ox3Var.p0(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int iA = ((yn3) arrayList4.get(i15)).a(i7);
            if (i15 == i4 || iA != ((yn3) arrayList4.get(i15 - 1)).a(i7)) {
                ox3Var.p0(iA & 255);
            }
        }
        ox3 ox3Var3 = new ox3();
        int i16 = i4;
        while (i16 < i3) {
            byte bA = ((yn3) arrayList4.get(i16)).a(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bA != ((yn3) arrayList4.get(i18)).a(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((yn3) arrayList4.get(i16)).h()) {
                ox3Var.p0(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j6;
                i6 = i18;
            } else {
                ox3Var.p0(((int) ((ox3Var3.b / j5) + j6)) * (-1));
                arrayList3 = arrayList5;
                j2 = j6;
                i6 = i18;
                a(j2, ox3Var3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j6 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        ox3Var.O(ox3Var3);
    }

    public static void b(yn3... yn3VarArr) {
        int i;
        int iCompareTo;
        if (yn3VarArr.length == 0) {
            return;
        }
        int i2 = 0;
        ArrayList arrayList = new ArrayList(new sv(yn3VarArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(yn3VarArr.length);
        for (yn3 yn3Var : yn3VarArr) {
            arrayList2.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        Object[] objArrCopyOf = Arrays.copyOf(numArr, numArr.length);
        vc0.j(objArrCopyOf, "elements");
        ArrayList arrayList3 = objArrCopyOf.length == 0 ? new ArrayList() : new ArrayList(new sv(objArrCopyOf, true));
        int length = yn3VarArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            yn3 yn3Var2 = yn3VarArr[i3];
            int i5 = i4 + 1;
            int size = arrayList.size();
            int size2 = arrayList.size();
            if (size < 0) {
                throw new IllegalArgumentException(ax3.a("fromIndex (0) is greater than toIndex (", size, ")."));
            }
            if (size > size2) {
                throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
            }
            int i6 = size - 1;
            int i7 = 0;
            while (true) {
                if (i7 > i6) {
                    i = -(i7 + 1);
                    break;
                }
                i = (i7 + i6) >>> 1;
                Comparable comparable = (Comparable) arrayList.get(i);
                if (comparable == yn3Var2) {
                    iCompareTo = 0;
                } else if (comparable == null) {
                    iCompareTo = -1;
                } else {
                    iCompareTo = yn3Var2 == null ? 1 : comparable.compareTo(yn3Var2);
                }
                if (iCompareTo < 0) {
                    i7 = i + 1;
                } else if (iCompareTo <= 0) {
                    break;
                } else {
                    i6 = i - 1;
                }
            }
            arrayList3.set(i, Integer.valueOf(i4));
            i3++;
            i4 = i5;
        }
        if (((yn3) arrayList.get(0)).h() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i8 = 0;
        while (i8 < arrayList.size()) {
            yn3 yn3Var3 = (yn3) arrayList.get(i8);
            int i9 = i8 + 1;
            int i10 = i9;
            while (i10 < arrayList.size()) {
                yn3 yn3Var4 = (yn3) arrayList.get(i10);
                yn3Var4.getClass();
                vc0.j(yn3Var3, "prefix");
                if (!yn3Var4.g(yn3Var3.h(), yn3Var3)) {
                    break;
                }
                if (yn3Var4.h() == yn3Var3.h()) {
                    throw new IllegalArgumentException(("duplicate option: " + yn3Var4).toString());
                }
                if (((Number) arrayList3.get(i10)).intValue() > ((Number) arrayList3.get(i8)).intValue()) {
                    arrayList.remove(i10);
                    arrayList3.remove(i10);
                } else {
                    i10++;
                }
            }
            i8 = i9;
        }
        ox3 ox3Var = new ox3();
        a(0L, ox3Var, 0, arrayList, 0, arrayList.size(), arrayList3);
        int[] iArr = new int[(int) (ox3Var.b / ((long) 4))];
        while (!ox3Var.J0()) {
            iArr[i2] = ox3Var.N0();
            i2++;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(yn3VarArr, yn3VarArr.length);
        vc0.i(objArrCopyOf2, "copyOf(this, size)");
    }
}
