package p007b0;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: GrowingArrayUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e {
    public static int[] a(int[] iArr, int i5, int i6) {
        if (i5 + 1 > iArr.length) {
            int[] iArr2 = new int[c(i5)];
            System.arraycopy(iArr, 0, iArr2, 0, i5);
            iArr = iArr2;
        }
        iArr[i5] = i6;
        return iArr;
    }

    public static <T> T[] b(T[] tArr, int i5, T t5) {
        if (i5 + 1 > tArr.length) {
            Object[] objArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), c(i5));
            System.arraycopy(tArr, 0, objArr, 0, i5);
            tArr = (T[]) objArr;
        }
        tArr[i5] = t5;
        return tArr;
    }

    public static int c(int i5) {
        if (i5 <= 4) {
            return 8;
        }
        return i5 * 2;
    }
}
