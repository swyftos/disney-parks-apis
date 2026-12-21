package C5;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: CycleDetector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class p {

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C5.c<?> f1054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<b> f1055b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<b> f1056c = new HashSet();

        b(C5.c<?> cVar) {
            this.f1054a = cVar;
        }

        void a(b bVar) {
            this.f1055b.add(bVar);
        }

        void b(b bVar) {
            this.f1056c.add(bVar);
        }

        C5.c<?> c() {
            return this.f1054a;
        }

        Set<b> d() {
            return this.f1055b;
        }

        boolean e() {
            return this.f1055b.isEmpty();
        }

        boolean f() {
            return this.f1056c.isEmpty();
        }

        void g(b bVar) {
            this.f1056c.remove(bVar);
        }
    }

    /* JADX INFO: compiled from: CycleDetector.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A<?> f1057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f1058b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f1057a.equals(this.f1057a) && cVar.f1058b == this.f1058b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Boolean.valueOf(this.f1058b).hashCode() ^ ((this.f1057a.hashCode() ^ 1000003) * 1000003);
        }

        private c(A<?> a10, boolean z10) {
            this.f1057a = a10;
            this.f1058b = z10;
        }
    }

    static void a(List<C5.c<?>> list) {
        Set<b> setC = c(list);
        Set<b> setB = b(setC);
        int i10 = 0;
        while (!setB.isEmpty()) {
            b next = setB.iterator().next();
            setB.remove(next);
            i10++;
            for (b bVar : next.d()) {
                bVar.g(next);
                if (bVar.f()) {
                    setB.add(bVar);
                }
            }
        }
        if (i10 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : setC) {
            if (!bVar2.f() && !bVar2.e()) {
                arrayList.add(bVar2.c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    private static Set<b> b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set<b> c(List<C5.c<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<C5.c<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (q qVar : bVar.c().g()) {
                            if (qVar.e() && (set = (Set) map.get(new c(qVar.c(), qVar.g()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C5.c<?> next = it.next();
            b bVar3 = new b(next);
            for (A<? super Object> a10 : next.j()) {
                c cVar = new c(a10, !next.p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f1058b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", a10));
                }
                set2.add(bVar3);
            }
        }
    }
}
