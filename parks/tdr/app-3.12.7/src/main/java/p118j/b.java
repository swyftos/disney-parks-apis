package p118j;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SafeIterableMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c<K, V> f37513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<K, V> f37514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f37515c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37516d = 0;

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f37520d;
        }

        @Override // j.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f37519c;
        }
    }

    /* JADX INFO: renamed from: j.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static class C0347b<K, V> extends e<K, V> {
        C0347b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // j.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f37519c;
        }

        @Override // j.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f37520d;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f37517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f37518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<K, V> f37519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<K, V> f37520d;

        c(K k10, V v10) {
            this.f37517a = k10;
            this.f37518b = v10;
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
            return this.f37517a.equals(cVar.f37517a) && this.f37518b.equals(cVar.f37518b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f37517a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f37518b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f37518b.hashCode() ^ this.f37517a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f37517a + "=" + this.f37518b;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<K, V> f37521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f37522b = true;

        d() {
        }

        @Override // j.b.f
        void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f37521a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f37520d;
                this.f37521a = cVar3;
                this.f37522b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f37522b) {
                this.f37522b = false;
                this.f37521a = b.this.f37513a;
            } else {
                c<K, V> cVar = this.f37521a;
                this.f37521a = cVar != null ? cVar.f37519c : null;
            }
            return this.f37521a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f37522b) {
                return b.this.f37513a != null;
            }
            c<K, V> cVar = this.f37521a;
            return (cVar == null || cVar.f37519c == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c<K, V> f37524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c<K, V> f37525b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f37524a = cVar2;
            this.f37525b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f37525b;
            c<K, V> cVar2 = this.f37524a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // j.b.f
        public void a(c<K, V> cVar) {
            if (this.f37524a == cVar && cVar == this.f37525b) {
                this.f37525b = null;
                this.f37524a = null;
            }
            c<K, V> cVar2 = this.f37524a;
            if (cVar2 == cVar) {
                this.f37524a = b(cVar2);
            }
            if (this.f37525b == cVar) {
                this.f37525b = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f37525b;
            this.f37525b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f37525b != null;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    public static abstract class f<K, V> {
        abstract void a(c<K, V> cVar);
    }

    public Map.Entry<K, V> a() {
        return this.f37513a;
    }

    protected c<K, V> d(K k10) {
        c<K, V> cVar = this.f37513a;
        while (cVar != null && !cVar.f37517a.equals(k10)) {
            cVar = cVar.f37519c;
        }
        return cVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0347b c0347b = new C0347b(this.f37514b, this.f37513a);
        this.f37515c.put(c0347b, Boolean.FALSE);
        return c0347b;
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
        this.f37515c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry<K, V> h() {
        return this.f37514b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    c<K, V> i(K k10, V v10) {
        c<K, V> cVar = new c<>(k10, v10);
        this.f37516d++;
        c<K, V> cVar2 = this.f37514b;
        if (cVar2 == null) {
            this.f37513a = cVar;
            this.f37514b = cVar;
            return cVar;
        }
        cVar2.f37519c = cVar;
        cVar.f37520d = cVar2;
        this.f37514b = cVar;
        return cVar;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f37513a, this.f37514b);
        this.f37515c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public V j(K k10, V v10) {
        c<K, V> cVarD = d(k10);
        if (cVarD != null) {
            return cVarD.f37518b;
        }
        i(k10, v10);
        return null;
    }

    public V k(K k10) {
        c<K, V> cVarD = d(k10);
        if (cVarD == null) {
            return null;
        }
        this.f37516d--;
        if (!this.f37515c.isEmpty()) {
            Iterator<f<K, V>> it = this.f37515c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarD);
            }
        }
        c<K, V> cVar = cVarD.f37520d;
        if (cVar != null) {
            cVar.f37519c = cVarD.f37519c;
        } else {
            this.f37513a = cVarD.f37519c;
        }
        c<K, V> cVar2 = cVarD.f37519c;
        if (cVar2 != null) {
            cVar2.f37520d = cVar;
        } else {
            this.f37514b = cVar;
        }
        cVarD.f37519c = null;
        cVarD.f37520d = null;
        return cVarD.f37518b;
    }

    public int size() {
        return this.f37516d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
