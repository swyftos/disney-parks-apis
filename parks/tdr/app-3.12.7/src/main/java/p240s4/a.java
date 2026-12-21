package p240s4;

import android.util.SparseArray;
import java.util.HashMap;
import p071f4.e;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<e> f51343a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<e, Integer> f51344b;

    static {
        HashMap<e, Integer> map = new HashMap<>();
        f51344b = map;
        map.put(e.DEFAULT, 0);
        f51344b.put(e.VERY_LOW, 1);
        f51344b.put(e.HIGHEST, 2);
        for (e eVar : f51344b.keySet()) {
            f51343a.append(f51344b.get(eVar).intValue(), eVar);
        }
    }

    public static int a(e eVar) {
        Integer num = f51344b.get(eVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + eVar);
    }

    public static e b(int i10) {
        e eVar = f51343a.get(i10);
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }
}
