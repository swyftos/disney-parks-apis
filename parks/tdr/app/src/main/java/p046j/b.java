package p046j;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SafeIterableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c<K, V> f17823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<K, V> f17824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f17825c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17826d = 0;

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f17830d;
        }

        @Override // j.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f17829c;
        }
    }

    /* JADX INFO: renamed from: j.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static class C0182b<K, V> extends e<K, V> {
        C0182b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f17829c;
        }

        @Override // j.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f17830d;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f17827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f17828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<K, V> f17829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<K, V> f17830d;

        c(K k5, V v4) {
            this.f17827a = k5;
            this.f17828b = v4;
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
            return this.f17827a.equals(cVar.f17827a) && this.f17828b.equals(cVar.f17828b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f17827a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f17828b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f17828b.hashCode() ^ this.f17827a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v4) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f17827a + "=" + this.f17828b;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<K, V> f17831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17832b = true;

        d() {
        }

        @Override // j.b.f
        void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f17831a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f17830d;
                this.f17831a = cVar3;
                this.f17832b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f17832b) {
                this.f17832b = false;
                this.f17831a = b.this.f17823a;
            } else {
                c<K, V> cVar = this.f17831a;
                this.f17831a = cVar != null ? cVar.f17829c : null;
            }
            return this.f17831a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f17832b) {
                return b.this.f17823a != null;
            }
            c<K, V> cVar = this.f17831a;
            return (cVar == null || cVar.f17829c == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c<K, V> f17834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c<K, V> f17835b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f17834a = cVar2;
            this.f17835b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f17835b;
            c<K, V> cVar2 = this.f17834a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // j.b.f
        public void a(c<K, V> cVar) {
            if (this.f17834a == cVar && cVar == this.f17835b) {
                this.f17835b = null;
                this.f17834a = null;
            }
            c<K, V> cVar2 = this.f17834a;
            if (cVar2 == cVar) {
                this.f17834a = b(cVar2);
            }
            if (this.f17835b == cVar) {
                this.f17835b = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f17835b;
            this.f17835b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f17835b != null;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static abstract class f<K, V> {
        abstract void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> a() {
        return this.f17823a;
    }

    protected c<K, V> d(K k5) {
        c<K, V> cVar = this.f17823a;
        while (cVar != null && !cVar.f17827a.equals(k5)) {
            cVar = cVar.f17829c;
        }
        return cVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0182b c0182b = new C0182b(this.f17824b, this.f17823a);
        this.f17825c.put(c0182b, Boolean.FALSE);
        return c0182b;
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

    public b<K, V>.d g() {
        b<K, V>.d dVar = new d();
        this.f17825c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry<K, V> h() {
        return this.f17824b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    c<K, V> i(K k5, V v4) {
        c<K, V> cVar = new c<>(k5, v4);
        this.f17826d++;
        c<K, V> cVar2 = this.f17824b;
        if (cVar2 == null) {
            this.f17823a = cVar;
            this.f17824b = cVar;
            return cVar;
        }
        cVar2.f17829c = cVar;
        cVar.f17830d = cVar2;
        this.f17824b = cVar;
        return cVar;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f17823a, this.f17824b);
        this.f17825c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public V j(K k5, V v4) {
        c<K, V> cVarD = d(k5);
        if (cVarD != null) {
            return cVarD.f17828b;
        }
        i(k5, v4);
        return null;
    }

    public V k(K k5) {
        c<K, V> cVarD = d(k5);
        if (cVarD == null) {
            return null;
        }
        this.f17826d--;
        if (!this.f17825c.isEmpty()) {
            Iterator<f<K, V>> it = this.f17825c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarD);
            }
        }
        c<K, V> cVar = cVarD.f17830d;
        if (cVar != null) {
            cVar.f17829c = cVarD.f17829c;
        } else {
            this.f17823a = cVarD.f17829c;
        }
        c<K, V> cVar2 = cVarD.f17829c;
        if (cVar2 != null) {
            cVar2.f17830d = cVar;
        } else {
            this.f17824b = cVar;
        }
        cVarD.f17829c = null;
        cVarD.f17830d = null;
        return cVarD.f17828b;
    }

    public int size() {
        return this.f17826d;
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
