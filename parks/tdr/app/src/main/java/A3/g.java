package A3;

import A3.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GroupedLinkedMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g<K extends l, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f93a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f94b = new HashMap();

    /* JADX INFO: compiled from: GroupedLinkedMap.java */
    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f95a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f96b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f97c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<K, V> f98d;

        a() {
            this(null);
        }

        public void a(V v4) {
            if (this.f96b == null) {
                this.f96b = new ArrayList();
            }
            this.f96b.add(v4);
        }

        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f96b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f96b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k5) {
            this.f98d = this;
            this.f97c = this;
            this.f95a = k5;
        }
    }

    g() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f93a;
        aVar.f98d = aVar2;
        aVar.f97c = aVar2.f97c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f93a;
        aVar.f98d = aVar2.f98d;
        aVar.f97c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f98d;
        aVar2.f97c = aVar.f97c;
        aVar.f97c.f98d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f97c.f98d = aVar;
        aVar.f98d.f97c = aVar;
    }

    public V a(K k5) {
        a<K, V> aVar = this.f94b.get(k5);
        if (aVar == null) {
            aVar = new a<>(k5);
            this.f94b.put(k5, aVar);
        } else {
            k5.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k5, V v4) {
        a<K, V> aVar = this.f94b.get(k5);
        if (aVar == null) {
            aVar = new a<>(k5);
            c(aVar);
            this.f94b.put(k5, aVar);
        } else {
            k5.a();
        }
        aVar.a(v4);
    }

    public V f() {
        for (a aVar = this.f93a.f98d; !aVar.equals(this.f93a); aVar = aVar.f98d) {
            V v4 = (V) aVar.b();
            if (v4 != null) {
                return v4;
            }
            e(aVar);
            this.f94b.remove(aVar.f95a);
            ((l) aVar.f95a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f93a.f97c;
        boolean z4 = false;
        while (!aVar.equals(this.f93a)) {
            sb.append('{');
            sb.append(aVar.f95a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
            aVar = aVar.f97c;
            z4 = true;
        }
        if (z4) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
