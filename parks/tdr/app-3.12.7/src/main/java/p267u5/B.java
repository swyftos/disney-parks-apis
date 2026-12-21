package p267u5;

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
import u5.B.h;
import u5.B.m;

/* JADX INFO: compiled from: MapMakerInternalMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class B<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final z<Object, Object, d> f55039j = new C5154a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f55040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f55041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient m<K, V, E, S>[] f55042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f55043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final p254t5.e<Object> f55044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient i<K, V, E, S> f55045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient Set<K> f55046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient Collection<V> f55047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient Set<Map.Entry<K, V>> f55048i;

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class A<K, V, E extends h<K, V, E>> extends WeakReference<V> implements z<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Weak
        final E f55049a;

        A(ReferenceQueue<V> referenceQueue, V v10, E e10) {
            super(v10, referenceQueue);
            this.f55049a = e10;
        }

        @Override // u5.B.z
        public E a() {
            return this.f55049a;
        }

        @Override // u5.B.z
        public z<K, V, E> b(ReferenceQueue<V> referenceQueue, E e10) {
            return new A(referenceQueue, get(), e10);
        }
    }

    /* JADX INFO: renamed from: u5.B$B, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class C0506B extends AbstractC5159e<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f55050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        V f55051b;

        C0506B(K k10, V v10) {
            this.f55050a = k10;
            this.f55051b = v10;
        }

        @Override // p267u5.AbstractC5159e, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.f55050a.equals(entry.getKey()) && this.f55051b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // p267u5.AbstractC5159e, java.util.Map.Entry
        public K getKey() {
            return this.f55050a;
        }

        @Override // p267u5.AbstractC5159e, java.util.Map.Entry
        public V getValue() {
            return this.f55051b;
        }

        @Override // p267u5.AbstractC5159e, java.util.Map.Entry
        public int hashCode() {
            return this.f55051b.hashCode() ^ this.f55050a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = (V) B.this.put(this.f55050a, v10);
            this.f55051b = v10;
            return v11;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class b<K, V, E extends h<K, V, E>> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f55053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f55054b;

        b(K k10, int i10) {
            this.f55053a = k10;
            this.f55054b = i10;
        }

        @Override // u5.B.h
        public final int b() {
            return this.f55054b;
        }

        @Override // u5.B.h
        public E c() {
            return null;
        }

        @Override // u5.B.h
        public final K getKey() {
            return this.f55053a;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f55055a;

        c(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(k10, referenceQueue);
            this.f55055a = i10;
        }

        @Override // u5.B.h
        public final int b() {
            return this.f55055a;
        }

        @Override // u5.B.h
        public E c() {
            return null;
        }

        @Override // u5.B.h
        public final K getKey() {
            return get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class d implements h<Object, Object, d> {
        private d() {
            throw new AssertionError();
        }

        @Override // u5.B.h
        public int b() {
            throw new AssertionError();
        }

        @Override // u5.B.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d c() {
            throw new AssertionError();
        }

        @Override // u5.B.h
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // u5.B.h
        public Object getValue() {
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class e extends B<K, V, E, S>.g<Map.Entry<K, V>> {
        e(B b10) {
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
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = B.this.get(key)) != null && B.this.m().d(entry.getValue(), obj2);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55058b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        m<K, V, E, S> f55059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AtomicReferenceArray<E> f55060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        E f55061e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        B<K, V, E, S>.C0506B f55062f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        B<K, V, E, S>.C0506B f55063g;

        g() {
            this.f55057a = B.this.f55042c.length - 1;
            a();
        }

        final void a() {
            this.f55062f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i10 = this.f55057a;
                if (i10 < 0) {
                    return;
                }
                m<K, V, E, S>[] mVarArr = B.this.f55042c;
                this.f55057a = i10 - 1;
                m<K, V, E, S> mVar = mVarArr[i10];
                this.f55059c = mVar;
                if (mVar.f55067b != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f55059c.f55070e;
                    this.f55060d = atomicReferenceArray;
                    this.f55058b = atomicReferenceArray.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(E e10) {
            m<K, V, E, S> mVar;
            try {
                Object key = e10.getKey();
                Object objD = B.this.d(e10);
                if (objD == null) {
                    return false;
                }
                this.f55062f = new C0506B(key, objD);
                return true;
            } finally {
                this.f55059c.r();
            }
        }

        B<K, V, E, S>.C0506B c() {
            B<K, V, E, S>.C0506B c0506b = this.f55062f;
            if (c0506b == null) {
                throw new NoSuchElementException();
            }
            this.f55063g = c0506b;
            a();
            return this.f55063g;
        }

        boolean d() {
            E e10 = this.f55061e;
            if (e10 == null) {
                return false;
            }
            while (true) {
                this.f55061e = (E) e10.c();
                E e11 = this.f55061e;
                if (e11 == null) {
                    return false;
                }
                if (b(e11)) {
                    return true;
                }
                e10 = this.f55061e;
            }
        }

        boolean e() {
            while (true) {
                int i10 = this.f55058b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f55060d;
                this.f55058b = i10 - 1;
                E e10 = atomicReferenceArray.get(i10);
                this.f55061e = e10;
                if (e10 != null && (b(e10) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f55062f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            C5162h.c(this.f55063g != null);
            B.this.remove(this.f55063g.getKey());
            this.f55063g = null;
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
        E a(S s10, E e10, E e11);

        S b(B<K, V, E, S> b10, int i10);

        n c();

        void d(S s10, E e10, V v10);

        E e(S s10, K k10, int i10, E e10);
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class j extends B<K, V, E, S>.g<K> {
        j(B b10) {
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
            return B.k(this).toArray();
        }

        /* synthetic */ l(C5154a c5154a) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) B.k(this).toArray(tArr);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f55072a = new a("STRONG", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f55073b = new b("WEAK", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ n[] f55074c = a();

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        final enum a extends n {
            a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // u5.B.n
            p254t5.e<Object> b() {
                return p254t5.e.c();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        final enum b extends n {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // u5.B.n
            p254t5.e<Object> b() {
                return p254t5.e.f();
            }
        }

        private n(String str, int i10) {
            super(str, i10);
        }

        private static /* synthetic */ n[] a() {
            return new n[]{f55072a, f55073b};
        }

        public static n valueOf(String str) {
            return (n) Enum.valueOf(n.class, str);
        }

        public static n[] values() {
            return (n[]) f55074c.clone();
        }

        abstract p254t5.e<Object> b();

        /* synthetic */ n(String str, int i10, C5154a c5154a) {
            this(str, i10);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class o<K, V> extends b<K, V, o<K, V>> implements h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile V f55075c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, o<K, V>, p<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f55076a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f55076a;
            }

            @Override // u5.B.i
            public n c() {
                return n.f55072a;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public o<K, V> a(p<K, V> pVar, o<K, V> oVar, o<K, V> oVar2) {
                o<K, V> oVarE = e(pVar, oVar.f55053a, oVar.f55054b, oVar2);
                ((o) oVarE).f55075c = ((o) oVar).f55075c;
                return oVarE;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public o<K, V> e(p<K, V> pVar, K k10, int i10, o<K, V> oVar) {
                return oVar == null ? new o<>(k10, i10, null) : new b(k10, i10, oVar);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public p<K, V> b(B<K, V, o<K, V>, p<K, V>> b10, int i10) {
                return new p<>(b10, i10);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(p<K, V> pVar, o<K, V> oVar, V v10) {
                ((o) oVar).f55075c = v10;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends o<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final o<K, V> f55077d;

            b(K k10, int i10, o<K, V> oVar) {
                super(k10, i10, null);
                this.f55077d = oVar;
            }

            @Override // u5.B.b, u5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public o<K, V> c() {
                return this.f55077d;
            }
        }

        /* synthetic */ o(Object obj, int i10, C5154a c5154a) {
            this(obj, i10);
        }

        @Override // u5.B.h
        public final V getValue() {
            return this.f55075c;
        }

        private o(K k10, int i10) {
            super(k10, i10);
            this.f55075c = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class q<K, V> extends b<K, V, q<K, V>> implements y<K, V, q<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile z<K, V, q<K, V>> f55078c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, q<K, V>, r<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f55079a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f55079a;
            }

            @Override // u5.B.i
            public n c() {
                return n.f55073b;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public q<K, V> a(r<K, V> rVar, q<K, V> qVar, q<K, V> qVar2) {
                if (m.n(qVar)) {
                    return null;
                }
                q<K, V> qVarE = e(rVar, qVar.f55053a, qVar.f55054b, qVar2);
                ((q) qVarE).f55078c = ((q) qVar).f55078c.b(((r) rVar).f55081g, qVarE);
                return qVarE;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public q<K, V> e(r<K, V> rVar, K k10, int i10, q<K, V> qVar) {
                return qVar == null ? new q<>(k10, i10, null) : new b(k10, i10, qVar);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public r<K, V> b(B<K, V, q<K, V>, r<K, V>> b10, int i10) {
                return new r<>(b10, i10);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(r<K, V> rVar, q<K, V> qVar, V v10) {
                z zVar = ((q) qVar).f55078c;
                ((q) qVar).f55078c = new A(((r) rVar).f55081g, v10, qVar);
                zVar.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends q<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final q<K, V> f55080d;

            b(K k10, int i10, q<K, V> qVar) {
                super(k10, i10, null);
                this.f55080d = qVar;
            }

            @Override // u5.B.b, u5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public q<K, V> c() {
                return this.f55080d;
            }
        }

        /* synthetic */ q(Object obj, int i10, C5154a c5154a) {
            this(obj, i10);
        }

        @Override // u5.B.y
        public final z<K, V, q<K, V>> a() {
            return this.f55078c;
        }

        @Override // u5.B.h
        public final V getValue() {
            return this.f55078c.get();
        }

        private q(K k10, int i10) {
            super(k10, i10);
            this.f55078c = B.l();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class s extends B<K, V, E, S>.g<V> {
        s(B b10) {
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
            return B.k(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) B.k(this).toArray(tArr);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class u<K, V> extends c<K, V, u<K, V>> implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile V f55083b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, u<K, V>, v<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f55084a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f55084a;
            }

            @Override // u5.B.i
            public n c() {
                return n.f55072a;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public u<K, V> a(v<K, V> vVar, u<K, V> uVar, u<K, V> uVar2) {
                K key = uVar.getKey();
                if (key == null) {
                    return null;
                }
                u<K, V> uVarE = e(vVar, key, uVar.f55055a, uVar2);
                ((u) uVarE).f55083b = ((u) uVar).f55083b;
                return uVarE;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public u<K, V> e(v<K, V> vVar, K k10, int i10, u<K, V> uVar) {
                return uVar == null ? new u<>(((v) vVar).f55086g, k10, i10, null) : new b(((v) vVar).f55086g, k10, i10, uVar, null);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public v<K, V> b(B<K, V, u<K, V>, v<K, V>> b10, int i10) {
                return new v<>(b10, i10);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(v<K, V> vVar, u<K, V> uVar, V v10) {
                ((u) uVar).f55083b = v10;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends u<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final u<K, V> f55085c;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i10, u uVar, C5154a c5154a) {
                this(referenceQueue, obj, i10, uVar);
            }

            @Override // u5.B.c, u5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public u<K, V> c() {
                return this.f55085c;
            }

            private b(ReferenceQueue<K> referenceQueue, K k10, int i10, u<K, V> uVar) {
                super(referenceQueue, k10, i10, null);
                this.f55085c = uVar;
            }
        }

        /* synthetic */ u(ReferenceQueue referenceQueue, Object obj, int i10, C5154a c5154a) {
            this(referenceQueue, obj, i10);
        }

        @Override // u5.B.h
        public final V getValue() {
            return this.f55083b;
        }

        private u(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(referenceQueue, k10, i10);
            this.f55083b = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class w<K, V> extends c<K, V, w<K, V>> implements y<K, V, w<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile z<K, V, w<K, V>> f55087b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, w<K, V>, x<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f55088a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f55088a;
            }

            @Override // u5.B.i
            public n c() {
                return n.f55073b;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public w<K, V> a(x<K, V> xVar, w<K, V> wVar, w<K, V> wVar2) {
                K key = wVar.getKey();
                if (key == null || m.n(wVar)) {
                    return null;
                }
                w<K, V> wVarE = e(xVar, key, wVar.f55055a, wVar2);
                ((w) wVarE).f55087b = ((w) wVar).f55087b.b(((x) xVar).f55091h, wVarE);
                return wVarE;
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public w<K, V> e(x<K, V> xVar, K k10, int i10, w<K, V> wVar) {
                return wVar == null ? new w<>(((x) xVar).f55090g, k10, i10) : new b(((x) xVar).f55090g, k10, i10, wVar);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public x<K, V> b(B<K, V, w<K, V>, x<K, V>> b10, int i10) {
                return new x<>(b10, i10);
            }

            @Override // u5.B.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void d(x<K, V> xVar, w<K, V> wVar, V v10) {
                z zVar = ((w) wVar).f55087b;
                ((w) wVar).f55087b = new A(((x) xVar).f55091h, v10, wVar);
                zVar.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends w<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final w<K, V> f55089c;

            b(ReferenceQueue<K> referenceQueue, K k10, int i10, w<K, V> wVar) {
                super(referenceQueue, k10, i10);
                this.f55089c = wVar;
            }

            @Override // u5.B.c, u5.B.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public w<K, V> c() {
                return this.f55089c;
            }
        }

        w(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(referenceQueue, k10, i10);
            this.f55087b = B.l();
        }

        @Override // u5.B.y
        public final z<K, V, w<K, V>> a() {
            return this.f55087b;
        }

        @Override // u5.B.h
        public final V getValue() {
            return this.f55087b.get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface y<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        z<K, V, E> a();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface z<K, V, E extends h<K, V, E>> {
        E a();

        z<K, V, E> b(ReferenceQueue<V> referenceQueue, E e10);

        void clear();

        V get();
    }

    private B(p267u5.A a10, i<K, V, E, S> iVar) {
        this.f55043d = Math.min(a10.a(), 65536);
        this.f55044e = a10.c();
        this.f55045f = iVar;
        int iMin = Math.min(a10.b(), 1073741824);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.f55043d) {
            i12++;
            i13 <<= 1;
        }
        this.f55041b = 32 - i12;
        this.f55040a = i13 - 1;
        this.f55042c = f(i13);
        int i14 = iMin / i13;
        while (i11 < (i13 * i14 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        while (true) {
            m<K, V, E, S>[] mVarArr = this.f55042c;
            if (i10 >= mVarArr.length) {
                return;
            }
            mVarArr[i10] = c(i11);
            i10++;
        }
    }

    static <K, V> B<K, V, ? extends h<K, V, ?>, ?> b(p267u5.A a10) {
        n nVarD = a10.d();
        n nVar = n.f55072a;
        if (nVarD == nVar && a10.e() == nVar) {
            return new B<>(a10, o.a.g());
        }
        if (a10.d() == nVar && a10.e() == n.f55073b) {
            return new B<>(a10, q.a.g());
        }
        n nVarD2 = a10.d();
        n nVar2 = n.f55073b;
        if (nVarD2 == nVar2 && a10.e() == nVar) {
            return new B<>(a10, u.a.g());
        }
        if (a10.d() == nVar2 && a10.e() == nVar2) {
            return new B<>(a10, w.a.g());
        }
        throw new AssertionError();
    }

    static int i(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> k(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        C5177x.a(arrayList, collection.iterator());
        return arrayList;
    }

    static <K, V, E extends h<K, V, E>> z<K, V, E> l() {
        return (z<K, V, E>) f55039j;
    }

    m<K, V, E, S> c(int i10) {
        return this.f55045f.b(this, i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (m<K, V, E, S> mVar : this.f55042c) {
            mVar.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iE = e(obj);
        return j(iE).c(obj, iE);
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
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        m<K, V, E, S>[] mVarArr = this.f55042c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = mVarArr.length;
            long j11 = 0;
            for (?? r10 = z10; r10 < length; r10++) {
                m<K, V, E, S> mVar = mVarArr[r10];
                int i11 = mVar.f55067b;
                AtomicReferenceArray<E> atomicReferenceArray = mVar.f55070e;
                for (?? r13 = z10; r13 < atomicReferenceArray.length(); r13++) {
                    E eC = atomicReferenceArray.get(r13);
                    while (eC != null) {
                        V vL = mVar.l(eC);
                        boolean z11 = z10;
                        if (vL != null && m().d(obj, vL)) {
                            return true;
                        }
                        eC = eC.c();
                        z10 = z11;
                    }
                }
                j11 += (long) mVar.f55068c;
                z10 = z10;
            }
            boolean z12 = z10;
            if (j11 == j10) {
                return z12;
            }
            i10++;
            j10 = j11;
            z10 = z12;
        }
        return z10;
    }

    V d(E e10) {
        if (e10.getKey() == null) {
            return null;
        }
        return (V) e10.getValue();
    }

    int e(Object obj) {
        return i(this.f55044e.e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f55048i;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.f55048i = fVar;
        return fVar;
    }

    final m<K, V, E, S>[] f(int i10) {
        return new m[i10];
    }

    void g(E e10) {
        int iB = e10.b();
        j(iB).u(e10, iB);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return j(iE).h(obj, iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void h(z<K, V, E> zVar) {
        h hVarA = zVar.a();
        int iB = hVarA.b();
        j(iB).v(hVarA.getKey(), iB, zVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        m<K, V, E, S>[] mVarArr = this.f55042c;
        long j10 = 0;
        for (int i10 = 0; i10 < mVarArr.length; i10++) {
            if (mVarArr[i10].f55067b != 0) {
                return false;
            }
            j10 += (long) mVarArr[i10].f55068c;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < mVarArr.length; i11++) {
            if (mVarArr[i11].f55067b != 0) {
                return false;
            }
            j10 -= (long) mVarArr[i11].f55068c;
        }
        return j10 == 0;
    }

    m<K, V, E, S> j(int i10) {
        return this.f55042c[this.f55040a & (i10 >>> this.f55041b)];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f55046g;
        if (set != null) {
            return set;
        }
        k kVar = new k();
        this.f55046g = kVar;
        return kVar;
    }

    p254t5.e<Object> m() {
        return this.f55045f.c().b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        p254t5.m.j(k10);
        p254t5.m.j(v10);
        int iE = e(k10);
        return j(iE).t(k10, iE, v10, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k10, V v10) {
        p254t5.m.j(k10);
        p254t5.m.j(v10);
        int iE = e(k10);
        return j(iE).t(k10, iE, v10, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return j(iE).w(obj, iE);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k10, V v10, V v11) {
        p254t5.m.j(k10);
        p254t5.m.j(v11);
        if (v10 == null) {
            return false;
        }
        int iE = e(k10);
        return j(iE).A(k10, iE, v10, v11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j10 = 0;
        for (m<K, V, E, S> mVar : this.f55042c) {
            j10 += (long) mVar.f55067b;
        }
        return p306x5.f.l(j10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f55047h;
        if (collection != null) {
            return collection;
        }
        t tVar = new t();
        this.f55047h = tVar;
        return tVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iE = e(obj);
        return j(iE).x(obj, iE, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k10, V v10) {
        p254t5.m.j(k10);
        p254t5.m.j(v10);
        int iE = e(k10);
        return j(iE).z(k10, iE, v10);
    }

    /* JADX INFO: renamed from: u5.B$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    class C5154a implements z<Object, Object, d> {
        C5154a() {
        }

        @Override // u5.B.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d a() {
            return null;
        }

        @Override // u5.B.z
        public Object get() {
            return null;
        }

        @Override // u5.B.z
        public void clear() {
        }

        @Override // u5.B.z
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public z<Object, Object, d> b(ReferenceQueue<Object> referenceQueue, d dVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class m<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Weak
        final B<K, V, E, S> f55066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile int f55067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f55068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f55069d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile AtomicReferenceArray<E> f55070e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicInteger f55071f = new AtomicInteger();

        m(B<K, V, E, S> b10, int i10) {
            this.f55066a = b10;
            m(q(i10));
        }

        static <K, V, E extends h<K, V, E>> boolean n(E e10) {
            return e10.getValue() == null;
        }

        boolean A(K k10, int i10, V v10, V v11) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVarC = e10; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i10 && key != null && this.f55066a.f55044e.d(k10, key)) {
                        Object value = hVarC.getValue();
                        if (value != null) {
                            if (!this.f55066a.m().d(v10, value)) {
                                return false;
                            }
                            this.f55068c++;
                            E(hVarC, v11);
                            return true;
                        }
                        if (n(hVarC)) {
                            this.f55068c++;
                            h hVarY = y(e10, hVarC);
                            int i11 = this.f55067b - 1;
                            atomicReferenceArray.set(length, (E) hVarY);
                            this.f55067b = i11;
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
                    this.f55071f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        abstract S D();

        void E(E e10, V v10) {
            this.f55066a.f55045f.d(D(), e10, v10);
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
            if (this.f55067b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    o();
                    this.f55071f.set(0);
                    this.f55068c++;
                    this.f55067b = 0;
                } finally {
                    unlock();
                }
            }
        }

        <T> void b(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        boolean c(Object obj, int i10) {
            try {
                boolean z10 = false;
                if (this.f55067b == 0) {
                    return false;
                }
                h hVarK = k(obj, i10);
                if (hVarK != null && hVarK.getValue() != null) {
                    z10 = true;
                }
                return z10;
            } finally {
                r();
            }
        }

        E d(E e10, E e11) {
            return (E) this.f55066a.f55045f.a(D(), e10, e11);
        }

        void e(ReferenceQueue<K> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f55066a.g((h) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        void f(ReferenceQueue<V> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f55066a.h((z) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void g() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f55067b;
            AtomicReferenceArray<E> atomicReferenceArrayQ = q(length << 1);
            this.f55069d = (atomicReferenceArrayQ.length() * 3) / 4;
            int length2 = atomicReferenceArrayQ.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E eC = atomicReferenceArray.get(i11);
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
                                i10--;
                            }
                            eC = eC.c();
                        }
                    }
                }
            }
            this.f55070e = atomicReferenceArrayQ;
            this.f55067b = i10;
        }

        V h(Object obj, int i10) {
            try {
                h hVarK = k(obj, i10);
                if (hVarK == null) {
                    return null;
                }
                V v10 = (V) hVarK.getValue();
                if (v10 == null) {
                    F();
                }
                return v10;
            } finally {
                r();
            }
        }

        E i(Object obj, int i10) {
            if (this.f55067b == 0) {
                return null;
            }
            for (E e10 = (E) j(i10); e10 != null; e10 = (E) e10.c()) {
                if (e10.b() == i10) {
                    Object key = e10.getKey();
                    if (key == null) {
                        F();
                    } else if (this.f55066a.f55044e.d(obj, key)) {
                        return e10;
                    }
                }
            }
            return null;
        }

        E j(int i10) {
            AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
            return atomicReferenceArray.get(i10 & (atomicReferenceArray.length() - 1));
        }

        E k(Object obj, int i10) {
            return (E) i(obj, i10);
        }

        V l(E e10) {
            if (e10.getKey() == null) {
                F();
                return null;
            }
            V v10 = (V) e10.getValue();
            if (v10 != null) {
                return v10;
            }
            F();
            return null;
        }

        void m(AtomicReferenceArray<E> atomicReferenceArray) {
            this.f55069d = (atomicReferenceArray.length() * 3) / 4;
            this.f55070e = atomicReferenceArray;
        }

        AtomicReferenceArray<E> q(int i10) {
            return new AtomicReferenceArray<>(i10);
        }

        void r() {
            if ((this.f55071f.incrementAndGet() & 63) == 0) {
                B();
            }
        }

        void s() {
            C();
        }

        V t(K k10, int i10, V v10, boolean z10) {
            lock();
            try {
                s();
                int i11 = this.f55067b + 1;
                if (i11 > this.f55069d) {
                    g();
                    i11 = this.f55067b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVarC = e10; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i10 && key != null && this.f55066a.f55044e.d(k10, key)) {
                        V v11 = (V) hVarC.getValue();
                        if (v11 == null) {
                            this.f55068c++;
                            E(hVarC, v10);
                            this.f55067b = this.f55067b;
                            return null;
                        }
                        if (z10) {
                            return v11;
                        }
                        this.f55068c++;
                        E(hVarC, v10);
                        return v11;
                    }
                }
                this.f55068c++;
                h hVarE = this.f55066a.f55045f.e(D(), k10, i10, e10);
                E(hVarE, v10);
                atomicReferenceArray.set(length, (E) hVarE);
                this.f55067b = i11;
                return null;
            } finally {
                unlock();
            }
        }

        boolean u(E e10, int i10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                int length = i10 & (atomicReferenceArray.length() - 1);
                E e11 = atomicReferenceArray.get(length);
                for (h hVarC = e11; hVarC != null; hVarC = hVarC.c()) {
                    if (hVarC == e10) {
                        this.f55068c++;
                        h hVarY = y(e11, hVarC);
                        int i11 = this.f55067b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.f55067b = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        boolean v(K k10, int i10, z<K, V, E> zVar) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVarC = e10; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i10 && key != null && this.f55066a.f55044e.d(k10, key)) {
                        if (((y) hVarC).a() != zVar) {
                            return false;
                        }
                        this.f55068c++;
                        h hVarY = y(e10, hVarC);
                        int i11 = this.f55067b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.f55067b = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        V w(Object obj, int i10) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVarC = e10; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i10 && key != null && this.f55066a.f55044e.d(obj, key)) {
                        V v10 = (V) hVarC.getValue();
                        if (v10 == null && !n(hVarC)) {
                            return null;
                        }
                        this.f55068c++;
                        h hVarY = y(e10, hVarC);
                        int i11 = this.f55067b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.f55067b = i11;
                        return v10;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        boolean x(Object obj, int i10, Object obj2) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                h hVarC = e10;
                while (true) {
                    boolean z10 = false;
                    if (hVarC == null) {
                        return false;
                    }
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i10 && key != null && this.f55066a.f55044e.d(obj, key)) {
                        if (this.f55066a.m().d(obj2, hVarC.getValue())) {
                            z10 = true;
                        } else if (!n(hVarC)) {
                            return false;
                        }
                        this.f55068c++;
                        h hVarY = y(e10, hVarC);
                        int i11 = this.f55067b - 1;
                        atomicReferenceArray.set(length, (E) hVarY);
                        this.f55067b = i11;
                        return z10;
                    }
                    hVarC = hVarC.c();
                }
            } finally {
                unlock();
            }
        }

        E y(E e10, E e11) {
            int i10 = this.f55067b;
            E e12 = (E) e11.c();
            while (e10 != e11) {
                h hVarD = d(e10, e12);
                if (hVarD != null) {
                    e12 = (E) hVarD;
                } else {
                    i10--;
                }
                e10 = (E) e10.c();
            }
            this.f55067b = i10;
            return e12;
        }

        V z(K k10, int i10, V v10) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f55070e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h hVarC = e10; hVarC != null; hVarC = hVarC.c()) {
                    Object key = hVarC.getKey();
                    if (hVarC.b() == i10 && key != null && this.f55066a.f55044e.d(k10, key)) {
                        V v11 = (V) hVarC.getValue();
                        if (v11 != null) {
                            this.f55068c++;
                            E(hVarC, v10);
                            return v11;
                        }
                        if (n(hVarC)) {
                            this.f55068c++;
                            h hVarY = y(e10, hVarC);
                            int i11 = this.f55067b - 1;
                            atomicReferenceArray.set(length, (E) hVarY);
                            this.f55067b = i11;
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
        p(B<K, V, o<K, V>, p<K, V>> b10, int i10) {
            super(b10, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // u5.B.m
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public p<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class r<K, V> extends m<K, V, q<K, V>, r<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<V> f55081g;

        r(B<K, V, q<K, V>, r<K, V>> b10, int i10) {
            super(b10, i10);
            this.f55081g = new ReferenceQueue<>();
        }

        @Override // u5.B.m
        void o() {
            b(this.f55081g);
        }

        @Override // u5.B.m
        void p() {
            f(this.f55081g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // u5.B.m
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public r<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class v<K, V> extends m<K, V, u<K, V>, v<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<K> f55086g;

        v(B<K, V, u<K, V>, v<K, V>> b10, int i10) {
            super(b10, i10);
            this.f55086g = new ReferenceQueue<>();
        }

        @Override // u5.B.m
        void o() {
            b(this.f55086g);
        }

        @Override // u5.B.m
        void p() {
            e(this.f55086g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // u5.B.m
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public v<K, V> D() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class x<K, V> extends m<K, V, w<K, V>, x<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<K> f55090g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ReferenceQueue<V> f55091h;

        x(B<K, V, w<K, V>, x<K, V>> b10, int i10) {
            super(b10, i10);
            this.f55090g = new ReferenceQueue<>();
            this.f55091h = new ReferenceQueue<>();
        }

        @Override // u5.B.m
        void o() {
            b(this.f55090g);
        }

        @Override // u5.B.m
        void p() {
            e(this.f55090g);
            f(this.f55091h);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // u5.B.m
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public x<K, V> D() {
            return this;
        }
    }
}
