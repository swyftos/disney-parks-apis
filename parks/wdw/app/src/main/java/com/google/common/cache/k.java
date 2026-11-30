package com.google.common.cache;

import com.google.ar.core.ImageMetadata;
import com.google.common.collect.h1;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes34.dex */
class k<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    static final Logger w = Logger.getLogger(k.class.getName());
    static final a0<Object, Object> x = new a();
    static final Queue<?> y = new b();
    final int a;
    final int b;
    final r<K, V>[] c;
    final int d;
    final com.google.common.base.i<Object> e;
    final com.google.common.base.i<Object> f;
    final t g;
    final t h;
    final long i;
    final com.google.common.cache.u<K, V> j;
    final long k;
    final long l;
    final long m;
    final Queue<com.google.common.cache.t<K, V>> n;
    final com.google.common.cache.s<K, V> o;
    final com.google.common.base.d0 p;
    final f q;
    final com.google.common.cache.b r;
    final com.google.common.cache.g<? super K, V> s;
    Set<K> t;
    Collection<V> u;
    Set<Map.Entry<K, V>> v;

    class a implements a0<Object, Object> {
        a() {
        }

        @Override // com.google.common.cache.k.a0
        public int a() {
            return 0;
        }

        @Override // com.google.common.cache.k.a0
        public com.google.common.cache.q<Object, Object> b() {
            return null;
        }

        @Override // com.google.common.cache.k.a0
        public void c(Object obj) {
        }

        @Override // com.google.common.cache.k.a0
        public Object d() {
            return null;
        }

        @Override // com.google.common.cache.k.a0
        public a0<Object, Object> e(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.q<Object, Object> qVar) {
            return this;
        }

        @Override // com.google.common.cache.k.a0
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.k.a0
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.k.a0
        public boolean isLoading() {
            return false;
        }
    }

    interface a0<K, V> {
        int a();

        com.google.common.cache.q<K, V> b();

        void c(V v);

        V d() throws ExecutionException;

        a0<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar);

        V get();

        boolean isActive();

        boolean isLoading();
    }

    class b extends AbstractQueue<Object> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return h1.y().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    final class b0 extends AbstractCollection<V> {
        b0() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() throws Throwable {
            k.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return k.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return k.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return k.this.size();
        }
    }

    abstract class c<T> extends AbstractSet<T> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() throws Throwable {
            k.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return k.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return k.this.size();
        }
    }

    static final class c0<K, V> extends e0<K, V> {
        volatile long d;
        com.google.common.cache.q<K, V> e;
        com.google.common.cache.q<K, V> f;

        c0(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.q<K, V> qVar) {
            super(referenceQueue, k, i, qVar);
            this.d = Long.MAX_VALUE;
            this.e = k.t();
            this.f = k.t();
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public long getAccessTime() {
            return this.d;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInAccessQueue() {
            return this.e;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setAccessTime(long j) {
            this.d = j;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setNextInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.e = qVar;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setPreviousInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.f = qVar;
        }
    }

    static abstract class d<K, V> implements com.google.common.cache.q<K, V> {
        d() {
        }

        @Override // com.google.common.cache.q
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public a0<K, V> getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setNextInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setNextInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setPreviousInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setPreviousInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setValueReference(a0<K, V> a0Var) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    static final class d0<K, V> extends e0<K, V> {
        volatile long d;
        com.google.common.cache.q<K, V> e;
        com.google.common.cache.q<K, V> f;
        volatile long g;
        com.google.common.cache.q<K, V> h;
        com.google.common.cache.q<K, V> i;

        d0(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.q<K, V> qVar) {
            super(referenceQueue, k, i, qVar);
            this.d = Long.MAX_VALUE;
            this.e = k.t();
            this.f = k.t();
            this.g = Long.MAX_VALUE;
            this.h = k.t();
            this.i = k.t();
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public long getAccessTime() {
            return this.d;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInAccessQueue() {
            return this.e;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInWriteQueue() {
            return this.h;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInWriteQueue() {
            return this.i;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public long getWriteTime() {
            return this.g;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setAccessTime(long j) {
            this.d = j;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setNextInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.e = qVar;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setNextInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.h = qVar;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setPreviousInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.f = qVar;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setPreviousInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.i = qVar;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setWriteTime(long j) {
            this.g = j;
        }
    }

    static final class e<K, V> extends AbstractQueue<com.google.common.cache.q<K, V>> {
        final com.google.common.cache.q<K, V> a = new a();

        class a extends d<K, V> {
            com.google.common.cache.q<K, V> a = this;
            com.google.common.cache.q<K, V> b = this;

            a() {
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public long getAccessTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public com.google.common.cache.q<K, V> getNextInAccessQueue() {
                return this.a;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public com.google.common.cache.q<K, V> getPreviousInAccessQueue() {
                return this.b;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public void setAccessTime(long j) {
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public void setNextInAccessQueue(com.google.common.cache.q<K, V> qVar) {
                this.a = qVar;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public void setPreviousInAccessQueue(com.google.common.cache.q<K, V> qVar) {
                this.b = qVar;
            }
        }

        class b extends com.google.common.collect.i<com.google.common.cache.q<K, V>> {
            b(com.google.common.cache.q qVar) {
                super(qVar);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.q<K, V> a(com.google.common.cache.q<K, V> qVar) {
                com.google.common.cache.q<K, V> nextInAccessQueue = qVar.getNextInAccessQueue();
                if (nextInAccessQueue == e.this.a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        e() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.q<K, V> qVar) {
            k.b(qVar.getPreviousInAccessQueue(), qVar.getNextInAccessQueue());
            k.b(this.a.getPreviousInAccessQueue(), qVar);
            k.b(qVar, this.a);
            return true;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.q<K, V> nextInAccessQueue = this.a.getNextInAccessQueue();
            while (true) {
                com.google.common.cache.q<K, V> qVar = this.a;
                if (nextInAccessQueue == qVar) {
                    qVar.setNextInAccessQueue(qVar);
                    com.google.common.cache.q<K, V> qVar2 = this.a;
                    qVar2.setPreviousInAccessQueue(qVar2);
                    return;
                } else {
                    com.google.common.cache.q<K, V> nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                    k.u(nextInAccessQueue);
                    nextInAccessQueue = nextInAccessQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.q) obj).getNextInAccessQueue() != q.INSTANCE;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.q<K, V> peek() {
            com.google.common.cache.q<K, V> nextInAccessQueue = this.a.getNextInAccessQueue();
            if (nextInAccessQueue == this.a) {
                return null;
            }
            return nextInAccessQueue;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.q<K, V> poll() {
            com.google.common.cache.q<K, V> nextInAccessQueue = this.a.getNextInAccessQueue();
            if (nextInAccessQueue == this.a) {
                return null;
            }
            remove(nextInAccessQueue);
            return nextInAccessQueue;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.getNextInAccessQueue() == this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.q<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.q qVar = (com.google.common.cache.q) obj;
            com.google.common.cache.q<K, V> previousInAccessQueue = qVar.getPreviousInAccessQueue();
            com.google.common.cache.q<K, V> nextInAccessQueue = qVar.getNextInAccessQueue();
            k.b(previousInAccessQueue, nextInAccessQueue);
            k.u(qVar);
            return nextInAccessQueue != q.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (com.google.common.cache.q<K, V> nextInAccessQueue = this.a.getNextInAccessQueue(); nextInAccessQueue != this.a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i++;
            }
            return i;
        }
    }

    static class e0<K, V> extends WeakReference<K> implements com.google.common.cache.q<K, V> {
        final int a;
        final com.google.common.cache.q<K, V> b;
        volatile a0<K, V> c;

        e0(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.q<K, V> qVar) {
            super(k, referenceQueue);
            this.c = k.F();
            this.a = i;
            this.b = qVar;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public int getHash() {
            return this.a;
        }

        @Override // com.google.common.cache.q
        public K getKey() {
            return get();
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNext() {
            return this.b;
        }

        public com.google.common.cache.q<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.q<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.q<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.q<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public a0<K, V> getValueReference() {
            return this.c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.q
        public void setValueReference(a0<K, V> a0Var) {
            this.c = a0Var;
        }

        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static abstract class f {
        private static final /* synthetic */ f[] $VALUES;
        static final int ACCESS_MASK = 1;
        public static final f STRONG;
        public static final f STRONG_ACCESS;
        public static final f STRONG_ACCESS_WRITE;
        public static final f STRONG_WRITE;
        public static final f WEAK;
        public static final f WEAK_ACCESS;
        public static final f WEAK_ACCESS_WRITE;
        static final int WEAK_MASK = 4;
        public static final f WEAK_WRITE;
        static final int WRITE_MASK = 2;
        static final f[] factories;

        final enum a extends f {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new w(k, i, qVar);
            }
        }

        final enum b extends f {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> copyEntry(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k) {
                com.google.common.cache.q<K, V> qVarCopyEntry = super.copyEntry(rVar, qVar, qVar2, k);
                copyAccessEntry(qVar, qVarCopyEntry);
                return qVarCopyEntry;
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new u(k, i, qVar);
            }
        }

        final enum c extends f {
            c(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> copyEntry(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k) {
                com.google.common.cache.q<K, V> qVarCopyEntry = super.copyEntry(rVar, qVar, qVar2, k);
                copyWriteEntry(qVar, qVarCopyEntry);
                return qVarCopyEntry;
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new y(k, i, qVar);
            }
        }

        final enum d extends f {
            d(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> copyEntry(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k) {
                com.google.common.cache.q<K, V> qVarCopyEntry = super.copyEntry(rVar, qVar, qVar2, k);
                copyAccessEntry(qVar, qVarCopyEntry);
                copyWriteEntry(qVar, qVarCopyEntry);
                return qVarCopyEntry;
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new v(k, i, qVar);
            }
        }

        final enum e extends f {
            e(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new e0(rVar.h, k, i, qVar);
            }
        }

        /* JADX INFO: renamed from: com.google.common.cache.k$f$f, reason: collision with other inner class name */
        final enum C0012f extends f {
            C0012f(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> copyEntry(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k) {
                com.google.common.cache.q<K, V> qVarCopyEntry = super.copyEntry(rVar, qVar, qVar2, k);
                copyAccessEntry(qVar, qVarCopyEntry);
                return qVarCopyEntry;
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new c0(rVar.h, k, i, qVar);
            }
        }

        final enum g extends f {
            g(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> copyEntry(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k) {
                com.google.common.cache.q<K, V> qVarCopyEntry = super.copyEntry(rVar, qVar, qVar2, k);
                copyWriteEntry(qVar, qVarCopyEntry);
                return qVarCopyEntry;
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new g0(rVar.h, k, i, qVar);
            }
        }

        final enum h extends f {
            h(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> copyEntry(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k) {
                com.google.common.cache.q<K, V> qVarCopyEntry = super.copyEntry(rVar, qVar, qVar2, k);
                copyAccessEntry(qVar, qVarCopyEntry);
                copyWriteEntry(qVar, qVarCopyEntry);
                return qVarCopyEntry;
            }

            @Override // com.google.common.cache.k.f
            <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar) {
                return new d0(rVar.h, k, i, qVar);
            }
        }

        private static /* synthetic */ f[] $values() {
            return new f[]{STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE};
        }

        static {
            a aVar = new a("STRONG", 0);
            STRONG = aVar;
            b bVar = new b("STRONG_ACCESS", 1);
            STRONG_ACCESS = bVar;
            c cVar = new c("STRONG_WRITE", 2);
            STRONG_WRITE = cVar;
            d dVar = new d("STRONG_ACCESS_WRITE", 3);
            STRONG_ACCESS_WRITE = dVar;
            e eVar = new e("WEAK", 4);
            WEAK = eVar;
            C0012f c0012f = new C0012f("WEAK_ACCESS", 5);
            WEAK_ACCESS = c0012f;
            g gVar = new g("WEAK_WRITE", 6);
            WEAK_WRITE = gVar;
            h hVar = new h("WEAK_ACCESS_WRITE", 7);
            WEAK_ACCESS_WRITE = hVar;
            $VALUES = $values();
            factories = new f[]{aVar, bVar, cVar, dVar, eVar, c0012f, gVar, hVar};
        }

        private f(String str, int i) {
            super(str, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        static f getFactory(t tVar, boolean z, boolean z2) {
            return factories[((tVar == t.WEAK ? (char) 4 : (char) 0) | (z ? 1 : 0) ? 1 : 0) | (z2 ? 2 : 0)];
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }

        <K, V> void copyAccessEntry(com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2) {
            qVar2.setAccessTime(qVar.getAccessTime());
            k.b(qVar.getPreviousInAccessQueue(), qVar2);
            k.b(qVar2, qVar.getNextInAccessQueue());
            k.u(qVar);
        }

        <K, V> com.google.common.cache.q<K, V> copyEntry(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k) {
            return newEntry(rVar, k, qVar.getHash(), qVar2);
        }

        <K, V> void copyWriteEntry(com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2) {
            qVar2.setWriteTime(qVar.getWriteTime());
            k.c(qVar.getPreviousInWriteQueue(), qVar2);
            k.c(qVar2, qVar.getNextInWriteQueue());
            k.v(qVar);
        }

        abstract <K, V> com.google.common.cache.q<K, V> newEntry(r<K, V> rVar, K k, int i, com.google.common.cache.q<K, V> qVar);

        /* synthetic */ f(String str, int i, a aVar) {
            this(str, i);
        }
    }

    static class f0<K, V> extends WeakReference<V> implements a0<K, V> {
        final com.google.common.cache.q<K, V> a;

        f0(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            super(v, referenceQueue);
            this.a = qVar;
        }

        @Override // com.google.common.cache.k.a0
        public int a() {
            return 1;
        }

        @Override // com.google.common.cache.k.a0
        public com.google.common.cache.q<K, V> b() {
            return this.a;
        }

        @Override // com.google.common.cache.k.a0
        public void c(V v) {
        }

        @Override // com.google.common.cache.k.a0
        public V d() {
            return get();
        }

        @Override // com.google.common.cache.k.a0
        public a0<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            return new f0(referenceQueue, v, qVar);
        }

        @Override // com.google.common.cache.k.a0
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.k.a0
        public boolean isLoading() {
            return false;
        }
    }

    final class g extends k<K, V>.i<Map.Entry<K, V>> {
        g() {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    static final class g0<K, V> extends e0<K, V> {
        volatile long d;
        com.google.common.cache.q<K, V> e;
        com.google.common.cache.q<K, V> f;

        g0(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.q<K, V> qVar) {
            super(referenceQueue, k, i, qVar);
            this.d = Long.MAX_VALUE;
            this.e = k.t();
            this.f = k.t();
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInWriteQueue() {
            return this.e;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInWriteQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public long getWriteTime() {
            return this.d;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setNextInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.e = qVar;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setPreviousInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.f = qVar;
        }

        @Override // com.google.common.cache.k.e0, com.google.common.cache.q
        public void setWriteTime(long j) {
            this.d = j;
        }
    }

    final class h extends k<K, V>.c<Map.Entry<K, V>> {
        h() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = k.this.get(key)) != null && k.this.f.d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && k.this.remove(key, entry.getValue());
        }
    }

    static final class h0<K, V> extends s<K, V> {
        final int b;

        h0(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar, int i) {
            super(referenceQueue, v, qVar);
            this.b = i;
        }

        @Override // com.google.common.cache.k.s, com.google.common.cache.k.a0
        public int a() {
            return this.b;
        }

        @Override // com.google.common.cache.k.s, com.google.common.cache.k.a0
        public a0<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            return new h0(referenceQueue, v, qVar, this.b);
        }
    }

    abstract class i<T> implements Iterator<T> {
        int a;
        int b = -1;
        r<K, V> c;
        AtomicReferenceArray<com.google.common.cache.q<K, V>> d;
        com.google.common.cache.q<K, V> e;
        k<K, V>.l0 f;
        k<K, V>.l0 g;

        i() {
            this.a = k.this.c.length - 1;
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
                r<K, V>[] rVarArr = k.this.c;
                this.a = i - 1;
                r<K, V> rVar = rVarArr[i];
                this.c = rVar;
                if (rVar.b != 0) {
                    AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.c.f;
                    this.d = atomicReferenceArray;
                    this.b = atomicReferenceArray.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(com.google.common.cache.q<K, V> qVar) {
            r<K, V> rVar;
            try {
                long jA = k.this.p.a();
                K key = qVar.getKey();
                Object objN = k.this.n(qVar, jA);
                if (objN == null) {
                    return false;
                }
                this.f = new l0(key, objN);
                return true;
            } finally {
                this.c.F();
            }
        }

        k<K, V>.l0 c() {
            k<K, V>.l0 l0Var = this.f;
            if (l0Var == null) {
                throw new NoSuchElementException();
            }
            this.g = l0Var;
            a();
            return this.g;
        }

        boolean d() {
            com.google.common.cache.q<K, V> qVar = this.e;
            if (qVar == null) {
                return false;
            }
            while (true) {
                this.e = qVar.getNext();
                com.google.common.cache.q<K, V> qVar2 = this.e;
                if (qVar2 == null) {
                    return false;
                }
                if (b(qVar2)) {
                    return true;
                }
                qVar = this.e;
            }
        }

        boolean e() {
            while (true) {
                int i = this.b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.d;
                this.b = i - 1;
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(i);
                this.e = qVar;
                if (qVar != null && (b(qVar) || d())) {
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
            com.google.common.base.s.y(this.g != null);
            k.this.remove(this.g.getKey());
            this.g = null;
        }
    }

    static final class i0<K, V> extends x<K, V> {
        final int b;

        i0(V v, int i) {
            super(v);
            this.b = i;
        }

        @Override // com.google.common.cache.k.x, com.google.common.cache.k.a0
        public int a() {
            return this.b;
        }
    }

    final class j extends k<K, V>.i<K> {
        j() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    static final class j0<K, V> extends f0<K, V> {
        final int b;

        j0(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar, int i) {
            super(referenceQueue, v, qVar);
            this.b = i;
        }

        @Override // com.google.common.cache.k.f0, com.google.common.cache.k.a0
        public int a() {
            return this.b;
        }

        @Override // com.google.common.cache.k.f0, com.google.common.cache.k.a0
        public a0<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            return new j0(referenceQueue, v, qVar, this.b);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.k$k, reason: collision with other inner class name */
    final class C0013k extends k<K, V>.c<K> {
        C0013k() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return k.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return k.this.remove(obj) != null;
        }
    }

    static final class k0<K, V> extends AbstractQueue<com.google.common.cache.q<K, V>> {
        final com.google.common.cache.q<K, V> a = new a();

        class a extends d<K, V> {
            com.google.common.cache.q<K, V> a = this;
            com.google.common.cache.q<K, V> b = this;

            a() {
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public com.google.common.cache.q<K, V> getNextInWriteQueue() {
                return this.a;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public com.google.common.cache.q<K, V> getPreviousInWriteQueue() {
                return this.b;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public void setNextInWriteQueue(com.google.common.cache.q<K, V> qVar) {
                this.a = qVar;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public void setPreviousInWriteQueue(com.google.common.cache.q<K, V> qVar) {
                this.b = qVar;
            }

            @Override // com.google.common.cache.k.d, com.google.common.cache.q
            public void setWriteTime(long j) {
            }
        }

        class b extends com.google.common.collect.i<com.google.common.cache.q<K, V>> {
            b(com.google.common.cache.q qVar) {
                super(qVar);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.q<K, V> a(com.google.common.cache.q<K, V> qVar) {
                com.google.common.cache.q<K, V> nextInWriteQueue = qVar.getNextInWriteQueue();
                if (nextInWriteQueue == k0.this.a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        k0() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.q<K, V> qVar) {
            k.c(qVar.getPreviousInWriteQueue(), qVar.getNextInWriteQueue());
            k.c(this.a.getPreviousInWriteQueue(), qVar);
            k.c(qVar, this.a);
            return true;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.q<K, V> nextInWriteQueue = this.a.getNextInWriteQueue();
            while (true) {
                com.google.common.cache.q<K, V> qVar = this.a;
                if (nextInWriteQueue == qVar) {
                    qVar.setNextInWriteQueue(qVar);
                    com.google.common.cache.q<K, V> qVar2 = this.a;
                    qVar2.setPreviousInWriteQueue(qVar2);
                    return;
                } else {
                    com.google.common.cache.q<K, V> nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                    k.v(nextInWriteQueue);
                    nextInWriteQueue = nextInWriteQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.q) obj).getNextInWriteQueue() != q.INSTANCE;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.q<K, V> peek() {
            com.google.common.cache.q<K, V> nextInWriteQueue = this.a.getNextInWriteQueue();
            if (nextInWriteQueue == this.a) {
                return null;
            }
            return nextInWriteQueue;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.q<K, V> poll() {
            com.google.common.cache.q<K, V> nextInWriteQueue = this.a.getNextInWriteQueue();
            if (nextInWriteQueue == this.a) {
                return null;
            }
            remove(nextInWriteQueue);
            return nextInWriteQueue;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.getNextInWriteQueue() == this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.q<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.q qVar = (com.google.common.cache.q) obj;
            com.google.common.cache.q<K, V> previousInWriteQueue = qVar.getPreviousInWriteQueue();
            com.google.common.cache.q<K, V> nextInWriteQueue = qVar.getNextInWriteQueue();
            k.c(previousInWriteQueue, nextInWriteQueue);
            k.v(qVar);
            return nextInWriteQueue != q.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (com.google.common.cache.q<K, V> nextInWriteQueue = this.a.getNextInWriteQueue(); nextInWriteQueue != this.a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i++;
            }
            return i;
        }
    }

    static final class l<K, V> extends p<K, V> implements com.google.common.cache.j<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        transient com.google.common.cache.j<K, V> n;

        l(k<K, V> kVar) {
            super(kVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.n = (com.google.common.cache.j<K, V>) k().b(this.l);
        }

        private Object readResolve() {
            return this.n;
        }

        @Override // com.google.common.cache.j, com.google.common.base.k
        public V apply(K k) {
            return this.n.apply(k);
        }

        @Override // com.google.common.cache.j
        public V get(K k) throws ExecutionException {
            return this.n.get(k);
        }
    }

    final class l0 implements Map.Entry<K, V> {
        final K a;
        V b;

        l0(K k, V v) {
            this.a = k;
            this.b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.a.equals(entry.getKey()) && this.b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) k.this.put(this.a, v);
            this.b = v;
            return v2;
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    static class m<K, V> implements a0<K, V> {
        volatile a0<K, V> a;
        final com.google.common.util.concurrent.v<V> b;
        final com.google.common.base.x c;

        public m() {
            this(k.F());
        }

        public static /* synthetic */ Object f(m mVar, Object obj) {
            mVar.k(obj);
            return obj;
        }

        private com.google.common.util.concurrent.p<V> h(Throwable th) {
            return com.google.common.util.concurrent.i.d(th);
        }

        @Override // com.google.common.cache.k.a0
        public int a() {
            return this.a.a();
        }

        @Override // com.google.common.cache.k.a0
        public com.google.common.cache.q<K, V> b() {
            return null;
        }

        @Override // com.google.common.cache.k.a0
        public void c(V v) {
            if (v != null) {
                k(v);
            } else {
                this.a = k.F();
            }
        }

        @Override // com.google.common.cache.k.a0
        public V d() throws ExecutionException {
            return (V) com.google.common.util.concurrent.y.a(this.b);
        }

        @Override // com.google.common.cache.k.a0
        public a0<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            return this;
        }

        public long g() {
            return this.c.d(TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.k.a0
        public V get() {
            return this.a.get();
        }

        public a0<K, V> i() {
            return this.a;
        }

        @Override // com.google.common.cache.k.a0
        public boolean isActive() {
            return this.a.isActive();
        }

        @Override // com.google.common.cache.k.a0
        public boolean isLoading() {
            return true;
        }

        public com.google.common.util.concurrent.p<V> j(K k, com.google.common.cache.g<? super K, V> gVar) {
            try {
                this.c.f();
                V v = this.a.get();
                if (v == null) {
                    V vLoad = gVar.load(k);
                    return k(vLoad) ? this.b : com.google.common.util.concurrent.i.e(vLoad);
                }
                com.google.common.util.concurrent.p<V> pVarReload = gVar.reload(k, v);
                return pVarReload == null ? com.google.common.util.concurrent.i.e(null) : com.google.common.util.concurrent.i.f(pVarReload, new com.google.common.base.k() { // from class: com.google.common.cache.l
                    @Override // com.google.common.base.k
                    public final Object apply(Object obj) {
                        return k.m.f(this.a, obj);
                    }
                }, com.google.common.util.concurrent.r.a());
            } catch (Throwable th) {
                com.google.common.util.concurrent.p<V> pVarH = l(th) ? this.b : h(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return pVarH;
            }
        }

        public boolean k(V v) {
            return this.b.B(v);
        }

        public boolean l(Throwable th) {
            return this.b.C(th);
        }

        public m(a0<K, V> a0Var) {
            this.b = com.google.common.util.concurrent.v.F();
            this.c = com.google.common.base.x.c();
            this.a = a0Var;
        }
    }

    static class n<K, V> extends o<K, V> implements com.google.common.cache.j<K, V> {
        private static final long serialVersionUID = 1;

        n(com.google.common.cache.d<? super K, ? super V> dVar, com.google.common.cache.g<? super K, V> gVar) {
            super(new k(dVar, (com.google.common.cache.g) com.google.common.base.s.s(gVar)), null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        public V a(K k) {
            try {
                return get(k);
            } catch (ExecutionException e) {
                throw new com.google.common.util.concurrent.x(e.getCause());
            }
        }

        @Override // com.google.common.cache.j, com.google.common.base.k
        public final V apply(K k) {
            return a(k);
        }

        @Override // com.google.common.cache.j
        public V get(K k) throws ExecutionException {
            return this.a.o(k);
        }

        @Override // com.google.common.cache.k.o
        Object writeReplace() {
            return new l(this.a);
        }
    }

    static class o<K, V> implements com.google.common.cache.c<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        final k<K, V> a;

        /* synthetic */ o(k kVar, a aVar) {
            this(kVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        @Override // com.google.common.cache.c
        public void d() throws Throwable {
            this.a.clear();
        }

        @Override // com.google.common.cache.c
        public V e(Object obj) {
            return this.a.m(obj);
        }

        @Override // com.google.common.cache.c
        public com.google.common.cache.h h() {
            com.google.common.cache.a aVar = new com.google.common.cache.a();
            aVar.g(this.a.r);
            for (r<K, V> rVar : this.a.c) {
                aVar.g(rVar.n);
            }
            return aVar.f();
        }

        @Override // com.google.common.cache.c
        public void i(Object obj) {
            com.google.common.base.s.s(obj);
            this.a.remove(obj);
        }

        @Override // com.google.common.cache.c
        public void put(K k, V v) {
            this.a.put(k, v);
        }

        Object writeReplace() {
            return new p(this.a);
        }

        o(com.google.common.cache.d<? super K, ? super V> dVar) {
            this(new k(dVar, null));
        }

        private o(k<K, V> kVar) {
            this.a = kVar;
        }
    }

    static class p<K, V> extends com.google.common.cache.i<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        final t a;
        final t b;
        final com.google.common.base.i<Object> c;
        final com.google.common.base.i<Object> d;
        final long e;
        final long f;
        final long g;
        final com.google.common.cache.u<K, V> h;
        final int i;
        final com.google.common.cache.s<? super K, ? super V> j;
        final com.google.common.base.d0 k;
        final com.google.common.cache.g<? super K, V> l;
        transient com.google.common.cache.c<K, V> m;

        p(k<K, V> kVar) {
            this(kVar.g, kVar.h, kVar.e, kVar.f, kVar.l, kVar.k, kVar.i, kVar.j, kVar.d, kVar.o, kVar.p, kVar.s);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.m = (com.google.common.cache.c<K, V>) k().a();
        }

        private Object readResolve() {
            return this.m;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.c<K, V> delegate() {
            return this.m;
        }

        com.google.common.cache.d<K, V> k() {
            com.google.common.cache.d<K, V> dVar = (com.google.common.cache.d<K, V>) com.google.common.cache.d.C().G(this.a).H(this.b).y(this.c).K(this.d).e(this.i).F(this.j);
            dVar.a = false;
            long j = this.e;
            if (j > 0) {
                dVar.g(j, TimeUnit.NANOSECONDS);
            }
            long j2 = this.f;
            if (j2 > 0) {
                dVar.f(j2, TimeUnit.NANOSECONDS);
            }
            com.google.common.cache.u uVar = this.h;
            if (uVar != com.google.common.cache.d.f.INSTANCE) {
                dVar.N(uVar);
                long j3 = this.g;
                if (j3 != -1) {
                    dVar.B(j3);
                }
            } else {
                long j4 = this.g;
                if (j4 != -1) {
                    dVar.A(j4);
                }
            }
            com.google.common.base.d0 d0Var = this.k;
            if (d0Var != null) {
                dVar.J(d0Var);
            }
            return dVar;
        }

        private p(t tVar, t tVar2, com.google.common.base.i<Object> iVar, com.google.common.base.i<Object> iVar2, long j, long j2, long j3, com.google.common.cache.u<K, V> uVar, int i, com.google.common.cache.s<? super K, ? super V> sVar, com.google.common.base.d0 d0Var, com.google.common.cache.g<? super K, V> gVar) {
            this.a = tVar;
            this.b = tVar2;
            this.c = iVar;
            this.d = iVar2;
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = uVar;
            this.i = i;
            this.j = sVar;
            this.k = (d0Var == com.google.common.base.d0.b() || d0Var == com.google.common.cache.d.t) ? null : d0Var;
            this.l = gVar;
        }
    }

    private enum q implements com.google.common.cache.q<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.q
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.q
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.q
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<Object, Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.q
        public com.google.common.cache.q<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.q
        public a0<Object, Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.q
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.q
        public void setAccessTime(long j) {
        }

        @Override // com.google.common.cache.q
        public void setNextInAccessQueue(com.google.common.cache.q<Object, Object> qVar) {
        }

        @Override // com.google.common.cache.q
        public void setNextInWriteQueue(com.google.common.cache.q<Object, Object> qVar) {
        }

        @Override // com.google.common.cache.q
        public void setPreviousInAccessQueue(com.google.common.cache.q<Object, Object> qVar) {
        }

        @Override // com.google.common.cache.q
        public void setPreviousInWriteQueue(com.google.common.cache.q<Object, Object> qVar) {
        }

        @Override // com.google.common.cache.q
        public void setValueReference(a0<Object, Object> a0Var) {
        }

        @Override // com.google.common.cache.q
        public void setWriteTime(long j) {
        }
    }

    static class r<K, V> extends ReentrantLock {
        final k<K, V> a;
        volatile int b;
        long c;
        int d;
        int e;
        volatile AtomicReferenceArray<com.google.common.cache.q<K, V>> f;
        final long g;
        final ReferenceQueue<K> h;
        final ReferenceQueue<V> i;
        final Queue<com.google.common.cache.q<K, V>> j;
        final AtomicInteger k = new AtomicInteger();
        final Queue<com.google.common.cache.q<K, V>> l;
        final Queue<com.google.common.cache.q<K, V>> m;
        final com.google.common.cache.b n;

        r(k<K, V> kVar, int i, long j, com.google.common.cache.b bVar) {
            this.a = kVar;
            this.g = j;
            this.n = (com.google.common.cache.b) com.google.common.base.s.s(bVar);
            y(E(i));
            this.h = kVar.I() ? new ReferenceQueue<>() : null;
            this.i = kVar.J() ? new ReferenceQueue<>() : null;
            this.j = kVar.H() ? new ConcurrentLinkedQueue<>() : k.h();
            this.l = kVar.L() ? new k0<>() : k.h();
            this.m = kVar.H() ? new e<>() : k.h();
        }

        public static /* synthetic */ void a(r rVar, Object obj, int i, m mVar, com.google.common.util.concurrent.p pVar) {
            rVar.getClass();
            try {
                rVar.s(obj, i, mVar, pVar);
            } catch (Throwable th) {
                k.w.log(Level.WARNING, "Exception thrown during refresh", th);
                mVar.l(th);
            }
        }

        com.google.common.util.concurrent.p<V> A(final K k, final int i, final m<K, V> mVar, com.google.common.cache.g<? super K, V> gVar) {
            final com.google.common.util.concurrent.p<V> pVarJ = mVar.j(k, gVar);
            pVarJ.addListener(new Runnable() { // from class: com.google.common.cache.m
                @Override // java.lang.Runnable
                public final void run() {
                    k.r.a(this.a, k, i, mVar, pVarJ);
                }
            }, com.google.common.util.concurrent.r.a());
            return pVarJ;
        }

        V B(K k, int i, m<K, V> mVar, com.google.common.cache.g<? super K, V> gVar) throws ExecutionException {
            return s(k, i, mVar, mVar.j(k, gVar));
        }

        V C(K k, int i, com.google.common.cache.g<? super K, V> gVar) throws ExecutionException {
            m<K, V> mVar;
            boolean z;
            a0<K, V> valueReference;
            V vB;
            int i2 = i;
            lock();
            try {
                long jA = this.a.p.a();
                H(jA);
                int i3 = this.b - 1;
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = i2 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> qVarD = qVar;
                while (true) {
                    mVar = null;
                    if (qVarD == null) {
                        z = true;
                        valueReference = null;
                        break;
                    }
                    long j = jA;
                    K key = qVarD.getKey();
                    if (qVarD.getHash() == i2 && key != null && this.a.e.d(k, key)) {
                        valueReference = qVarD.getValueReference();
                        if (!valueReference.isLoading()) {
                            V v = valueReference.get();
                            if (v == null) {
                                m(key, i2, v, valueReference.a(), com.google.common.cache.r.COLLECTED);
                                i2 = i;
                            } else {
                                if (!this.a.q(qVarD, j)) {
                                    L(qVarD, j);
                                    this.n.a(1);
                                    unlock();
                                    G();
                                    return v;
                                }
                                i2 = i;
                                m(key, i2, v, valueReference.a(), com.google.common.cache.r.EXPIRED);
                            }
                            this.l.remove(qVarD);
                            this.m.remove(qVarD);
                            this.b = i3;
                            z = true;
                            break;
                        }
                        z = false;
                        break;
                    }
                    qVarD = qVarD.getNext();
                    jA = j;
                }
                if (z) {
                    mVar = new m<>();
                    if (qVarD == null) {
                        qVarD = D(k, i2, qVar);
                        qVarD.setValueReference(mVar);
                        atomicReferenceArray.set(length, qVarD);
                    } else {
                        qVarD.setValueReference(mVar);
                    }
                }
                unlock();
                G();
                if (!z) {
                    return g0(qVarD, k, valueReference);
                }
                try {
                    synchronized (qVarD) {
                        vB = B(k, i2, mVar, gVar);
                    }
                    this.n.d(1);
                    return vB;
                } catch (Throwable th) {
                    this.n.d(1);
                    throw th;
                }
            } catch (Throwable th2) {
                unlock();
                G();
                throw th2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        com.google.common.cache.q<K, V> D(K k, int i, com.google.common.cache.q<K, V> qVar) {
            return this.a.q.newEntry(this, com.google.common.base.s.s(k), i, qVar);
        }

        AtomicReferenceArray<com.google.common.cache.q<K, V>> E(int i) {
            return new AtomicReferenceArray<>(i);
        }

        void F() {
            if ((this.k.incrementAndGet() & 63) == 0) {
                b();
            }
        }

        void G() {
            a0();
        }

        void H(long j) {
            Z(j);
        }

        V I(K k, int i, V v, boolean z) {
            com.google.common.cache.q<K, V> qVar;
            int i2;
            lock();
            try {
                long jA = this.a.p.a();
                H(jA);
                if (this.b + 1 > this.e) {
                    o();
                }
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.q<K, V> qVar2 = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> next = qVar2;
                while (next != null) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v2 = valueReference.get();
                        if (v2 != null) {
                            long j = jA;
                            com.google.common.cache.q<K, V> qVar3 = next;
                            if (z) {
                                L(qVar3, j);
                                return v2;
                            }
                            this.d++;
                            m(k, i, v2, valueReference.a(), com.google.common.cache.r.REPLACED);
                            c0(qVar3, k, v, j);
                            n(qVar3);
                            return v2;
                        }
                        this.d++;
                        if (valueReference.isActive()) {
                            m(k, i, v2, valueReference.a(), com.google.common.cache.r.COLLECTED);
                            com.google.common.cache.q<K, V> qVar4 = next;
                            c0(qVar4, k, v, jA);
                            i2 = this.b;
                            qVar = qVar4;
                        } else {
                            com.google.common.cache.q<K, V> qVar5 = next;
                            c0(qVar5, k, v, jA);
                            qVar = qVar5;
                            i2 = this.b + 1;
                        }
                        this.b = i2;
                        n(qVar);
                        return null;
                    }
                    long j2 = jA;
                    next = next.getNext();
                    jA = j2;
                }
                this.d++;
                com.google.common.cache.q<K, V> qVarD = D(k, i, qVar2);
                c0(qVarD, k, v, jA);
                atomicReferenceArray.set(length, qVarD);
                this.b++;
                n(qVarD);
                return null;
            } finally {
                unlock();
                G();
            }
        }

        boolean J(com.google.common.cache.q<K, V> qVar, int i) throws Throwable {
            r<K, V> rVar;
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.q<K, V> qVar2 = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> next = qVar2;
                while (next != null) {
                    if (next == qVar) {
                        this.d++;
                        rVar = this;
                        com.google.common.cache.q<K, V> qVarW = rVar.W(qVar2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), com.google.common.cache.r.COLLECTED);
                        int i2 = rVar.b - 1;
                        atomicReferenceArray.set(length, qVarW);
                        rVar.b = i2;
                        rVar.unlock();
                        rVar.G();
                        return true;
                    }
                    rVar = this;
                    int i3 = i;
                    try {
                        next = next.getNext();
                        this = rVar;
                        i = i3;
                    } catch (Throwable th) {
                        th = th;
                    }
                    th = th;
                    Throwable th2 = th;
                    rVar.unlock();
                    rVar.G();
                    throw th2;
                }
                r<K, V> rVar2 = this;
                rVar2.unlock();
                rVar2.G();
                return false;
            } catch (Throwable th3) {
                th = th3;
                rVar = this;
            }
        }

        boolean K(K k, int i, a0<K, V> a0Var) throws Throwable {
            r<K, V> rVar;
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> next = qVar;
                while (next != null) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        if (next.getValueReference() != a0Var) {
                            r<K, V> rVar2 = this;
                            rVar2.unlock();
                            if (!rVar2.isHeldByCurrentThread()) {
                                rVar2.G();
                            }
                            return false;
                        }
                        this.d++;
                        rVar = this;
                        com.google.common.cache.q<K, V> qVarW = rVar.W(qVar, next, key, i, a0Var.get(), a0Var, com.google.common.cache.r.COLLECTED);
                        int i2 = rVar.b - 1;
                        atomicReferenceArray.set(length, qVarW);
                        rVar.b = i2;
                        rVar.unlock();
                        if (!rVar.isHeldByCurrentThread()) {
                            rVar.G();
                        }
                        return true;
                    }
                    rVar = this;
                    int i3 = i;
                    a0<K, V> a0Var2 = a0Var;
                    try {
                        next = next.getNext();
                        this = rVar;
                        i = i3;
                        a0Var = a0Var2;
                    } catch (Throwable th) {
                        th = th;
                    }
                    th = th;
                    Throwable th2 = th;
                    rVar.unlock();
                    if (rVar.isHeldByCurrentThread()) {
                        throw th2;
                    }
                    rVar.G();
                    throw th2;
                }
                r<K, V> rVar3 = this;
                rVar3.unlock();
                if (!rVar3.isHeldByCurrentThread()) {
                    rVar3.G();
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                rVar = this;
            }
        }

        void L(com.google.common.cache.q<K, V> qVar, long j) {
            if (this.a.z()) {
                qVar.setAccessTime(j);
            }
            this.m.add(qVar);
        }

        void N(com.google.common.cache.q<K, V> qVar, long j) {
            if (this.a.z()) {
                qVar.setAccessTime(j);
            }
            this.j.add(qVar);
        }

        void O(com.google.common.cache.q<K, V> qVar, int i, long j) {
            j();
            this.c += (long) i;
            if (this.a.z()) {
                qVar.setAccessTime(j);
            }
            if (this.a.B()) {
                qVar.setWriteTime(j);
            }
            this.m.add(qVar);
            this.l.add(qVar);
        }

        V P(K k, int i, com.google.common.cache.g<? super K, V> gVar, boolean z) {
            m<K, V> mVarZ = z(k, i, z);
            if (mVarZ == null) {
                return null;
            }
            com.google.common.util.concurrent.p<V> pVarA = A(k, i, mVarZ, gVar);
            if (pVarA.isDone()) {
                try {
                    return (V) com.google.common.util.concurrent.y.a(pVarA);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        V Q(Object obj, int i) throws Throwable {
            r<K, V> rVar;
            Throwable th;
            com.google.common.cache.r rVar2;
            lock();
            try {
                H(this.a.p.a());
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> next = qVar;
                while (next != null) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(obj, key)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v = valueReference.get();
                        if (v == null) {
                            if (!valueReference.isActive()) {
                                break;
                            }
                            rVar2 = com.google.common.cache.r.COLLECTED;
                        } else {
                            try {
                                rVar2 = com.google.common.cache.r.EXPLICIT;
                            } catch (Throwable th2) {
                                th = th2;
                                rVar = this;
                            }
                        }
                        com.google.common.cache.r rVar3 = rVar2;
                        this.d++;
                        rVar = this;
                        com.google.common.cache.q<K, V> qVarW = rVar.W(qVar, next, key, i, v, valueReference, rVar3);
                        int i2 = rVar.b - 1;
                        atomicReferenceArray.set(length, qVarW);
                        rVar.b = i2;
                        rVar.unlock();
                        rVar.G();
                        return v;
                    }
                    rVar = this;
                    int i3 = i;
                    try {
                        next = next.getNext();
                        this = rVar;
                        i = i3;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    th = th3;
                    th = th;
                    rVar.unlock();
                    rVar.G();
                    throw th;
                }
                r<K, V> rVar4 = this;
                rVar4.unlock();
                rVar4.G();
                return null;
            } catch (Throwable th4) {
                th = th4;
                rVar = this;
            }
        }

        boolean R(Object obj, int i, Object obj2) throws Throwable {
            r<K, V> rVar;
            Throwable th;
            com.google.common.cache.r rVar2;
            lock();
            try {
                H(this.a.p.a());
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> next = qVar;
                while (next != null) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(obj, key)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v = valueReference.get();
                        if (!this.a.f.d(obj2, v)) {
                            if (v != null || !valueReference.isActive()) {
                                break;
                                break;
                            }
                            rVar2 = com.google.common.cache.r.COLLECTED;
                        } else {
                            try {
                                rVar2 = com.google.common.cache.r.EXPLICIT;
                            } catch (Throwable th2) {
                                th = th2;
                                rVar = this;
                            }
                        }
                        com.google.common.cache.r rVar3 = rVar2;
                        this.d++;
                        rVar = this;
                        com.google.common.cache.q<K, V> qVarW = rVar.W(qVar, next, key, i, v, valueReference, rVar3);
                        int i2 = rVar.b - 1;
                        atomicReferenceArray.set(length, qVarW);
                        rVar.b = i2;
                        boolean z = rVar3 == com.google.common.cache.r.EXPLICIT;
                        rVar.unlock();
                        rVar.G();
                        return z;
                    }
                    rVar = this;
                    int i3 = i;
                    try {
                        next = next.getNext();
                        this = rVar;
                        i = i3;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    th = th3;
                    th = th;
                    rVar.unlock();
                    rVar.G();
                    throw th;
                }
                r<K, V> rVar4 = this;
                rVar4.unlock();
                rVar4.G();
                return false;
            } catch (Throwable th4) {
                th = th4;
                rVar = this;
            }
        }

        void S(com.google.common.cache.q<K, V> qVar) {
            m(qVar.getKey(), qVar.getHash(), qVar.getValueReference().get(), qVar.getValueReference().a(), com.google.common.cache.r.COLLECTED);
            this.l.remove(qVar);
            this.m.remove(qVar);
        }

        boolean T(com.google.common.cache.q<K, V> qVar, int i, com.google.common.cache.r rVar) {
            AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
            int length = (atomicReferenceArray.length() - 1) & i;
            com.google.common.cache.q<K, V> qVar2 = atomicReferenceArray.get(length);
            for (com.google.common.cache.q<K, V> next = qVar2; next != null; next = next.getNext()) {
                if (next == qVar) {
                    this.d++;
                    com.google.common.cache.q<K, V> qVarW = W(qVar2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), rVar);
                    int i2 = this.b - 1;
                    atomicReferenceArray.set(length, qVarW);
                    this.b = i2;
                    return true;
                }
            }
            return false;
        }

        com.google.common.cache.q<K, V> U(com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2) {
            int i = this.b;
            com.google.common.cache.q<K, V> next = qVar2.getNext();
            while (qVar != qVar2) {
                com.google.common.cache.q<K, V> qVarH = h(qVar, next);
                if (qVarH != null) {
                    next = qVarH;
                } else {
                    S(qVar);
                    i--;
                }
                qVar = qVar.getNext();
            }
            this.b = i;
            return next;
        }

        boolean V(K k, int i, m<K, V> mVar) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.q<K, V> next = qVar; next != null; next = next.getNext()) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        if (next.getValueReference() != mVar) {
                            break;
                        }
                        if (mVar.isActive()) {
                            next.setValueReference(mVar.i());
                        } else {
                            atomicReferenceArray.set(length, U(qVar, next));
                        }
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                G();
            }
        }

        com.google.common.cache.q<K, V> W(com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2, K k, int i, V v, a0<K, V> a0Var, com.google.common.cache.r rVar) {
            m(k, i, v, a0Var.a(), rVar);
            this.l.remove(qVar2);
            this.m.remove(qVar2);
            if (!a0Var.isLoading()) {
                return U(qVar, qVar2);
            }
            a0Var.c(null);
            return qVar;
        }

        V X(K k, int i, V v) {
            lock();
            try {
                long jA = this.a.p.a();
                H(jA);
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> next = qVar;
                while (next != null) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        long j = jA;
                        a0<K, V> valueReference = next.getValueReference();
                        V v2 = valueReference.get();
                        if (v2 != null) {
                            com.google.common.cache.q<K, V> qVar2 = next;
                            this.d++;
                            m(k, i, v2, valueReference.a(), com.google.common.cache.r.REPLACED);
                            c0(qVar2, k, v, j);
                            n(qVar2);
                            unlock();
                            G();
                            return v2;
                        }
                        if (!valueReference.isActive()) {
                            break;
                        }
                        this.d++;
                        com.google.common.cache.q<K, V> qVarW = W(qVar, next, key, i, v2, valueReference, com.google.common.cache.r.COLLECTED);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, qVarW);
                        this.b = i2;
                        break;
                    }
                    com.google.common.cache.q<K, V> qVar3 = qVar;
                    long j2 = jA;
                    next = next.getNext();
                    qVar = qVar3;
                    jA = j2;
                }
                unlock();
                G();
                return null;
            } catch (Throwable th) {
                unlock();
                G();
                throw th;
            }
        }

        boolean Y(K k, int i, V v, V v2) {
            int i2 = i;
            lock();
            try {
                long jA = this.a.p.a();
                H(jA);
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = i2 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                com.google.common.cache.q<K, V> next = qVar;
                while (next != null) {
                    com.google.common.cache.q<K, V> qVar2 = next;
                    K key = qVar2.getKey();
                    if (qVar2.getHash() == i2 && key != null && this.a.e.d(k, key)) {
                        long j = jA;
                        a0<K, V> valueReference = qVar2.getValueReference();
                        V v3 = valueReference.get();
                        if (v3 != null) {
                            if (!this.a.f.d(v, v3)) {
                                L(qVar2, j);
                                break;
                            }
                            this.d++;
                            m(k, i, v3, valueReference.a(), com.google.common.cache.r.REPLACED);
                            c0(qVar2, k, v2, j);
                            n(qVar2);
                            unlock();
                            G();
                            return true;
                        }
                        if (!valueReference.isActive()) {
                            break;
                        }
                        this.d++;
                        com.google.common.cache.q<K, V> qVarW = W(qVar, qVar2, key, i2, v3, valueReference, com.google.common.cache.r.COLLECTED);
                        int i3 = this.b - 1;
                        atomicReferenceArray.set(length, qVarW);
                        this.b = i3;
                        break;
                    }
                    com.google.common.cache.q<K, V> qVar3 = qVar;
                    long j2 = jA;
                    next = qVar2.getNext();
                    qVar = qVar3;
                    i2 = i;
                    jA = j2;
                }
                unlock();
                G();
                return false;
            } catch (Throwable th) {
                unlock();
                G();
                throw th;
            }
        }

        void Z(long j) {
            if (tryLock()) {
                try {
                    k();
                    p(j);
                    this.k.set(0);
                } finally {
                    unlock();
                }
            }
        }

        void a0() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.a.w();
        }

        void b() {
            Z(this.a.p.a());
            a0();
        }

        V b0(com.google.common.cache.q<K, V> qVar, K k, int i, V v, long j, com.google.common.cache.g<? super K, V> gVar) {
            V vP;
            return (!this.a.C() || j - qVar.getWriteTime() <= this.a.m || qVar.getValueReference().isLoading() || (vP = P(k, i, gVar, true)) == null) ? v : vP;
        }

        void c() throws Throwable {
            r<K, V> rVar;
            if (this.b == 0) {
                return;
            }
            lock();
            try {
                H(this.a.p.a());
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                for (int i = 0; i < atomicReferenceArray.length(); i++) {
                    com.google.common.cache.q<K, V> next = atomicReferenceArray.get(i);
                    while (next != null) {
                        if (next.getValueReference().isActive()) {
                            K key = next.getKey();
                            V v = next.getValueReference().get();
                            rVar = this;
                            try {
                                rVar.m(key, next.getHash(), v, next.getValueReference().a(), (key == null || v == null) ? com.google.common.cache.r.COLLECTED : com.google.common.cache.r.EXPLICIT);
                            } catch (Throwable th) {
                                th = th;
                                rVar.unlock();
                                rVar.G();
                                throw th;
                            }
                        } else {
                            rVar = this;
                        }
                        next = next.getNext();
                        this = rVar;
                    }
                }
                rVar = this;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    atomicReferenceArray.set(i2, null);
                }
                rVar.e();
                rVar.l.clear();
                rVar.m.clear();
                rVar.k.set(0);
                rVar.d++;
                rVar.b = 0;
                rVar.unlock();
                rVar.G();
            } catch (Throwable th2) {
                th = th2;
                rVar = this;
            }
        }

        void c0(com.google.common.cache.q<K, V> qVar, K k, V v, long j) {
            a0<K, V> valueReference = qVar.getValueReference();
            int iWeigh = this.a.j.weigh(k, v);
            com.google.common.base.s.z(iWeigh >= 0, "Weights must be non-negative");
            qVar.setValueReference(this.a.h.referenceValue(this, qVar, v, iWeigh));
            O(qVar, iWeigh, j);
            valueReference.c(v);
        }

        void d() {
            while (this.h.poll() != null) {
            }
        }

        boolean d0(K k, int i, m<K, V> mVar, V v) {
            lock();
            try {
                long jA = this.a.p.a();
                H(jA);
                int i2 = this.b + 1;
                if (i2 > this.e) {
                    o();
                    i2 = this.b + 1;
                }
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.q<K, V> qVar = atomicReferenceArray.get(length);
                for (com.google.common.cache.q<K, V> next = qVar; next != null; next = next.getNext()) {
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        a0<K, V> valueReference = next.getValueReference();
                        V v2 = valueReference.get();
                        if (mVar != valueReference && (v2 != null || valueReference == k.x)) {
                            m(k, i, v, 0, com.google.common.cache.r.REPLACED);
                            return false;
                        }
                        this.d++;
                        if (mVar.isActive()) {
                            m(k, i, v2, mVar.a(), v2 == null ? com.google.common.cache.r.COLLECTED : com.google.common.cache.r.REPLACED);
                            i2--;
                        }
                        com.google.common.cache.q<K, V> qVar2 = next;
                        c0(qVar2, k, v, jA);
                        this.b = i2;
                        n(qVar2);
                        return true;
                    }
                }
                this.d++;
                com.google.common.cache.q<K, V> qVarD = D(k, i, qVar);
                c0(qVarD, k, v, jA);
                atomicReferenceArray.set(length, qVarD);
                this.b = i2;
                n(qVarD);
                return true;
            } finally {
                unlock();
                G();
            }
        }

        void e() {
            if (this.a.I()) {
                d();
            }
            if (this.a.J()) {
                f();
            }
        }

        void e0() {
            if (tryLock()) {
                try {
                    k();
                } finally {
                    unlock();
                }
            }
        }

        void f() {
            while (this.i.poll() != null) {
            }
        }

        void f0(long j) {
            if (tryLock()) {
                try {
                    p(j);
                } finally {
                    unlock();
                }
            }
        }

        boolean g(Object obj, int i) {
            try {
                if (this.b == 0) {
                    return false;
                }
                com.google.common.cache.q<K, V> qVarV = v(obj, i, this.a.p.a());
                if (qVarV == null) {
                    return false;
                }
                return qVarV.getValueReference().get() != null;
            } finally {
                F();
            }
        }

        V g0(com.google.common.cache.q<K, V> qVar, K k, a0<K, V> a0Var) throws ExecutionException {
            if (!a0Var.isLoading()) {
                throw new AssertionError();
            }
            com.google.common.base.s.D(!Thread.holdsLock(qVar), "Recursive load of: %s", k);
            try {
                V vD = a0Var.d();
                if (vD != null) {
                    N(qVar, this.a.p.a());
                    this.n.d(1);
                    return vD;
                }
                throw new com.google.common.cache.g.c("CacheLoader returned null for key " + k + ".");
            } catch (Throwable th) {
                this.n.d(1);
                throw th;
            }
        }

        com.google.common.cache.q<K, V> h(com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2) {
            K key = qVar.getKey();
            if (key == null) {
                return null;
            }
            a0<K, V> valueReference = qVar.getValueReference();
            V v = valueReference.get();
            if (v == null && valueReference.isActive()) {
                return null;
            }
            com.google.common.cache.q<K, V> qVarCopyEntry = this.a.q.copyEntry(this, qVar, qVar2, key);
            qVarCopyEntry.setValueReference(valueReference.e(this.i, v, qVarCopyEntry));
            return qVarCopyEntry;
        }

        void i() throws Throwable {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = this.h.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.x((com.google.common.cache.q) referencePoll);
                i++;
            } while (i != 16);
        }

        void j() {
            while (true) {
                com.google.common.cache.q<K, V> qVarPoll = this.j.poll();
                if (qVarPoll == null) {
                    return;
                }
                if (this.m.contains(qVarPoll)) {
                    this.m.add(qVarPoll);
                }
            }
        }

        void k() throws Throwable {
            if (this.a.I()) {
                i();
            }
            if (this.a.J()) {
                l();
            }
        }

        void l() throws Throwable {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = this.i.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.y((a0) referencePoll);
                i++;
            } while (i != 16);
        }

        void m(K k, int i, V v, int i2, com.google.common.cache.r rVar) {
            this.c -= (long) i2;
            if (rVar.wasEvicted()) {
                this.n.b();
            }
            if (this.a.n != k.y) {
                this.a.n.offer(com.google.common.cache.t.a(k, v, rVar));
            }
        }

        void n(com.google.common.cache.q<K, V> qVar) {
            if (this.a.i()) {
                j();
                if (qVar.getValueReference().a() > this.g && !T(qVar, qVar.getHash(), com.google.common.cache.r.SIZE)) {
                    throw new AssertionError();
                }
                while (this.c > this.g) {
                    com.google.common.cache.q<K, V> qVarX = x();
                    if (!T(qVarX, qVarX.getHash(), com.google.common.cache.r.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        void o() {
            AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.b;
            AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArrayE = E(length << 1);
            this.e = (atomicReferenceArrayE.length() * 3) / 4;
            int length2 = atomicReferenceArrayE.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                com.google.common.cache.q<K, V> next = atomicReferenceArray.get(i2);
                if (next != null) {
                    com.google.common.cache.q<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayE.set(hash, next);
                    } else {
                        com.google.common.cache.q<K, V> qVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                qVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayE.set(hash, qVar);
                        while (next != qVar) {
                            int hash3 = next.getHash() & length2;
                            com.google.common.cache.q<K, V> qVarH = h(next, atomicReferenceArrayE.get(hash3));
                            if (qVarH != null) {
                                atomicReferenceArrayE.set(hash3, qVarH);
                            } else {
                                S(next);
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.f = atomicReferenceArrayE;
            this.b = i;
        }

        void p(long j) {
            com.google.common.cache.q<K, V> qVarPeek;
            com.google.common.cache.q<K, V> qVarPeek2;
            j();
            do {
                qVarPeek = this.l.peek();
                if (qVarPeek == null || !this.a.q(qVarPeek, j)) {
                    do {
                        qVarPeek2 = this.m.peek();
                        if (qVarPeek2 == null || !this.a.q(qVarPeek2, j)) {
                            return;
                        }
                    } while (T(qVarPeek2, qVarPeek2.getHash(), com.google.common.cache.r.EXPIRED));
                    throw new AssertionError();
                }
            } while (T(qVarPeek, qVarPeek.getHash(), com.google.common.cache.r.EXPIRED));
            throw new AssertionError();
        }

        V q(Object obj, int i) throws Throwable {
            r<K, V> rVar;
            try {
                if (this.b != 0) {
                    long jA = this.a.p.a();
                    com.google.common.cache.q<K, V> qVarV = v(obj, i, jA);
                    if (qVarV == null) {
                        F();
                        return null;
                    }
                    V v = qVarV.getValueReference().get();
                    try {
                        if (v != null) {
                            N(qVarV, jA);
                            V vB0 = b0(qVarV, qVarV.getKey(), i, v, jA, this.a.s);
                            F();
                            return vB0;
                        }
                        rVar = this;
                        rVar.e0();
                    } catch (Throwable th) {
                        th = th;
                    }
                    Throwable th2 = th;
                    F();
                    throw th2;
                }
                rVar = this;
                rVar.F();
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        V r(K k, int i, com.google.common.cache.g<? super K, V> gVar) throws Throwable {
            r<K, V> rVar;
            K k2;
            com.google.common.cache.q<K, V> qVarT;
            com.google.common.base.s.s(k);
            com.google.common.base.s.s(gVar);
            try {
                try {
                    try {
                        if (this.b != 0 && (qVarT = t(k, i)) != null) {
                            long jA = this.a.p.a();
                            V vW = w(qVarT, jA);
                            if (vW != null) {
                                N(qVarT, jA);
                                this.n.a(1);
                                V vB0 = b0(qVarT, k, i, vW, jA, gVar);
                                F();
                                return vB0;
                            }
                            rVar = this;
                            k2 = k;
                            a0<K, V> valueReference = qVarT.getValueReference();
                            if (valueReference.isLoading()) {
                                V vG0 = rVar.g0(qVarT, k2, valueReference);
                                rVar.F();
                                return vG0;
                            }
                            ExecutionException executionException = e;
                            Throwable cause = executionException.getCause();
                            if (cause instanceof Error) {
                                throw new com.google.common.util.concurrent.d((Error) cause);
                            }
                            if (cause instanceof RuntimeException) {
                                throw new com.google.common.util.concurrent.x(cause);
                            }
                            throw executionException;
                        }
                        rVar = this;
                        k2 = k;
                        V vC = rVar.C(k2, i, gVar);
                        rVar.F();
                        return vC;
                    } catch (ExecutionException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    F();
                    throw th2;
                }
            } catch (ExecutionException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                F();
                throw th4;
            }
        }

        V s(K k, int i, m<K, V> mVar, com.google.common.util.concurrent.p<V> pVar) throws Throwable {
            V v;
            try {
                v = (V) com.google.common.util.concurrent.y.a(pVar);
                try {
                    if (v != null) {
                        this.n.c(mVar.g());
                        d0(k, i, mVar, v);
                        return v;
                    }
                    throw new com.google.common.cache.g.c("CacheLoader returned null for key " + k + ".");
                } catch (Throwable th) {
                    th = th;
                    if (v == null) {
                        this.n.e(mVar.g());
                        V(k, i, mVar);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                v = null;
            }
        }

        com.google.common.cache.q<K, V> t(Object obj, int i) {
            for (com.google.common.cache.q<K, V> qVarU = u(i); qVarU != null; qVarU = qVarU.getNext()) {
                if (qVarU.getHash() == i) {
                    K key = qVarU.getKey();
                    if (key == null) {
                        e0();
                    } else if (this.a.e.d(obj, key)) {
                        return qVarU;
                    }
                }
            }
            return null;
        }

        com.google.common.cache.q<K, V> u(int i) {
            AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
            return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
        }

        com.google.common.cache.q<K, V> v(Object obj, int i, long j) {
            com.google.common.cache.q<K, V> qVarT = t(obj, i);
            if (qVarT == null) {
                return null;
            }
            if (!this.a.q(qVarT, j)) {
                return qVarT;
            }
            f0(j);
            return null;
        }

        V w(com.google.common.cache.q<K, V> qVar, long j) {
            if (qVar.getKey() == null) {
                e0();
                return null;
            }
            V v = qVar.getValueReference().get();
            if (v == null) {
                e0();
                return null;
            }
            if (!this.a.q(qVar, j)) {
                return v;
            }
            f0(j);
            return null;
        }

        com.google.common.cache.q<K, V> x() {
            for (com.google.common.cache.q<K, V> qVar : this.m) {
                if (qVar.getValueReference().a() > 0) {
                    return qVar;
                }
            }
            throw new AssertionError();
        }

        void y(AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray) {
            this.e = (atomicReferenceArray.length() * 3) / 4;
            if (!this.a.e()) {
                int i = this.e;
                if (i == this.g) {
                    this.e = i + 1;
                }
            }
            this.f = atomicReferenceArray;
        }

        m<K, V> z(K k, int i, boolean z) {
            lock();
            try {
                long jA = this.a.p.a();
                H(jA);
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = this.f;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.q<K, V> qVar = (com.google.common.cache.q) atomicReferenceArray.get(length);
                for (com.google.common.cache.q next = qVar; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        a0<K, V> valueReference = next.getValueReference();
                        if (!valueReference.isLoading() && (!z || jA - next.getWriteTime() >= this.a.m)) {
                            this.d++;
                            m<K, V> mVar = new m<>(valueReference);
                            next.setValueReference(mVar);
                            return mVar;
                        }
                        return null;
                    }
                }
                this.d++;
                m<K, V> mVar2 = new m<>();
                com.google.common.cache.q<K, V> qVarD = D(k, i, qVar);
                qVarD.setValueReference(mVar2);
                atomicReferenceArray.set(length, qVarD);
                return mVar2;
            } finally {
                unlock();
                G();
            }
        }
    }

    static class s<K, V> extends SoftReference<V> implements a0<K, V> {
        final com.google.common.cache.q<K, V> a;

        s(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            super(v, referenceQueue);
            this.a = qVar;
        }

        public int a() {
            return 1;
        }

        @Override // com.google.common.cache.k.a0
        public com.google.common.cache.q<K, V> b() {
            return this.a;
        }

        @Override // com.google.common.cache.k.a0
        public void c(V v) {
        }

        @Override // com.google.common.cache.k.a0
        public V d() {
            return get();
        }

        public a0<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            return new s(referenceQueue, v, qVar);
        }

        @Override // com.google.common.cache.k.a0
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.k.a0
        public boolean isLoading() {
            return false;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static abstract class t {
        public static final t STRONG = new a("STRONG", 0);
        public static final t SOFT = new b("SOFT", 1);
        public static final t WEAK = new c("WEAK", 2);
        private static final /* synthetic */ t[] $VALUES = $values();

        final enum a extends t {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.t
            com.google.common.base.i<Object> defaultEquivalence() {
                return com.google.common.base.i.c();
            }

            @Override // com.google.common.cache.k.t
            <K, V> a0<K, V> referenceValue(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, V v, int i) {
                return i == 1 ? new x(v) : new i0(v, i);
            }
        }

        final enum b extends t {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.t
            com.google.common.base.i<Object> defaultEquivalence() {
                return com.google.common.base.i.f();
            }

            @Override // com.google.common.cache.k.t
            <K, V> a0<K, V> referenceValue(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, V v, int i) {
                return i == 1 ? new s(rVar.i, v, qVar) : new h0(rVar.i, v, qVar, i);
            }
        }

        final enum c extends t {
            c(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.cache.k.t
            com.google.common.base.i<Object> defaultEquivalence() {
                return com.google.common.base.i.f();
            }

            @Override // com.google.common.cache.k.t
            <K, V> a0<K, V> referenceValue(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, V v, int i) {
                return i == 1 ? new f0(rVar.i, v, qVar) : new j0(rVar.i, v, qVar, i);
            }
        }

        private static /* synthetic */ t[] $values() {
            return new t[]{STRONG, SOFT, WEAK};
        }

        private t(String str, int i) {
            super(str, i);
        }

        public static t valueOf(String str) {
            return (t) Enum.valueOf(t.class, str);
        }

        public static t[] values() {
            return (t[]) $VALUES.clone();
        }

        abstract com.google.common.base.i<Object> defaultEquivalence();

        abstract <K, V> a0<K, V> referenceValue(r<K, V> rVar, com.google.common.cache.q<K, V> qVar, V v, int i);

        /* synthetic */ t(String str, int i, a aVar) {
            this(str, i);
        }
    }

    static final class u<K, V> extends w<K, V> {
        volatile long e;
        com.google.common.cache.q<K, V> f;
        com.google.common.cache.q<K, V> g;

        u(K k, int i, com.google.common.cache.q<K, V> qVar) {
            super(k, i, qVar);
            this.e = Long.MAX_VALUE;
            this.f = k.t();
            this.g = k.t();
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public long getAccessTime() {
            return this.e;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setAccessTime(long j) {
            this.e = j;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setNextInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.f = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setPreviousInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.g = qVar;
        }
    }

    static final class v<K, V> extends w<K, V> {
        volatile long e;
        com.google.common.cache.q<K, V> f;
        com.google.common.cache.q<K, V> g;
        volatile long h;
        com.google.common.cache.q<K, V> i;
        com.google.common.cache.q<K, V> j;

        v(K k, int i, com.google.common.cache.q<K, V> qVar) {
            super(k, i, qVar);
            this.e = Long.MAX_VALUE;
            this.f = k.t();
            this.g = k.t();
            this.h = Long.MAX_VALUE;
            this.i = k.t();
            this.j = k.t();
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public long getAccessTime() {
            return this.e;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInWriteQueue() {
            return this.i;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInWriteQueue() {
            return this.j;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public long getWriteTime() {
            return this.h;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setAccessTime(long j) {
            this.e = j;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setNextInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.f = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setNextInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.i = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setPreviousInAccessQueue(com.google.common.cache.q<K, V> qVar) {
            this.g = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setPreviousInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.j = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setWriteTime(long j) {
            this.h = j;
        }
    }

    static class w<K, V> extends d<K, V> {
        final K a;
        final int b;
        final com.google.common.cache.q<K, V> c;
        volatile a0<K, V> d = k.F();

        w(K k, int i, com.google.common.cache.q<K, V> qVar) {
            this.a = k;
            this.b = i;
            this.c = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public int getHash() {
            return this.b;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNext() {
            return this.c;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public a0<K, V> getValueReference() {
            return this.d;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setValueReference(a0<K, V> a0Var) {
            this.d = a0Var;
        }
    }

    static class x<K, V> implements a0<K, V> {
        final V a;

        x(V v) {
            this.a = v;
        }

        @Override // com.google.common.cache.k.a0
        public int a() {
            return 1;
        }

        @Override // com.google.common.cache.k.a0
        public com.google.common.cache.q<K, V> b() {
            return null;
        }

        @Override // com.google.common.cache.k.a0
        public void c(V v) {
        }

        @Override // com.google.common.cache.k.a0
        public V d() {
            return get();
        }

        @Override // com.google.common.cache.k.a0
        public a0<K, V> e(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.q<K, V> qVar) {
            return this;
        }

        @Override // com.google.common.cache.k.a0
        public V get() {
            return this.a;
        }

        @Override // com.google.common.cache.k.a0
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.k.a0
        public boolean isLoading() {
            return false;
        }
    }

    static final class y<K, V> extends w<K, V> {
        volatile long e;
        com.google.common.cache.q<K, V> f;
        com.google.common.cache.q<K, V> g;

        y(K k, int i, com.google.common.cache.q<K, V> qVar) {
            super(k, i, qVar);
            this.e = Long.MAX_VALUE;
            this.f = k.t();
            this.g = k.t();
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getNextInWriteQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public com.google.common.cache.q<K, V> getPreviousInWriteQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public long getWriteTime() {
            return this.e;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setNextInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.f = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setPreviousInWriteQueue(com.google.common.cache.q<K, V> qVar) {
            this.g = qVar;
        }

        @Override // com.google.common.cache.k.d, com.google.common.cache.q
        public void setWriteTime(long j) {
            this.e = j;
        }
    }

    final class z extends k<K, V>.i<V> {
        z() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    k(com.google.common.cache.d<? super K, ? super V> dVar, com.google.common.cache.g<? super K, V> gVar) {
        this.d = Math.min(dVar.j(), ImageMetadata.CONTROL_AE_ANTIBANDING_MODE);
        t tVarO = dVar.o();
        this.g = tVarO;
        this.h = dVar.v();
        this.e = dVar.n();
        this.f = dVar.u();
        long jP = dVar.p();
        this.i = jP;
        this.j = (com.google.common.cache.u<K, V>) dVar.w();
        this.k = dVar.k();
        this.l = dVar.l();
        this.m = dVar.q();
        com.google.common.cache.d.e eVar = (com.google.common.cache.s<K, V>) dVar.r();
        this.o = eVar;
        this.n = eVar == com.google.common.cache.d.e.INSTANCE ? h() : new ConcurrentLinkedQueue<>();
        this.p = dVar.t(A());
        this.q = f.getFactory(tVarO, G(), K());
        this.r = dVar.s().get();
        this.s = gVar;
        int iMin = Math.min(dVar.m(), 1073741824);
        if (i() && !e()) {
            iMin = (int) Math.min(iMin, jP);
        }
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        while (i5 < this.d && (!i() || ((long) i5) * 20 <= this.i)) {
            i4++;
            i5 <<= 1;
        }
        this.b = 32 - i4;
        this.a = i5 - 1;
        this.c = s(i5);
        int i6 = iMin / i5;
        while (i3 < (i6 * i5 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        if (i()) {
            long j2 = this.i;
            long j3 = i5;
            long j4 = (j2 / j3) + 1;
            long j5 = j2 % j3;
            while (true) {
                r<K, V>[] rVarArr = this.c;
                if (i2 >= rVarArr.length) {
                    return;
                }
                if (i2 == j5) {
                    j4--;
                }
                rVarArr[i2] = d(i3, j4, dVar.s().get());
                i2++;
            }
        } else {
            while (true) {
                r<K, V>[] rVarArr2 = this.c;
                if (i2 >= rVarArr2.length) {
                    return;
                }
                rVarArr2[i2] = d(i3, -1L, dVar.s().get());
                i2++;
            }
        }
    }

    static int D(int i2) {
        int i3 = i2 + ((i2 << 15) ^ (-12931));
        int i4 = i3 ^ (i3 >>> 10);
        int i5 = i4 + (i4 << 3);
        int i6 = i5 ^ (i5 >>> 6);
        int i7 = i6 + (i6 << 2) + (i6 << 14);
        return i7 ^ (i7 >>> 16);
    }

    static <K, V> a0<K, V> F() {
        return (a0<K, V>) x;
    }

    static <K, V> void b(com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2) {
        qVar.setNextInAccessQueue(qVar2);
        qVar2.setPreviousInAccessQueue(qVar);
    }

    static <K, V> void c(com.google.common.cache.q<K, V> qVar, com.google.common.cache.q<K, V> qVar2) {
        qVar.setNextInWriteQueue(qVar2);
        qVar2.setPreviousInWriteQueue(qVar);
    }

    static <E> Queue<E> h() {
        return (Queue<E>) y;
    }

    static <K, V> com.google.common.cache.q<K, V> t() {
        return q.INSTANCE;
    }

    static <K, V> void u(com.google.common.cache.q<K, V> qVar) {
        com.google.common.cache.q<K, V> qVarT = t();
        qVar.setNextInAccessQueue(qVarT);
        qVar.setPreviousInAccessQueue(qVarT);
    }

    static <K, V> void v(com.google.common.cache.q<K, V> qVar) {
        com.google.common.cache.q<K, V> qVarT = t();
        qVar.setNextInWriteQueue(qVarT);
        qVar.setPreviousInWriteQueue(qVarT);
    }

    boolean A() {
        return B() || z();
    }

    boolean B() {
        return k() || C();
    }

    boolean C() {
        return this.m > 0;
    }

    r<K, V> E(int i2) {
        return this.c[this.a & (i2 >>> this.b)];
    }

    boolean G() {
        return H() || z();
    }

    boolean H() {
        return j() || i();
    }

    boolean I() {
        return this.g != t.STRONG;
    }

    boolean J() {
        return this.h != t.STRONG;
    }

    boolean K() {
        return L() || B();
    }

    boolean L() {
        return k();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() throws Throwable {
        for (r<K, V> rVar : this.c) {
            rVar.c();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iP = p(obj);
        return E(iP).g(obj, iP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        int i2 = 0;
        if (obj == null) {
            return false;
        }
        long jA = this.p.a();
        r<K, V>[] rVarArr = this.c;
        long j2 = -1;
        int i3 = 0;
        while (i3 < 3) {
            int length = rVarArr.length;
            long j3 = 0;
            int i4 = i2 == true ? 1 : 0;
            while (i4 < length) {
                r<K, V> rVar = rVarArr[i4];
                int i5 = rVar.b;
                AtomicReferenceArray<com.google.common.cache.q<K, V>> atomicReferenceArray = rVar.f;
                int i6 = i2;
                while (i6 < atomicReferenceArray.length()) {
                    com.google.common.cache.q<K, V> next = atomicReferenceArray.get(i6);
                    while (next != null) {
                        r<K, V>[] rVarArr2 = rVarArr;
                        V vW = rVar.w(next, jA);
                        com.google.common.cache.q<K, V> qVar = next;
                        if (vW != null && this.f.d(obj, vW)) {
                            return true;
                        }
                        next = qVar.getNext();
                        rVarArr = rVarArr2;
                    }
                    i6++;
                }
                j3 += (long) rVar.d;
                i4++;
                i2 = i6;
            }
            boolean z2 = i2;
            r<K, V>[] rVarArr3 = rVarArr;
            if (j3 == j2) {
                return z2;
            }
            i3++;
            j2 = j3;
            i2 = z2 ? 1 : 0;
            rVarArr = rVarArr3;
        }
        return i2 == true ? 1 : 0;
    }

    r<K, V> d(int i2, long j2, com.google.common.cache.b bVar) {
        return new r<>(this, i2, j2, bVar);
    }

    boolean e() {
        return this.j != com.google.common.cache.d.f.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.v;
        if (set != null) {
            return set;
        }
        h hVar = new h();
        this.v = hVar;
        return hVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iP = p(obj);
        return E(iP).q(obj, iP);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V getOrDefault(Object obj, V v2) {
        V v3 = get(obj);
        return v3 != null ? v3 : v2;
    }

    boolean i() {
        return this.i >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        r<K, V>[] rVarArr = this.c;
        long j2 = 0;
        for (r<K, V> rVar : rVarArr) {
            if (rVar.b != 0) {
                return false;
            }
            j2 += (long) rVar.d;
        }
        if (j2 == 0) {
            return true;
        }
        for (r<K, V> rVar2 : rVarArr) {
            if (rVar2.b != 0) {
                return false;
            }
            j2 -= (long) rVar2.d;
        }
        return j2 == 0;
    }

    boolean j() {
        return this.k > 0;
    }

    boolean k() {
        return this.l > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.t;
        if (set != null) {
            return set;
        }
        C0013k c0013k = new C0013k();
        this.t = c0013k;
        return c0013k;
    }

    V l(K k, com.google.common.cache.g<? super K, V> gVar) throws ExecutionException {
        int iP = p(com.google.common.base.s.s(k));
        return E(iP).r(k, iP, gVar);
    }

    public V m(Object obj) throws Throwable {
        int iP = p(com.google.common.base.s.s(obj));
        V vQ = E(iP).q(obj, iP);
        if (vQ == null) {
            this.r.d(1);
            return vQ;
        }
        this.r.a(1);
        return vQ;
    }

    V n(com.google.common.cache.q<K, V> qVar, long j2) {
        V v2;
        if (qVar.getKey() == null || (v2 = qVar.getValueReference().get()) == null || q(qVar, j2)) {
            return null;
        }
        return v2;
    }

    V o(K k) throws ExecutionException {
        return l(k, this.s);
    }

    int p(Object obj) {
        return D(this.e.e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v2) {
        com.google.common.base.s.s(k);
        com.google.common.base.s.s(v2);
        int iP = p(k);
        return E(iP).I(k, iP, v2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k, V v2) {
        com.google.common.base.s.s(k);
        com.google.common.base.s.s(v2);
        int iP = p(k);
        return E(iP).I(k, iP, v2, true);
    }

    boolean q(com.google.common.cache.q<K, V> qVar, long j2) {
        com.google.common.base.s.s(qVar);
        if (!j() || j2 - qVar.getAccessTime() < this.k) {
            return k() && j2 - qVar.getWriteTime() >= this.l;
        }
        return true;
    }

    long r() {
        long jMax = 0;
        for (r<K, V> rVar : this.c) {
            jMax += (long) Math.max(0, rVar.b);
        }
        return jMax;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iP = p(obj);
        return E(iP).Q(obj, iP);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k, V v2, V v3) {
        com.google.common.base.s.s(k);
        com.google.common.base.s.s(v3);
        if (v2 == null) {
            return false;
        }
        int iP = p(k);
        return E(iP).Y(k, iP, v2, v3);
    }

    final r<K, V>[] s(int i2) {
        return new r[i2];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return com.google.common.primitives.g.o(r());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.u;
        if (collection != null) {
            return collection;
        }
        b0 b0Var = new b0();
        this.u = b0Var;
        return b0Var;
    }

    void w() {
        while (true) {
            com.google.common.cache.t<K, V> tVarPoll = this.n.poll();
            if (tVarPoll == null) {
                return;
            }
            try {
                this.o.onRemoval(tVarPoll);
            } catch (Throwable th) {
                w.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    void x(com.google.common.cache.q<K, V> qVar) throws Throwable {
        int hash = qVar.getHash();
        E(hash).J(qVar, hash);
    }

    void y(a0<K, V> a0Var) throws Throwable {
        com.google.common.cache.q<K, V> qVarB = a0Var.b();
        int hash = qVarB.getHash();
        E(hash).K(qVarB.getKey(), hash, a0Var);
    }

    boolean z() {
        return j();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iP = p(obj);
        return E(iP).R(obj, iP, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k, V v2) {
        com.google.common.base.s.s(k);
        com.google.common.base.s.s(v2);
        int iP = p(k);
        return E(iP).X(k, iP, v2);
    }
}
