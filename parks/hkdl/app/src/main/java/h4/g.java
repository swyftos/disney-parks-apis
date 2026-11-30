package h4;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class g {
    public static int[] a(int[] iArr, int i6, int i7) {
        if (i6 + 1 > iArr.length) {
            int[] iArr2 = new int[c(i6)];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            iArr = iArr2;
        }
        iArr[i6] = i7;
        return iArr;
    }

    public static <T> T[] b(T[] tArr, int i6, T t6) {
        if (i6 + 1 > tArr.length) {
            Object[] objArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), c(i6));
            System.arraycopy(tArr, 0, objArr, 0, i6);
            tArr = (T[]) objArr;
        }
        tArr[i6] = t6;
        return tArr;
    }

    public static int c(int i6) {
        if (i6 <= 4) {
            return 8;
        }
        return i6 * 2;
    }
}
