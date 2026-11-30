package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class i0 {
    private final n1.a a;
    private final int b;
    private final x1 c;
    private final ff0.c f;
    private volatile LDContext h;
    private volatile j0 j;
    private final ConcurrentHashMap<String, Set<n0>> d = new ConcurrentHashMap<>();
    private final CopyOnWriteArrayList<t0> e = new CopyOnWriteArrayList<>();
    private final Object g = new Object();
    private volatile EnvironmentData i = new EnvironmentData();
    private kf0.a k = kf0.a.d;

    i0(jf0.c cVar, n1.a aVar, int i) {
        this.a = aVar;
        this.j = aVar.c();
        this.b = i;
        this.c = s.o(cVar).t();
        this.f = cVar.a();
        j(cVar.f());
    }

    public static /* synthetic */ void a(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            Iterator it = ((Set) entry.getValue()).iterator();
            while (it.hasNext()) {
                ((n0) it.next()).a((String) entry.getKey());
            }
        }
    }

    public static /* synthetic */ void b(i0 i0Var, List list) {
        Iterator<t0> it = i0Var.e.iterator();
        while (it.hasNext()) {
            it.next().a(list);
        }
    }

    private void c(LDContext lDContext, kf0.a aVar, Map<String, DataModel$Flag> map, boolean z) {
        EnvironmentData environmentDataE = EnvironmentData.e(map);
        synchronized (this.g) {
            try {
                if (lDContext.equals(this.h)) {
                    this.k = aVar;
                    EnvironmentData environmentData = this.i;
                    this.i = environmentDataE;
                    if (z) {
                        String strK = i1.k(lDContext);
                        String strI = i1.i(lDContext);
                        ArrayList<String> arrayList = new ArrayList();
                        j0 j0VarB = this.j.d(strK, System.currentTimeMillis()).b(this.b, arrayList);
                        this.j = j0VarB;
                        for (String str : arrayList) {
                            this.a.e(str);
                            this.f.b("Removed flag data for context {} from persistent store", str);
                        }
                        this.a.g(strK, strI, environmentDataE);
                        this.a.h(j0VarB);
                        if (this.f.l(ff0.b.DEBUG)) {
                            this.f.b("Stored context index is now: {}", j0VarB.c());
                        }
                        this.f.b("Updated flag data for context {} in persistent store", strK);
                    }
                    HashSet hashSet = new HashSet();
                    for (DataModel$Flag dataModel$Flag : environmentDataE.f()) {
                        DataModel$Flag dataModel$FlagC = environmentData.c(dataModel$Flag.e());
                        if (dataModel$FlagC == null || !dataModel$FlagC.h().equals(dataModel$Flag.h())) {
                            hashSet.add(dataModel$Flag.e());
                        }
                    }
                    for (DataModel$Flag dataModel$Flag2 : environmentData.f()) {
                        if (environmentDataE.c(dataModel$Flag2.e()) == null) {
                            hashSet.add(dataModel$Flag2.e());
                        }
                    }
                    g(hashSet);
                    h(hashSet);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g(Collection<String> collection) {
        if (collection == null || collection.isEmpty() || this.e.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList(collection);
        this.c.O1(new Runnable() { // from class: com.launchdarkly.sdk.android.h0
            @Override // java.lang.Runnable
            public final void run() {
                i0.b(this.a, arrayList);
            }
        });
    }

    private void h(Collection<String> collection) {
        Set<n0> set;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        final HashMap map = new HashMap();
        for (String str : collection) {
            if (str != null && (set = this.d.get(str)) != null && !set.isEmpty()) {
                map.put(str, set);
            }
        }
        if (map.isEmpty()) {
            return;
        }
        this.c.O1(new Runnable() { // from class: com.launchdarkly.sdk.android.g0
            @Override // java.lang.Runnable
            public final void run() {
                i0.a(map);
            }
        });
    }

    public DataModel$Flag d(String str) {
        DataModel$Flag dataModel$FlagC = this.i.c(str);
        if (dataModel$FlagC == null || dataModel$FlagC.l()) {
            return null;
        }
        return dataModel$FlagC;
    }

    public EnvironmentData e(LDContext lDContext) {
        return this.a.b(i1.k(lDContext));
    }

    public void f(LDContext lDContext, EnvironmentData environmentData) {
        this.f.a("Initializing with new flag data for this context");
        c(lDContext, kf0.a.d, environmentData.b(), true);
    }

    public void i(String str, n0 n0Var) {
        Set<n0> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.add(n0Var);
        Set<n0> setPutIfAbsent = this.d.putIfAbsent(str, setNewSetFromMap);
        if (setPutIfAbsent == null) {
            this.f.a("Added listener. Total count: 1");
        } else {
            setPutIfAbsent.add(n0Var);
            this.f.b("Added listener. Total count: [{}]", Integer.valueOf(setPutIfAbsent.size()));
        }
    }

    public void j(LDContext lDContext) {
        synchronized (this.g) {
            try {
                if (lDContext.equals(this.h)) {
                    return;
                }
                this.h = lDContext;
                EnvironmentData environmentDataE = e(lDContext);
                if (environmentDataE == null) {
                    this.f.a("No stored flag data is available for this context");
                } else {
                    this.f.a("Using stored flag data for this context");
                    c(lDContext, kf0.a.d, environmentDataE.b(), false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(String str, n0 n0Var) {
        Set<n0> set = this.d.get(str);
        if (set == null || !set.remove(n0Var)) {
            return;
        }
        this.f.b("Removing listener for key: [{}]", str);
    }

    public boolean l(LDContext lDContext, DataModel$Flag dataModel$Flag) {
        synchronized (this.g) {
            try {
                if (!lDContext.equals(this.h)) {
                    return false;
                }
                DataModel$Flag dataModel$FlagC = this.i.c(dataModel$Flag.e());
                if (dataModel$FlagC != null && dataModel$FlagC.j() >= dataModel$Flag.j()) {
                    return false;
                }
                EnvironmentData environmentDataG = this.i.g(dataModel$Flag);
                this.i = environmentDataG;
                String strK = i1.k(lDContext);
                this.a.g(strK, i1.i(lDContext), environmentDataG);
                this.j = this.j.d(strK, System.currentTimeMillis());
                this.a.h(this.j);
                List listSingletonList = Collections.singletonList(dataModel$Flag.e());
                g(listSingletonList);
                h(listSingletonList);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
