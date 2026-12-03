package S;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: ArraySetJvmUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c {
    static <T> T[] a(T[] tArr, int i5) {
        if (tArr.length < i5) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i5));
        }
        if (tArr.length > i5) {
            tArr[i5] = null;
        }
        return tArr;
    }
}
