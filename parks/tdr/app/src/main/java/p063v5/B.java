package p063v5;

import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import v5.B.h;
import v5.B.m;

/* JADX INFO: compiled from: MapMakerInternalMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class B<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final z<Object, Object, d> j = new C1906a();
    final transient int a;
    final transient int b;
    final transient m<K, V, E, S>[] c;
    final int d;
    final p059u5.e<Object> e;
    final transient i<K, V, E, S> f;
    transient Set<K> g;
    transient Collection<V> h;
    transient Set<Map.Entry<K, V>> i;

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class A<K, V, E extends h<K, V, E>> extends WeakReference<V> implements z<K, V, E> {

        @Weak
        final E a;

        A(ReferenceQueue<V> referenceQueue, V v, E e) {
            super(v, referenceQueue);
            this.a = e;
        }

        @Override // v5.B.z
        public z<K, V, E> a(ReferenceQueue<V> referenceQueue, E e) {
            return new A(referenceQueue, get(), e);
        }

        @Override // v5.B.z
        public E b() {
            return this.a;
        }
    }

    /* JADX INFO: renamed from: v5.B$B, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class C0111B extends AbstractC1911e<K, V> {
        final K a;
        V b;

        C0111B(K k, V v) {
            this.a = k;
            this.b = v;
        }

        @Override // p063v5.AbstractC1911e, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.a.equals(entry.getKey()) && this.b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // p063v5.AbstractC1911e, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // p063v5.AbstractC1911e, java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // p063v5.AbstractC1911e, java.util.Map.Entry
        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) B.this.put(this.a, v);
            this.b = v;
            return v2;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class b<K, V, E extends h<K, V, E>> implements h<K, V, E> {
        final K a;
        final int b;

        b(K k, int i) {
            this.a = k;
            this.b = i;
        }

        @Override // v5.B.h
        public final int b() {
            return this.b;
        }

        @Override // v5.B.h
        public E c() {
            return null;
        }

        @Override // v5.B.h
        public final K getKey() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {
        final int a;

        c(ReferenceQueue<K> referenceQueue, K k, int i) {
            super(k, referenceQueue);
            this.a = i;
        }

        @Override // v5.B.h
        public final int b() {
            return this.a;
        }

        @Override // v5.B.h
        public E c() {
            return null;
        }

        @Override // v5.B.h
        public final K getKey() {
            return get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class d implements h<Object, Object, d> {
        private d() {
            throw new AssertionError();
        }

        @Override // v5.B.h
        public int b() {
            throw new AssertionError();
        }

        @Override // v5.B.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d c() {
            throw new AssertionError();
        }

        @Override // v5.B.h
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // v5.B.h
        public Object getValue() {
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class e extends B<K, V, E, S>.g<Map.Entry<K, V>> {
        e(B b) {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class f extends l<Map.Entry<K, V>> {
        f() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            B.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = B.this.get(key)) != null && B.this.n().d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return B.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(B.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && B.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return B.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    abstract class g<T> implements Iterator<T> {
        int a;
        int b = -1;
        m<K, V, E, S> c;
        AtomicReferenceArray<E> d;
        E e;
        B<K, V, E, S>.C0111B f;
        B<K, V, E, S>.C0111B g;

        g() {
            this.a = B.this.c.length - 1;
            a();
        }

        final void a() {
            this.f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i = this.a;
                if (i < 0) {
                    return;
                }
                m<K, V, E, S>[] mVarArr = B.this.c;
                this.a = i - 1;
                m<K, V, E, S> mVar = mVarArr[i];
                this.c = mVar;
                if (mVar.b != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.c.e;
                    this.d = atomicReferenceArray;
                    this.b = atomicReferenceArray.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(E e) {
            m<K, V, E, S> mVar;
            try {
                Object key = e.getKey();
                Object objD = B.this.d(e);
                if (objD == null) {
                    return false;
                }
                this.f = new C0111B(key, objD);
                return true;
            } finally {
                this.c.r();
            }
        }

        B<K, V, E, S>.C0111B c() {
            B<K, V, E, S>.C0111B c0111b = this.f;
            if (c0111b == null) {
                throw new NoSuchElementException();
            }
            this.g = c0111b;
            a();
            return this.g;
        }

        boolean d() {
            E e = this.e;
            if (e == null) {
                return false;
            }
            while (true) {
                this.e = (E) e.c();
                E e2 = this.e;
                if (e2 == null) {
                    return false;
                }
                if (b(e2)) {
                    return true;
                }
                e = this.e;
            }
        }

        boolean e() {
            while (true) {
                int i = this.b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.d;
                this.b = i - 1;
                E e = atomicReferenceArray.get(i);
                this.e = e;
                if (e != null && (b(e) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            C1914h.c(this.g != null);
            B.this.remove(this.g.getKey());
            this.g = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface h<K, V, E extends h<K, V, E>> {
        int b();

        E c();

        K getKey();

        V getValue();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface i<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> {
        n a();

        E b(S s, K k, int i, E e);

        E c(S s, E e, E e2);

        void d(S s, E e, V v);

        S e(B<K, V, E, S> b, int i);
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class j extends B<K, V, E, S>.g<K> {
        j(B b) {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class k extends l<K> {
        k() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            B.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return B.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return B.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j(B.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return B.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return B.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    private static abstract class l<E> extends AbstractSet<E> {
        private l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return B.l(this).toArray();
        }

        /* synthetic */ l(C1906a c1906a) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) B.l(this).toArray(tArr);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class n {
        public static final n a = new a("STRONG", 0);
        public static final n b = new b("WEAK", 1);
        private static final /* synthetic */ n[] c = a();

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        final enum a extends n {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // v5.B.n
            p059u5.e<Object> b() {
                return p059u5.e.c();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        final enum b extends n {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // v5.B.n
            p059u5.e<Object> b() {
                return p059u5.e.f();
            }
        }

        private n(String str, int i) {
            super(str, i);
        }

        private static /* synthetic */ n[] a() {
            return new n[]{a, b};
        }

        public static n valueOf(String str) {
            return (n) Enum.valueOf(n.class, str);
        }

        public static n[] values() {
            return (n[]) c.clone();
        }

        abstract p059u5.e<Object> b();

        /* synthetic */ n(String str, int i, C1906a c1906a) {
            this(str, i);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class o<K, V> extends b<K, V, o<K, V>> implements h {
        private volatile V c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, o<K, V>, p<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) a;
            }

            @Override // v5.B.i
            public n a() {
                return n.a;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public o<K, V> c(p<K, V> pVar, o<K, V> oVar, o<K, V> oVar2) {
                o<K, V> oVarB = b(pVar, oVar.a, oVar.b, oVar2);
                ((o) oVarB).c = ((o) oVar).c;
                return oVarB;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public o<K, V> b(p<K, V> pVar, K k, int i, o<K, V> oVar) {
                return oVar == null ? new o<>(k, i, null) : new b(k, i, oVar);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public p<K, V> e(B<K, V, o<K, V>, p<K, V>> b, int i) {
                return new p<>(b, i);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(p<K, V> pVar, o<K, V> oVar, V v) {
                ((o) oVar).c = v;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends o<K, V> {
            private final o<K, V> d;

            b(K k, int i, o<K, V> oVar) {
                super(k, i, null);
                this.d = oVar;
            }

            @Override // v5.B.b, v5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public o<K, V> c() {
                return this.d;
            }
        }

        /* synthetic */ o(Object obj, int i, C1906a c1906a) {
            this(obj, i);
        }

        @Override // v5.B.h
        public final V getValue() {
            return this.c;
        }

        private o(K k, int i) {
            super(k, i);
            this.c = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class q<K, V> extends b<K, V, q<K, V>> implements y<K, V, q<K, V>> {
        private volatile z<K, V, q<K, V>> c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, q<K, V>, r<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) a;
            }

            @Override // v5.B.i
            public n a() {
                return n.b;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public q<K, V> c(r<K, V> rVar, q<K, V> qVar, q<K, V> qVar2) {
                if (m.n(qVar)) {
                    return null;
                }
                q<K, V> qVarB = b(rVar, qVar.a, qVar.b, qVar2);
                ((q) qVarB).c = ((q) qVar).c.a(((r) rVar).g, qVarB);
                return qVarB;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public q<K, V> b(r<K, V> rVar, K k, int i, q<K, V> qVar) {
                return qVar == null ? new q<>(k, i, null) : new b(k, i, qVar);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public r<K, V> e(B<K, V, q<K, V>, r<K, V>> b, int i) {
                return new r<>(b, i);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(r<K, V> rVar, q<K, V> qVar, V v) {
                z zVar = ((q) qVar).c;
                ((q) qVar).c = new A(((r) rVar).g, v, qVar);
                zVar.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends q<K, V> {
            private final q<K, V> d;

            b(K k, int i, q<K, V> qVar) {
                super(k, i, null);
                this.d = qVar;
            }

            @Override // v5.B.b, v5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public q<K, V> c() {
                return this.d;
            }
        }

        /* synthetic */ q(Object obj, int i, C1906a c1906a) {
            this(obj, i);
        }

        @Override // v5.B.y
        public final z<K, V, q<K, V>> a() {
            return this.c;
        }

        @Override // v5.B.h
        public final V getValue() {
            return this.c.get();
        }

        private q(K k, int i) {
            super(k, i);
            this.c = B.m();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class s extends B<K, V, E, S>.g<V> {
        s(B b) {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class t extends AbstractCollection<V> {
        t() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            B.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return B.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return B.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new s(B.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return B.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return B.l(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) B.l(this).toArray(tArr);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class u<K, V> extends c<K, V, u<K, V>> implements h {
        private volatile V b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, u<K, V>, v<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) a;
            }

            @Override // v5.B.i
            public n a() {
                return n.a;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public u<K, V> c(v<K, V> vVar, u<K, V> uVar, u<K, V> uVar2) {
                K key = uVar.getKey();
                if (key == null) {
                    return null;
                }
                u<K, V> uVarB = b(vVar, key, uVar.a, uVar2);
                ((u) uVarB).b = ((u) uVar).b;
                return uVarB;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public u<K, V> b(v<K, V> vVar, K k, int i, u<K, V> uVar) {
                return uVar == null ? new u<>(((v) vVar).g, k, i, null) : new b(((v) vVar).g, k, i, uVar, null);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public v<K, V> e(B<K, V, u<K, V>, v<K, V>> b, int i) {
                return new v<>(b, i);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(v<K, V> vVar, u<K, V> uVar, V v) {
                ((u) uVar).b = v;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends u<K, V> {
            private final u<K, V> c;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i, u uVar, C1906a c1906a) {
                this(referenceQueue, obj, i, uVar);
            }

            @Override // v5.B.c, v5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public u<K, V> c() {
                return this.c;
            }

            private b(ReferenceQueue<K> referenceQueue, K k, int i, u<K, V> uVar) {
                super(referenceQueue, k, i, null);
                this.c = uVar;
            }
        }

        /* synthetic */ u(ReferenceQueue referenceQueue, Object obj, int i, C1906a c1906a) {
            this(referenceQueue, obj, i);
        }

        @Override // v5.B.h
        public final V getValue() {
            return this.b;
        }

        private u(ReferenceQueue<K> referenceQueue, K k, int i) {
            super(referenceQueue, k, i);
            this.b = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class w<K, V> extends c<K, V, w<K, V>> implements y<K, V, w<K, V>> {
        private volatile z<K, V, w<K, V>> b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, w<K, V>, x<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) a;
            }

            @Override // v5.B.i
            public n a() {
                return n.b;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public w<K, V> c(x<K, V> xVar, w<K, V> wVar, w<K, V> wVar2) {
                K key = wVar.getKey();
                if (key == null || m.n(wVar)) {
                    return null;
                }
                w<K, V> wVarB = b(xVar, key, wVar.a, wVar2);
                ((w) wVarB).b = ((w) wVar).b.a(((x) xVar).h, wVarB);
                return wVarB;
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public w<K, V> b(x<K, V> xVar, K k, int i, w<K, V> wVar) {
                return wVar == null ? new w<>(((x) xVar).g, k, i) : new b(((x) xVar).g, k, i, wVar);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public x<K, V> e(B<K, V, w<K, V>, x<K, V>> b, int i) {
                return new x<>(b, i);
            }

            @Override // v5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(x<K, V> xVar, w<K, V> wVar, V v) {
                z zVar = ((w) wVar).b;
                ((w) wVar).b = new A(((x) xVar).h, v, wVar);
                zVar.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends w<K, V> {
            private final w<K, V> c;

            b(ReferenceQueue<K> referenceQueue, K k, int i, w<K, V> wVar) {
                super(referenceQueue, k, i);
                this.c = wVar;
            }

            @Override // v5.B.c, v5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public w<K, V> c() {
                return this.c;
            }
        }

        w(ReferenceQueue<K> referenceQueue, K k, int i) {
            super(referenceQueue, k, i);
            this.b = B.m();
        }

        @Override // v5.B.y
        public final z<K, V, w<K, V>> a() {
            return this.b;
        }

        @Override // v5.B.h
        public final V getValue() {
            return this.b.get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface y<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        z<K, V, E> a();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface z<K, V, E extends h<K, V, E>> {
        z<K, V, E> a(ReferenceQueue<V> referenceQueue, E e);

        E b();

        void clear();

        V get();
    }

    private B(p063v5.A a, i<K, V, E, S> iVar) {
        this.d = Math.min(a.a(), 65536);
        this.e = a.c();
        this.f = iVar;
        int iMin = Math.min(a.b(), 1073741824);
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        int i9 = 1;
        while (i9 < this.d) {
            i4++;
            i9 <<= 1;
        }
        this.b = 32 - i4;
        this.a = i9 - 1;
        this.c = f(i9);
        int i10 = iMin / i9;
        while (i3 < (i9 * i10 < iMin ? i10 + 1 : i10)) {
            i3 <<= 1;
        }
        while (true) {
            m<K, V, E, S>[] mVarArr = this.c;
            if (i2 >= mVarArr.length) {
                return;
            }
            mVarArr[i2] = c(i3);
            i2++;
        }
    }

    static <K, V> B<K, V, ? extends h<K, V, ?>, ?> b(p063v5.A a) {
        n nVarD = a.d();
        n nVar = n.a;
        if (nVarD == nVar && a.e() == nVar) {
            return new B<>(a, o.a.g());
        }
        if (a.d() == nVar && a.e() == n.b) {
            return new B<>(a, q.a.g());
        }
        n nVarD2 = a.d();
        n nVar2 = n.b;
        if (nVarD2 == nVar2 && a.e() == nVar) {
            return new B<>(a, u.a.g());
        }
        if (a.d() == nVar2 && a.e() == nVar2) {
            return new B<>(a, w.a.g());
        }
        throw new AssertionError();
    }

    static int i(int i2) {
        int i3 = i2 + ((i2 << 15) ^ (-12931));
        int i4 = i3 ^ (i3 >>> 10);
        int i9 = i4 + (i4 << 3);
        int i10 = i9 ^ (i9 >>> 6);
        int i11 = i10 + (i10 << 2) + (i10 << 14);
        return i11 ^ (i11 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> l(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        C1929x.a(arrayList, collection.iterator());
        return arrayList;
    }

    static <K, V, E extends h<K, V, E>> z<K, V, E> m() {
        return (z<K, V, E>) j;
    }

    m<K, V, E, S> c(int i2) {
        return this.f.e(this, i2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (m<K, V, E, S> mVar : this.c) {
            mVar.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iE = e(obj);
        return k(iE).c(obj, iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z2 = false;
        if (obj == null) {
            return false;
        }
        m<K, V, E, S>[] mVarArr = this.c;
        long j2 = -1;
        int i2 = 0;
        while (i2 < 3) {
            int length = mVarArr.length;
            long j3 = 0;
            for (?? r10 = z2; r10 < length; r10++) {
                m<K, V, E, S> mVar = mVarArr[r10];
                int i3 = mVar.b;
                AtomicReferenceArray<E> atomicReferenceArray = mVar.e;
                for (?? r13 = z2; r13 < atomicReferenceArray.length(); r13++) {
                    E eC = atomicReferenceArray.get(r13);
                    while (eC != null) {
                        V vL = mVar.l(eC);
                        boolean z3 = z2;
                        if (vL != null && n().d(obj, vL)) {
                            return true;
                        }
                        eC = eC.c();
                        z2 = z3;
                    }
                }
                j3 += (long) mVar.c;
                z2 = z2;
            }
            boolean z8 = z2;
            if (j3 == j2) {
                return z8;
            }
            i2++;
            j2 = j3;
            z2 = z8;
        }
        return z2;
    }

    V d(E e2) {
        if (e2.getKey() == null) {
            return null;
        }
        return (V) e2.getValue();
    }

    int e(Object obj) {
        return i(this.e.e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.i;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.i = fVar;
        return fVar;
    }

    final m<K, V, E, S>[] f(int i2) {
        return new m[i2];
    }

    void g(E e2) {
        int iB = e2.b();
        k(iB).u(e2, iB);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return k(iE).h(obj, iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void h(z<K, V, E> zVar) {
        h hVarB = zVar.b();
        int iB = hVarB.b();
        k(iB).v(hVarB.getKey(), iB, zVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        m<K, V, E, S>[] mVarArr = this.c;
        long j2 = 0;
        for (int i2 = 0; i2 < mVarArr.length; i2++) {
            if (mVarArr[i2].b != 0) {
                return false;
            }
            j2 += (long) mVarArr[i2].c;
        }
        if (j2 == 0) {
            return true;
        }
        for (int i3 = 0; i3 < mVarArr.length; i3++) {
            if (mVarArr[i3].b != 0) {
                return false;
            }
            j2 -= (long) mVarArr[i3].c;
        }
        return j2 == 0;
    }

    m<K, V, E, S> k(int i2) {
        return this.c[this.a & (i2 >>> this.b)];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.g;
        if (set != null) {
            return set;
        }
        k kVar = new k();
        this.g = kVar;
        return kVar;
    }

    p059u5.e<Object> n() {
        return this.f.a().b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k2, V v2) {
        p059u5.m.j(k2);
        p059u5.m.j(v2);
        int iE = e(k2);
        return k(iE).t(k2, iE, v2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k2, V v2) {
        p059u5.m.j(k2);
        p059u5.m.j(v2);
        int iE = e(k2);
        return k(iE).t(k2, iE, v2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return k(iE).w(obj, iE);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k2, V v2, V v3) {
        p059u5.m.j(k2);
        p059u5.m.j(v3);
        if (v2 == null) {
            return false;
        }
        int iE = e(k2);
        return k(iE).A(k2, iE, v2, v3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j2 = 0;
        for (m<K, V, E, S> mVar : this.c) {
            j2 += (long) mVar.b;
        }
        return p075y5.f.l(j2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.h;
        if (collection != null) {
            return collection;
        }
        t tVar = new t();
        this.h = tVar;
        return tVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iE = e(obj);
        return k(iE).x(obj, iE, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k2, V v2) {
        p059u5.m.j(k2);
        p059u5.m.j(v2);
        int iE = e(k2);
        return k(iE).z(k2, iE, v2);
    }

    /* JADX INFO: renamed from: v5.B$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    class C1906a implements z<Object, Object, d> {
        C1906a() {
        }

        @Override // v5.B.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d b() {
            return null;
        }

        @Override // v5.B.z
        public Object get() {
            return null;
        }

        @Override // v5.B.z
        public void clear() {
        }

        @Override // v5.B.z
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public z<Object, Object, d> a(ReferenceQueue<Object> referenceQueue, d dVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class m<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends ReentrantLock {

        @Weak
        final B<K, V, E, S> a;
        volatile int b;
        int c;
        int d;
        volatile AtomicReferenceArray<E> e;
        final AtomicInteger f = new AtomicInteger();

        m(B<K, V, E, S> b, int i) {
            this.a = b;
            m(q(i));
        }

        static <K, V, E extends h<K, V, E>> boolean n(E e) {
            return e.getValue() == null;
        }

        boolean A(K k, int i, V v, V v2) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (h hVarC = e; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i && key != null && this.a.e.d(k, key)) {
                        Object value = hVarC.getValue();
                        if (value != null) {
                            if (!this.a.n().d(v, value)) {
                                return false;
                            }
                            this.c++;
                            E(hVarC, v2);
                            return true;
                        }
                        if (n(hVarC)) {
                            this.c++;
                            h hVarY = y(e, hVarC);
                            int i2 = this.b - 1;
                            atomicReferenceArray.set(length, (E) hVarY);
                            this.b = i2;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        void B() {
            C();
        }

        void C() {
            if (tryLock()) {
                try {
                    p();
                    this.f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        abstract S D();

        void E(E e, V v) {
            this.a.f.d(D(), e, v);
        }

        void F() {
            if (tryLock()) {
                try {
                    p();
                } finally {
                    unlock();
                }
            }
        }

        void a() {
            if (this.b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.e;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    o();
                    this.f.set(0);
                    this.c++;
                    this.b = 0;
                } finally {
                    unlock();
                }
            }
        }

        <T> void b(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        boolean c(Object obj, int i) {
            try {
                boolean z = false;
                if (this.b == 0) {
                    return false;
                }
                h hVarK = k(obj, i);
                if (hVarK != null && hVarK.getValue() != null) {
                    z = true;
                }
                return z;
            } finally {
                r();
            }
        }

        E d(E e, E e2) {
            return (E) this.a.f.c(D(), e, e2);
        }

        void e(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.g((h) referencePoll);
                i++;
            } while (i != 16);
        }

        void f(ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.h((z) referencePoll);
                i++;
            } while (i != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void g() {
            AtomicReferenceArray<E> atomicReferenceArray = this.e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.b;
            AtomicReferenceArray<E> atomicReferenceArrayQ = q(length << 1);
            this.d = (atomicReferenceArrayQ.length() * 3) / 4;
            int length2 = atomicReferenceArrayQ.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                E eC = atomicReferenceArray.get(i2);
                if (eC != null) {
                    h hVarC = eC.c();
                    int iB = eC.b() & length2;
                    if (hVarC == null) {
                        atomicReferenceArrayQ.set(iB, eC);
                    } else {
                        h hVar = eC;
                        while (hVarC != null) {
                            int iB2 = hVarC.b() & length2;
                            if (iB2 != iB) {
                                hVar = hVarC;
                                iB = iB2;
                            }
                            hVarC = hVarC.c();
                        }
                        atomicReferenceArrayQ.set(iB, hVar);
                        while (eC != hVar) {
                            int iB3 = eC.b() & length2;
                            h hVarD = d(eC, (h) atomicReferenceArrayQ.get(iB3));
                            if (hVarD != null) {
                                atomicReferenceArrayQ.set(iB3, hVarD);
                            } else {
                                i--;
                            }
                            eC = eC.c();
                        }
                    }
                }
            }
            this.e = atomicReferenceArrayQ;
            this.b = i;
        }

        V h(Object obj, int i) {
            try {
                h hVarK = k(obj, i);
                if (hVarK == null) {
                    return null;
                }
                V v = (V) hVarK.getValue();
                if (v == null) {
                    F();
                }
                return v;
            } finally {
                r();
            }
        }

        E i(Object obj, int i) {
            if (this.b == 0) {
                return null;
            }
            for (E e = (E) j(i); e != null; e = (E) e.c()) {
                if (e.b() == i) {
                    Object key = e.getKey();
                    if (key == null) {
                        F();
                    } else if (this.a.e.d(obj, key)) {
                        return e;
                    }
                }
            }
            return null;
        }

        E j(int i) {
            AtomicReferenceArray<E> atomicReferenceArray = this.e;
            return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
        }

        E k(Object obj, int i) {
            return (E) i(obj, i);
        }

        V l(E e) {
            if (e.getKey() == null) {
                F();
                return null;
            }
            V v = (V) e.getValue();
            if (v != null) {
                return v;
            }
            F();
            return null;
        }

        void m(AtomicReferenceArray<E> atomicReferenceArray) {
            this.d = (atomicReferenceArray.length() * 3) / 4;
            this.e = atomicReferenceArray;
        }

        AtomicReferenceArray<E> q(int i) {
            return new AtomicReferenceArray<>(i);
        }

        void r() {
            if ((this.f.incrementAndGet() & 63) == 0) {
                B();
            }
        }

        void s() {
            C();
        }

        V t(K k, int i, V v, boolean z) {
            lock();
            try {
                s();
                int i2 = this.b + 1;
                if (i2 > this.d) {
                    g();
                    i2 = this.b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (h hVarC = e; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i && key != null && this.a.e.d(k, key)) {
                        V v2 = (V) hVarC.getValue();
                        if (v2 == null) {
                            this.c++;
                            E(hVarC, v);
                            this.b = this.b;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.c++;
                        E(hVarC, v);
                        return v2;
                    }
                }
                this.c++;
                h hVarB = this.a.f.b(D(), k, i, e);
                E(hVarB, v);
                atomicReferenceArray.set(length, (E) hVarB);
                this.b = i2;
                return null;
            } finally {
                unlock();
            }
        }

        boolean u(E e, int i) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = i & (atomicReferenceArray.length() - 1);
                E e2 = atomicReferenceArray.get(length);
                for (h hVarC = e2; hVarC != null; hVarC = hVarC.c()) {
                    if (hVarC == e) {
                        this.c++;
                        h hVarY = y(e2, hVarC);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.b = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        boolean v(K k, int i, z<K, V, E> zVar) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (h hVarC = e; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i && key != null && this.a.e.d(k, key)) {
                        if (((y) hVarC).a() != zVar) {
                            return false;
                        }
                        this.c++;
                        h hVarY = y(e, hVarC);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.b = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        V w(Object obj, int i) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (h hVarC = e; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i && key != null && this.a.e.d(obj, key)) {
                        V v = (V) hVarC.getValue();
                        if (v == null && !n(hVarC)) {
                            return null;
                        }
                        this.c++;
                        h hVarY = y(e, hVarC);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.b = i2;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        boolean x(Object obj, int i, Object obj2) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                h hVarC = e;
                while (true) {
                    boolean z = false;
                    if (hVarC == null) {
                        return false;
                    }
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i && key != null && this.a.e.d(obj, key)) {
                        if (this.a.n().d(obj2, hVarC.getValue())) {
                            z = true;
                        } else if (!n(hVarC)) {
                            return false;
                        }
                        this.c++;
                        h hVarY = y(e, hVarC);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.b = i2;
                        return z;
                    }
                    hVarC = hVarC.c();
                }
            } finally {
                unlock();
            }
        }

        E y(E e, E e2) {
            int i = this.b;
            E e3 = (E) e2.c();
            while (e != e2) {
                h hVarD = d(e, e3);
                if (hVarD != null) {
                    e3 = (E) hVarD;
                } else {
                    i--;
                }
                e = (E) e.c();
            }
            this.b = i;
            return e3;
        }

        V z(K k, int i, V v) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (h hVarC = e; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i && key != null && this.a.e.d(k, key)) {
                        V v2 = (V) hVarC.getValue();
                        if (v2 != null) {
                            this.c++;
                            E(hVarC, v);
                            return v2;
                        }
                        if (n(hVarC)) {
                            this.c++;
                            h hVarY = y(e, hVarC);
                            int i2 = this.b - 1;
                            atomicReferenceArray.set(length, (E) hVarY);
                            this.b = i2;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        void o() {
        }

        void p() {
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class p<K, V> extends m<K, V, o<K, V>, p<K, V>> {
        p(B<K, V, o<K, V>, p<K, V>> b, int i) {
            super(b, i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // v5.B.m
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public p<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class r<K, V> extends m<K, V, q<K, V>, r<K, V>> {
        private final ReferenceQueue<V> g;

        r(B<K, V, q<K, V>, r<K, V>> b, int i) {
            super(b, i);
            this.g = new ReferenceQueue<>();
        }

        @Override // v5.B.m
        void o() {
            b(this.g);
        }

        @Override // v5.B.m
        void p() {
            f(this.g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // v5.B.m
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public r<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class v<K, V> extends m<K, V, u<K, V>, v<K, V>> {
        private final ReferenceQueue<K> g;

        v(B<K, V, u<K, V>, v<K, V>> b, int i) {
            super(b, i);
            this.g = new ReferenceQueue<>();
        }

        @Override // v5.B.m
        void o() {
            b(this.g);
        }

        @Override // v5.B.m
        void p() {
            e(this.g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // v5.B.m
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public v<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class x<K, V> extends m<K, V, w<K, V>, x<K, V>> {
        private final ReferenceQueue<K> g;
        private final ReferenceQueue<V> h;

        x(B<K, V, w<K, V>, x<K, V>> b, int i) {
            super(b, i);
            this.g = new ReferenceQueue<>();
            this.h = new ReferenceQueue<>();
        }

        @Override // v5.B.m
        void o() {
            b(this.g);
        }

        @Override // v5.B.m
        void p() {
            e(this.g);
            f(this.h);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // v5.B.m
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public x<K, V> D() {
            return this;
        }
    }
}
