package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c<K, V> f19736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<K, V> f19737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f19738c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19739d = 0;

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f19743d;
        }

        @Override // p.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f19742c;
        }
    }

    /* JADX INFO: renamed from: p.b$b, reason: collision with other inner class name */
    private static class C0241b<K, V> extends e<K, V> {
        C0241b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f19742c;
        }

        @Override // p.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f19743d;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f19740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f19741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<K, V> f19742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<K, V> f19743d;

        c(K k6, V v5) {
            this.f19740a = k6;
            this.f19741b = v5;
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
            return this.f19740a.equals(cVar.f19740a) && this.f19741b.equals(cVar.f19741b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f19740a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f19741b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f19741b.hashCode() ^ this.f19740a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v5) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f19740a + "=" + this.f19741b;
        }
    }

    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<K, V> f19744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19745b = true;

        d() {
        }

        @Override // p.b.f
        void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f19744a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f19743d;
                this.f19744a = cVar3;
                this.f19745b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f19745b) {
                this.f19745b = false;
                this.f19744a = b.this.f19736a;
            } else {
                c<K, V> cVar = this.f19744a;
                this.f19744a = cVar != null ? cVar.f19742c : null;
            }
            return this.f19744a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f19745b) {
                return b.this.f19736a != null;
            }
            c<K, V> cVar = this.f19744a;
            return (cVar == null || cVar.f19742c == null) ? false : true;
        }
    }

    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c<K, V> f19747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c<K, V> f19748b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f19747a = cVar2;
            this.f19748b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f19748b;
            c<K, V> cVar2 = this.f19747a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // p.b.f
        public void a(c<K, V> cVar) {
            if (this.f19747a == cVar && cVar == this.f19748b) {
                this.f19748b = null;
                this.f19747a = null;
            }
            c<K, V> cVar2 = this.f19747a;
            if (cVar2 == cVar) {
                this.f19747a = b(cVar2);
            }
            if (this.f19748b == cVar) {
                this.f19748b = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f19748b;
            this.f19748b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f19748b != null;
        }
    }

    public static abstract class f<K, V> {
        abstract void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> a() {
        return this.f19736a;
    }

    protected c<K, V> d(K k6) {
        c<K, V> cVar = this.f19736a;
        while (cVar != null && !cVar.f19740a.equals(k6)) {
            cVar = cVar.f19742c;
        }
        return cVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0241b c0241b = new C0241b(this.f19737b, this.f19736a);
        this.f19738c.put(c0241b, Boolean.FALSE);
        return c0241b;
    }

    public b<K, V>.d e() {
        b<K, V>.d dVar = new d();
        this.f19738c.put(dVar, Boolean.FALSE);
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
        return this.f19737b;
    }

    c<K, V> h(K k6, V v5) {
        c<K, V> cVar = new c<>(k6, v5);
        this.f19739d++;
        c<K, V> cVar2 = this.f19737b;
        if (cVar2 == null) {
            this.f19736a = cVar;
            this.f19737b = cVar;
            return cVar;
        }
        cVar2.f19742c = cVar;
        cVar.f19743d = cVar2;
        this.f19737b = cVar;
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
            return cVarD.f19741b;
        }
        h(k6, v5);
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f19736a, this.f19737b);
        this.f19738c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public V j(K k6) {
        c<K, V> cVarD = d(k6);
        if (cVarD == null) {
            return null;
        }
        this.f19739d--;
        if (!this.f19738c.isEmpty()) {
            Iterator<f<K, V>> it = this.f19738c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarD);
            }
        }
        c<K, V> cVar = cVarD.f19743d;
        if (cVar != null) {
            cVar.f19742c = cVarD.f19742c;
        } else {
            this.f19736a = cVarD.f19742c;
        }
        c<K, V> cVar2 = cVarD.f19742c;
        if (cVar2 != null) {
            cVar2.f19743d = cVar;
        } else {
            this.f19737b = cVar;
        }
        cVarD.f19742c = null;
        cVarD.f19743d = null;
        return cVarD.f19741b;
    }

    public int size() {
        return this.f19739d;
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
