package androidx.work;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p019d2.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class OverwritingInputMerger extends i {
    @Override // p019d2.i
    public b b(List<b> list) {
        b.a aVar = new b.a();
        HashMap map = new HashMap();
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            map.putAll(it.next().i());
        }
        aVar.c(map);
        return aVar.a();
    }
}
