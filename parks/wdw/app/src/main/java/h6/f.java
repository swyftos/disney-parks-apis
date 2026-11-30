package h6;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class f {
    public static <T> com.google.common.collect.y0<T> a(com.google.common.base.k<Bundle, T> kVar, List<Bundle> list) {
        com.google.common.collect.y0.a aVarO = com.google.common.collect.y0.o();
        for (int i = 0; i < list.size(); i++) {
            aVarO.i(kVar.apply((Bundle) com.google.common.base.s.s(list.get(i))));
        }
        return aVarO.m();
    }

    public static <T> ArrayList<Bundle> b(Collection<T> collection, com.google.common.base.k<T, Bundle> kVar) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) kVar.apply(it.next()));
        }
        return arrayList;
    }
}
