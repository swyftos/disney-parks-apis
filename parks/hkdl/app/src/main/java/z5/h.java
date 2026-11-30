package z5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h {
    public static <T> com.google.common.collect.j0<T> a(com.google.common.base.h<Bundle, T> hVar, List<Bundle> list) {
        com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
        for (int i6 = 0; i6 < list.size(); i6++) {
            aVarM.i(hVar.apply((Bundle) com.google.common.base.p.s(list.get(i6))));
        }
        return aVarM.m();
    }

    public static <T> ArrayList<Bundle> b(Collection<T> collection, com.google.common.base.h<T, Bundle> hVar) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) hVar.apply(it.next()));
        }
        return arrayList;
    }
}
