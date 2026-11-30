package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a75 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final void a(hx hxVar) {
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Set setR;
        vc0.j(hxVar, "selector");
        synchronized (this) {
            linkedHashSet = new LinkedHashSet();
            Iterator it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                Set set = (Set) entry.getValue();
                if (((Boolean) hxVar.a(str)).booleanValue()) {
                    linkedHashSet.addAll(set);
                    it.remove();
                }
            }
        }
        Set setEntrySet = this.a.entrySet();
        vc0.i(setEntrySet, "disposables.entries");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Map.Entry entry2 = (Map.Entry) obj;
            vc0.i(entry2, "(key, _)");
            String str2 = (String) entry2.getKey();
            vc0.i(str2, "key");
            if (!((Boolean) hxVar.a(str2)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry3 : arrayList) {
            vc0.i(entry3, "(_, set)");
            Set set2 = (Set) entry3.getValue();
            vc0.i(set2, "set");
            wt.f(set2, arrayList2);
        }
        if (arrayList2.isEmpty()) {
            setR = wy4.r(linkedHashSet);
        } else {
            if (arrayList2 instanceof Set) {
                linkedHashSet2 = new LinkedHashSet();
                for (Object obj2 : linkedHashSet) {
                    if (!arrayList2.contains(obj2)) {
                        linkedHashSet2.add(obj2);
                    }
                }
            } else {
                linkedHashSet2 = new LinkedHashSet(linkedHashSet);
                linkedHashSet2.removeAll(arrayList2);
            }
            setR = linkedHashSet2;
        }
        Iterator it2 = setR.iterator();
        while (it2.hasNext()) {
            ((gc0) it2.next()).c();
        }
    }

    public final void b(String str, gc0 gc0Var) {
        vc0.j(str, "key");
        vc0.j(gc0Var, "disposable");
        Set setSingleton = Collections.singleton(gc0Var);
        vc0.i(setSingleton, "singleton(element)");
        synchronized (this) {
            try {
                if (!setSingleton.isEmpty()) {
                    Set set = (Set) this.a.get(str);
                    this.a.put(str, set != null ? bu5.b(set, setSingleton) : wy4.r(setSingleton));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void c(String str, Set set) {
        Set setR;
        try {
            vc0.j(str, "key");
            vc0.j(set, "disposableSet");
            Collection collection = (Set) this.a.get(str);
            if (collection == null) {
                collection = d30.a;
            }
            if (set.isEmpty()) {
                setR = wy4.r(collection);
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj : collection) {
                    if (!set.contains(obj)) {
                        linkedHashSet.add(obj);
                    }
                }
                setR = linkedHashSet;
            }
            Iterator it = setR.iterator();
            while (it.hasNext()) {
                ((gc0) it.next()).c();
            }
            if (!set.isEmpty()) {
                this.a.put(str, set);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
