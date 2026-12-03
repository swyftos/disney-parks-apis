package N0;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: N0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BundleCollectionUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0575b {
    public static <T> v5.t<T> a(u5.g<Bundle, T> gVar, List<Bundle> list) {
        v5.t.a aVarS = v5.t.s();
        for (int i5 = 0; i5 < list.size(); i5++) {
            aVarS.h(gVar.apply((Bundle) C0574a.e(list.get(i5))));
        }
        return aVarS.k();
    }

    public static <T> ArrayList<Bundle> b(Collection<T> collection, u5.g<T, Bundle> gVar) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) gVar.apply(it.next()));
        }
        return arrayList;
    }
}
