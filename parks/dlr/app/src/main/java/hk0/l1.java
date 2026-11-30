package hk0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class l1 {
    public static final ArrayList a(kh khVar) {
        ArrayList arrayList;
        hi hiVar;
        synchronized (khVar) {
            try {
                LinkedHashMap linkedHashMap = khVar.a;
                arrayList = new ArrayList();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((hi) entry.getKey()).d.get() == fj.WAITING) {
                        Iterable iterable = (Iterable) entry.getValue();
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it = iterable.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((hi) it.next()).d.get() != fj.FINISHED) {
                                        hiVar = null;
                                    }
                                }
                            }
                        }
                        hiVar = (hi) entry.getKey();
                    } else {
                        hiVar = null;
                    }
                    if (hiVar != null) {
                        arrayList.add(hiVar);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((hi) it2.next()).d.set(fj.PENDING);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
