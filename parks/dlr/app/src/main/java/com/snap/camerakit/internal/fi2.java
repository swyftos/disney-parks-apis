package com.snap.camerakit.internal;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fi2 implements Callable {
    public final /* synthetic */ List a;
    public final /* synthetic */ sv0 b;

    public fi2(List list, sv0 sv0Var) {
        this.a = list;
        this.b = sv0Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        HashMap map;
        List list = this.a;
        HashSet hashSet = new HashSet(this.a.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((st1) it.next()).a.a);
        }
        a75 a75Var = this.b.e;
        a75Var.getClass();
        if (hashSet.isEmpty()) {
            return bi.a;
        }
        synchronized (a75Var) {
            map = new HashMap(hashSet.size());
            Iterator it2 = a75Var.a.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                Set set = (Set) entry.getValue();
                if (hashSet.contains(str)) {
                    map.put(str, set);
                    it2.remove();
                }
            }
        }
        return map;
    }
}
