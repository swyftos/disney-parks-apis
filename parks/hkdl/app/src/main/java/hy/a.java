package hy;

import java.util.AbstractMap;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class a {
    public static <T1, T2> boolean a(AbstractMap<T1, T2> abstractMap, AbstractMap<T1, T2> abstractMap2) {
        if (abstractMap == null) {
            return abstractMap2 == null;
        }
        return abstractMap.equals(abstractMap2);
    }

    public static boolean b(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }
}
