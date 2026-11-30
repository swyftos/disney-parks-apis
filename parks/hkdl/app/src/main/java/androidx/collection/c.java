package androidx.collection;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class c {
    static <T> T[] a(T[] tArr, int i6) {
        if (tArr.length < i6) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i6));
        }
        if (tArr.length > i6) {
            tArr[i6] = null;
        }
        return tArr;
    }
}
