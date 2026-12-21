package androidx.work;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p030c2.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class OverwritingInputMerger extends i {
    @Override // p030c2.i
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
