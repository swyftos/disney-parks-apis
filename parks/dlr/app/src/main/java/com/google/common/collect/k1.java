package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class k1<K, V> extends l1<K, V> {
    private static final long serialVersionUID = 1;
    transient int h;
    private transient b<K, V> i;

    class a implements Iterator<Map.Entry<K, V>> {
        b<K, V> a;
        b<K, V> b;

        a() {
            this.a = k1.this.i.c();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            b<K, V> bVar = this.a;
            this.b = bVar;
            this.a = bVar.c();
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a != k1.this.i;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.s.z(this.b != null, "no calls to next() since the last call to remove()");
            k1.this.remove(this.b.getKey(), this.b.getValue());
            this.b = null;
        }
    }

    static final class b<K, V> extends t0<K, V> implements d<K, V> {
        final int c;
        b<K, V> d;
        private d<K, V> e;
        private d<K, V> f;
        private b<K, V> g;
        private b<K, V> h;

        b(K k, V v, int i, b<K, V> bVar) {
            super(k, v);
            this.c = i;
            this.d = bVar;
        }

        static <K, V> b<K, V> h() {
            return new b<>(null, null, 0, null);
        }

        @Override // com.google.common.collect.k1.d
        public d<K, V> a() {
            d<K, V> dVar = this.e;
            Objects.requireNonNull(dVar);
            return dVar;
        }

        public b<K, V> b() {
            b<K, V> bVar = this.g;
            Objects.requireNonNull(bVar);
            return bVar;
        }

        public b<K, V> c() {
            b<K, V> bVar = this.h;
            Objects.requireNonNull(bVar);
            return bVar;
        }

        @Override // com.google.common.collect.k1.d
        public void d(d<K, V> dVar) {
            this.f = dVar;
        }

        @Override // com.google.common.collect.k1.d
        public void e(d<K, V> dVar) {
            this.e = dVar;
        }

        boolean f(Object obj, int i) {
            return this.c == i && com.google.common.base.o.a(getValue(), obj);
        }

        @Override // com.google.common.collect.k1.d
        public d<K, V> g() {
            d<K, V> dVar = this.f;
            Objects.requireNonNull(dVar);
            return dVar;
        }

        public void i(b<K, V> bVar) {
            this.g = bVar;
        }

        public void j(b<K, V> bVar) {
            this.h = bVar;
        }
    }

    final class c extends t2.d<V> implements d<K, V> {
        private final K a;
        b<K, V>[] b;
        private int c = 0;
        private int d = 0;
        private d<K, V> e = this;
        private d<K, V> f = this;

        class a implements Iterator<V> {
            d<K, V> a;
            b<K, V> b;
            int c;

            a() {
                this.a = c.this.e;
                this.c = c.this.d;
            }

            private void a() {
                if (c.this.d != this.c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                return this.a != c.this;
            }

            @Override // java.util.Iterator
            public V next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                b<K, V> bVar = (b) this.a;
                V value = bVar.getValue();
                this.b = bVar;
                this.a = bVar.g();
                return value;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                com.google.common.base.s.z(this.b != null, "no calls to next() since the last call to remove()");
                c.this.remove(this.b.getValue());
                this.c = c.this.d;
                this.b = null;
            }
        }

        c(K k, int i) {
            this.a = k;
            this.b = new b[q0.a(i, 1.0d)];
        }

        private int i() {
            return this.b.length - 1;
        }

        private void j() {
            if (q0.b(this.c, this.b.length, 1.0d)) {
                int length = this.b.length * 2;
                b<K, V>[] bVarArr = new b[length];
                this.b = bVarArr;
                int i = length - 1;
                for (d<K, V> dVarG = this.e; dVarG != this; dVarG = dVarG.g()) {
                    b<K, V> bVar = (b) dVarG;
                    int i2 = bVar.c & i;
                    bVar.d = bVarArr[i2];
                    bVarArr[i2] = bVar;
                }
            }
        }

        @Override // com.google.common.collect.k1.d
        public d<K, V> a() {
            return this.f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(V v) {
            int iD = q0.d(v);
            int i = i() & iD;
            b<K, V> bVar = this.b[i];
            for (b<K, V> bVar2 = bVar; bVar2 != null; bVar2 = bVar2.d) {
                if (bVar2.f(v, iD)) {
                    return false;
                }
            }
            b<K, V> bVar3 = new b<>(this.a, v, iD, bVar);
            k1.b0(this.f, bVar3);
            k1.b0(bVar3, this);
            k1.a0(k1.this.i.b(), bVar3);
            k1.a0(bVar3, k1.this.i);
            this.b[i] = bVar3;
            this.c++;
            this.d++;
            j();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
            for (d<K, V> dVarG = this.e; dVarG != this; dVarG = dVarG.g()) {
                k1.X((b) dVarG);
            }
            k1.b0(this, this);
            this.d++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            int iD = q0.d(obj);
            for (b<K, V> bVar = this.b[i() & iD]; bVar != null; bVar = bVar.d) {
                if (bVar.f(obj, iD)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.k1.d
        public void d(d<K, V> dVar) {
            this.e = dVar;
        }

        @Override // com.google.common.collect.k1.d
        public void e(d<K, V> dVar) {
            this.f = dVar;
        }

        @Override // com.google.common.collect.k1.d
        public d<K, V> g() {
            return this.e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = q0.d(obj);
            int i = i() & iD;
            b<K, V> bVar = null;
            for (b<K, V> bVar2 = this.b[i]; bVar2 != null; bVar2 = bVar2.d) {
                if (bVar2.f(obj, iD)) {
                    if (bVar == null) {
                        this.b[i] = bVar2.d;
                    } else {
                        bVar.d = bVar2.d;
                    }
                    k1.Z(bVar2);
                    k1.X(bVar2);
                    this.c--;
                    this.d++;
                    return true;
                }
                bVar = bVar2;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c;
        }
    }

    private interface d<K, V> {
        d<K, V> a();

        void d(d<K, V> dVar);

        void e(d<K, V> dVar);

        d<K, V> g();
    }

    private k1(int i, int i2) {
        super(e2.e(i));
        this.h = 2;
        r.b(i2, "expectedValuesPerKey");
        this.h = i2;
        b<K, V> bVarH = b.h();
        this.i = bVarH;
        a0(bVarH, bVarH);
    }

    public static <K, V> k1<K, V> V() {
        return new k1<>(16, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void X(b<K, V> bVar) {
        a0(bVar.b(), bVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void Z(d<K, V> dVar) {
        b0(dVar.a(), dVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void a0(b<K, V> bVar, b<K, V> bVar2) {
        bVar.j(bVar2);
        bVar2.i(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void b0(d<K, V> dVar, d<K, V> dVar2) {
        dVar.d(dVar2);
        dVar2.e(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        b<K, V> bVarH = b.h();
        this.i = bVarH;
        a0(bVarH, bVarH);
        this.h = 2;
        int i = objectInputStream.readInt();
        Map mapE = e2.e(12);
        for (int i2 = 0; i2 < i; i2++) {
            Object object = objectInputStream.readObject();
            mapE.put(object, z(object));
        }
        int i3 = objectInputStream.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            Object object2 = objectInputStream.readObject();
            Object object3 = objectInputStream.readObject();
            Collection collection = (Collection) mapE.get(object2);
            Objects.requireNonNull(collection);
            collection.add(object3);
        }
        F(mapE);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(keySet().size());
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : a()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.j, com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.r1
    /* JADX INFO: renamed from: L */
    public Set<Map.Entry<K, V>> a() {
        return super.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.j
    /* JADX INFO: renamed from: M */
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.j
    /* JADX INFO: renamed from: N */
    public /* bridge */ /* synthetic */ Set d(Object obj) {
        return super.d(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Set<V> y() {
        return e2.f(this.h);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ v1 b() {
        return super.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean c(Object obj, Iterable iterable) {
        return super.c(obj, iterable);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.r1
    public void clear() {
        super.clear();
        b<K, V> bVar = this.i;
        a0(bVar, bVar);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ Map e() {
        return super.e();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean f(Object obj, Object obj2) {
        return super.f(obj, obj2);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ boolean g(Object obj) {
        return super.g(obj);
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public Set<K> keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g
    Iterator<Map.Entry<K, V>> m() {
        return new a();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g
    Iterator<V> o() {
        return q1.P(m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.j, com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.g, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.r1
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.g
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.g, com.google.common.collect.r1
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.d
    Collection<V> z(K k) {
        return new c(k, this.h);
    }
}
