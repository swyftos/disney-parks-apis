package x90;

import android.util.SparseArray;
import java.util.HashMap;
import k90.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a {
    private static SparseArray<e> a = new SparseArray<>();
    private static HashMap<e, Integer> b;

    static {
        HashMap<e, Integer> map = new HashMap<>();
        b = map;
        map.put(e.DEFAULT, 0);
        b.put(e.VERY_LOW, 1);
        b.put(e.HIGHEST, 2);
        for (e eVar : b.keySet()) {
            a.append(b.get(eVar).intValue(), eVar);
        }
    }

    public static int a(e eVar) {
        Integer num = b.get(eVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + eVar);
    }

    public static e b(int i) {
        e eVar = a.get(i);
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
