package M0;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: renamed from: M0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BundleCollectionUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C1467b {
    public static <T> AbstractC5173t<T> a(p254t5.g<Bundle, T> gVar, List<Bundle> list) {
        AbstractC5173t.a aVarS = AbstractC5173t.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a(gVar.apply((Bundle) C1466a.e(list.get(i10))));
        }
        return aVarS.k();
    }

    public static <T> ArrayList<Bundle> b(Collection<T> collection, p254t5.g<T, Bundle> gVar) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.apply(it.next()));
        }
        return arrayList;
    }
}
