package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c<K, V> f20391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<K, V> f20392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f20393c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20394d = 0;

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f20398d;
        }

        @Override // p.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f20397c;
        }
    }

    /* JADX INFO: renamed from: p.b$b, reason: collision with other inner class name */
    private static class C0241b<K, V> extends e<K, V> {
        C0241b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f20397c;
        }

        @Override // p.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f20398d;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f20395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f20396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<K, V> f20397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<K, V> f20398d;

        c(K k6, V v5) {
            this.f20395a = k6;
            this.f20396b = v5;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f20395a.equals(cVar.f20395a) && this.f20396b.equals(cVar.f20396b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f20395a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f20396b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f20396b.hashCode() ^ this.f20395a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v5) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f20395a + "=" + this.f20396b;
        }
    }

    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<K, V> f20399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20400b = true;

        d() {
        }

        @Override // p.b.f
        void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f20399a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f20398d;
                this.f20399a = cVar3;
                this.f20400b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f20400b) {
                this.f20400b = false;
                this.f20399a = b.this.f20391a;
            } else {
                c<K, V> cVar = this.f20399a;
                this.f20399a = cVar != null ? cVar.f20397c : null;
            }
            return this.f20399a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f20400b) {
                return b.this.f20391a != null;
            }
            c<K, V> cVar = this.f20399a;
            return (cVar == null || cVar.f20397c == null) ? false : true;
        }
    }

    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c<K, V> f20402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c<K, V> f20403b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f20402a = cVar2;
            this.f20403b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f20403b;
            c<K, V> cVar2 = this.f20402a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // p.b.f
        public void a(c<K, V> cVar) {
            if (this.f20402a == cVar && cVar == this.f20403b) {
                this.f20403b = null;
                this.f20402a = null;
            }
            c<K, V> cVar2 = this.f20402a;
            if (cVar2 == cVar) {
                this.f20402a = b(cVar2);
            }
            if (this.f20403b == cVar) {
                this.f20403b = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f20403b;
            this.f20403b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20403b != null;
        }
    }

    public static abstract class f<K, V> {
        abstract void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> a() {
        return this.f20391a;
    }

    protected c<K, V> d(K k6) {
        c<K, V> cVar = this.f20391a;
        while (cVar != null && !cVar.f20395a.equals(k6)) {
            cVar = cVar.f20397c;
        }
        return cVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0241b c0241b = new C0241b(this.f20392b, this.f20391a);
        this.f20393c.put(c0241b, Boolean.FALSE);
        return c0241b;
    }

    public b<K, V>.d e() {
        b<K, V>.d dVar = new d();
        this.f20393c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public Map.Entry<K, V> g() {
        return this.f20392b;
    }

    c<K, V> h(K k6, V v5) {
        c<K, V> cVar = new c<>(k6, v5);
        this.f20394d++;
        c<K, V> cVar2 = this.f20392b;
        if (cVar2 == null) {
            this.f20391a = cVar;
            this.f20392b = cVar;
            return cVar;
        }
        cVar2.f20397c = cVar;
        cVar.f20398d = cVar2;
        this.f20392b = cVar;
        return cVar;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    public V i(K k6, V v5) {
        c<K, V> cVarD = d(k6);
        if (cVarD != null) {
            return cVarD.f20396b;
        }
        h(k6, v5);
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f20391a, this.f20392b);
        this.f20393c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public V j(K k6) {
        c<K, V> cVarD = d(k6);
        if (cVarD == null) {
            return null;
        }
        this.f20394d--;
        if (!this.f20393c.isEmpty()) {
            Iterator<f<K, V>> it = this.f20393c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarD);
            }
        }
        c<K, V> cVar = cVarD.f20398d;
        if (cVar != null) {
            cVar.f20397c = cVarD.f20397c;
        } else {
            this.f20391a = cVarD.f20397c;
        }
        c<K, V> cVar2 = cVarD.f20397c;
        if (cVar2 != null) {
            cVar2.f20398d = cVar;
        } else {
            this.f20392b = cVar;
        }
        cVarD.f20397c = null;
        cVarD.f20398d = null;
        return cVarD.f20396b;
    }

    public int size() {
        return this.f20394d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
