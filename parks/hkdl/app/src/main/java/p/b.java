package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c<K, V> f20801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<K, V> f20802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f20803c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20804d = 0;

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f20808d;
        }

        @Override // p.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f20807c;
        }
    }

    /* JADX INFO: renamed from: p.b$b, reason: collision with other inner class name */
    private static class C0262b<K, V> extends e<K, V> {
        C0262b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f20807c;
        }

        @Override // p.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f20808d;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f20805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f20806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<K, V> f20807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<K, V> f20808d;

        c(K k6, V v6) {
            this.f20805a = k6;
            this.f20806b = v6;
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
            return this.f20805a.equals(cVar.f20805a) && this.f20806b.equals(cVar.f20806b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f20805a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f20806b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f20806b.hashCode() ^ this.f20805a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v6) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f20805a + "=" + this.f20806b;
        }
    }

    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<K, V> f20809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20810b = true;

        d() {
        }

        @Override // p.b.f
        void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f20809a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f20808d;
                this.f20809a = cVar3;
                this.f20810b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f20810b) {
                this.f20810b = false;
                this.f20809a = b.this.f20801a;
            } else {
                c<K, V> cVar = this.f20809a;
                this.f20809a = cVar != null ? cVar.f20807c : null;
            }
            return this.f20809a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f20810b) {
                return b.this.f20801a != null;
            }
            c<K, V> cVar = this.f20809a;
            return (cVar == null || cVar.f20807c == null) ? false : true;
        }
    }

    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c<K, V> f20812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c<K, V> f20813b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f20812a = cVar2;
            this.f20813b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f20813b;
            c<K, V> cVar2 = this.f20812a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // p.b.f
        public void a(c<K, V> cVar) {
            if (this.f20812a == cVar && cVar == this.f20813b) {
                this.f20813b = null;
                this.f20812a = null;
            }
            c<K, V> cVar2 = this.f20812a;
            if (cVar2 == cVar) {
                this.f20812a = b(cVar2);
            }
            if (this.f20813b == cVar) {
                this.f20813b = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f20813b;
            this.f20813b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20813b != null;
        }
    }

    public static abstract class f<K, V> {
        abstract void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> a() {
        return this.f20801a;
    }

    protected c<K, V> c(K k6) {
        c<K, V> cVar = this.f20801a;
        while (cVar != null && !cVar.f20805a.equals(k6)) {
            cVar = cVar.f20807c;
        }
        return cVar;
    }

    public b<K, V>.d d() {
        b<K, V>.d dVar = new d();
        this.f20803c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0262b c0262b = new C0262b(this.f20802b, this.f20801a);
        this.f20803c.put(c0262b, Boolean.FALSE);
        return c0262b;
    }

    public Map.Entry<K, V> e() {
        return this.f20802b;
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

    c<K, V> f(K k6, V v6) {
        c<K, V> cVar = new c<>(k6, v6);
        this.f20804d++;
        c<K, V> cVar2 = this.f20802b;
        if (cVar2 == null) {
            this.f20801a = cVar;
            this.f20802b = cVar;
            return cVar;
        }
        cVar2.f20807c = cVar;
        cVar.f20808d = cVar2;
        this.f20802b = cVar;
        return cVar;
    }

    public V g(K k6, V v6) {
        c<K, V> cVarC = c(k6);
        if (cVarC != null) {
            return cVarC.f20806b;
        }
        f(k6, v6);
        return null;
    }

    public V h(K k6) {
        c<K, V> cVarC = c(k6);
        if (cVarC == null) {
            return null;
        }
        this.f20804d--;
        if (!this.f20803c.isEmpty()) {
            Iterator<f<K, V>> it = this.f20803c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarC);
            }
        }
        c<K, V> cVar = cVarC.f20808d;
        if (cVar != null) {
            cVar.f20807c = cVarC.f20807c;
        } else {
            this.f20801a = cVarC.f20807c;
        }
        c<K, V> cVar2 = cVarC.f20807c;
        if (cVar2 != null) {
            cVar2.f20808d = cVar;
        } else {
            this.f20802b = cVar;
        }
        cVarC.f20807c = null;
        cVarC.f20808d = null;
        return cVarC.f20806b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f20801a, this.f20802b);
        this.f20803c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f20804d;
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
