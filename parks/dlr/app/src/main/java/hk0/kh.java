package hk0;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kh {
    public final LinkedHashMap a = new LinkedHashMap();

    public final boolean a(Object obj, Object obj2) {
        Set set = (Set) this.a.get(obj2);
        if (set == null) {
            return false;
        }
        for (Object obj3 : set) {
            if (obj3 != null && (Intrinsics.areEqual(obj3, obj) || a(obj, obj3))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "vertexPredecessorMap = " + this.a;
    }
}
