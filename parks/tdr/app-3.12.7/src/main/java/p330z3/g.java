package p330z3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p330z3.l;

/* JADX INFO: compiled from: GroupedLinkedMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g<K extends l, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f61273a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f61274b = new HashMap();

    /* JADX INFO: compiled from: GroupedLinkedMap.java */
    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f61275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f61276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f61277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<K, V> f61278d;

        a() {
            this(null);
        }

        public void a(V v10) {
            if (this.f61276b == null) {
                this.f61276b = new ArrayList();
            }
            this.f61276b.add(v10);
        }

        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f61276b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f61276b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k10) {
            this.f61278d = this;
            this.f61277c = this;
            this.f61275a = k10;
        }
    }

    g() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f61273a;
        aVar.f61278d = aVar2;
        aVar.f61277c = aVar2.f61277c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f61273a;
        aVar.f61278d = aVar2.f61278d;
        aVar.f61277c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f61278d;
        aVar2.f61277c = aVar.f61277c;
        aVar.f61277c.f61278d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f61277c.f61278d = aVar;
        aVar.f61278d.f61277c = aVar;
    }

    public V a(K k10) {
        a<K, V> aVar = this.f61274b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            this.f61274b.put(k10, aVar);
        } else {
            k10.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k10, V v10) {
        a<K, V> aVar = this.f61274b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            c(aVar);
            this.f61274b.put(k10, aVar);
        } else {
            k10.a();
        }
        aVar.a(v10);
    }

    public V f() {
        for (a aVar = this.f61273a.f61278d; !aVar.equals(this.f61273a); aVar = aVar.f61278d) {
            V v10 = (V) aVar.b();
            if (v10 != null) {
                return v10;
            }
            e(aVar);
            this.f61274b.remove(aVar.f61275a);
            ((l) aVar.f61275a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f61273a.f61277c;
        boolean z10 = false;
        while (!aVar.equals(this.f61273a)) {
            sb2.append('{');
            sb2.append(aVar.f61275a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f61277c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
