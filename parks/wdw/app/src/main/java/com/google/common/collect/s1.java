package com.google.common.collect;

import com.google.ar.core.ImageMetadata;
import com.google.common.collect.s1.i;
import com.google.common.collect.s1.m;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes34.dex */
class s1<K, V, E extends i<K, V, E>, S extends m<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final a0<Object, Object, e> j = new a();
    private static final long serialVersionUID = 5;
    final transient int a;
    final transient int b;
    final transient m<K, V, E, S>[] c;
    final int d;
    final com.google.common.base.i<Object> e;
    final transient j<K, V, E, S> f;
    transient Set<K> g;
    transient Collection<V> h;
    transient Set<Map.Entry<K, V>> i;

    class a implements a0<Object, Object, e> {
        a() {
        }

        @Override // com.google.common.collect.s1.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a0<Object, Object, e> a(ReferenceQueue<Object> referenceQueue, e eVar) {
            return this;
        }

        @Override // com.google.common.collect.s1.a0
        public void clear() {
        }

        @Override // com.google.common.collect.s1.a0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public e b() {
            return null;
        }

        @Override // com.google.common.collect.s1.a0
        public Object get() {
            return null;
        }
    }

    interface a0<K, V, E extends i<K, V, E>> {
        a0<K, V, E> a(ReferenceQueue<V> referenceQueue, E e);

        E b();

        void clear();

        V get();
    }

    static abstract class b<K, V> extends j0<K, V> implements Serializable {
        private static final long serialVersionUID = 3;
        final o a;
        final o b;
        final com.google.common.base.i<Object> c;
        final com.google.common.base.i<Object> d;
        final int e;
        transient ConcurrentMap<K, V> f;

        b(o oVar, o oVar2, com.google.common.base.i<Object> iVar, com.google.common.base.i<Object> iVar2, int i, ConcurrentMap<K, V> concurrentMap) {
            this.a = oVar;
            this.b = oVar2;
            this.c = iVar;
            this.d = iVar2;
            this.e = i;
            this.f = concurrentMap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.k0, com.google.common.collect.m0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public ConcurrentMap<K, V> delegate() {
            return this.f;
        }

        void k(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.f.put((K) object, (V) objectInputStream.readObject());
            }
        }

        r1 l(ObjectInputStream objectInputStream) throws IOException {
            return new r1().g(objectInputStream.readInt()).j(this.a).k(this.b).h(this.c).a(this.e);
        }

        void o(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.f.size());
            for (Map.Entry<K, V> entry : this.f.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }
    }

    static final class b0<K, V, E extends i<K, V, E>> extends WeakReference<V> implements a0<K, V, E> {
        final E a;

        b0(ReferenceQueue<V> referenceQueue, V v, E e) {
            super(v, referenceQueue);
            this.a = e;
        }

        @Override // com.google.common.collect.s1.a0
        public a0<K, V, E> a(ReferenceQueue<V> referenceQueue, E e) {
            return new b0(referenceQueue, get(), e);
        }

        @Override // com.google.common.collect.s1.a0
        public E b() {
            return this.a;
        }
    }

    static abstract class c<K, V, E extends i<K, V, E>> implements i<K, V, E> {
        final K a;
        final int b;

        c(K k, int i) {
            this.a = k;
            this.b = i;
        }

        @Override // com.google.common.collect.s1.i
        public final int getHash() {
            return this.b;
        }

        @Override // com.google.common.collect.s1.i
        public final K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.s1.i
        public E getNext() {
            return null;
        }
    }

    final class c0 extends com.google.common.collect.f<K, V> {
        final K a;
        V b;

        c0(K k, V v) {
            this.a = k;
            this.b = v;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.a.equals(entry.getKey()) && this.b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        @Override // com.google.common.collect.f, java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) s1.this.put(this.a, v);
            this.b = v;
            return v2;
        }
    }

    static abstract class d<K, V, E extends i<K, V, E>> extends WeakReference<K> implements i<K, V, E> {
        final int a;

        d(ReferenceQueue<K> referenceQueue, K k, int i) {
            super(k, referenceQueue);
            this.a = i;
        }

        @Override // com.google.common.collect.s1.i
        public final int getHash() {
            return this.a;
        }

        @Override // com.google.common.collect.s1.i
        public final K getKey() {
            return get();
        }

        @Override // com.google.common.collect.s1.i
        public E getNext() {
            return null;
        }
    }

    static final class e implements i<Object, Object, e> {
        private e() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.s1.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e getNext() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.s1.i
        public int getHash() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.s1.i
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.s1.i
        public Object getValue() {
            throw new AssertionError();
        }
    }

    final class f extends s1<K, V, E, S>.h<Map.Entry<K, V>> {
        f() {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    final class g extends AbstractSet<Map.Entry<K, V>> {
        g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            s1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = s1.this.get(key)) != null && s1.this.n().d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return s1.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && s1.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s1.this.size();
        }
    }

    abstract class h<T> implements Iterator<T> {
        int a;
        int b = -1;
        m<K, V, E, S> c;
        AtomicReferenceArray<E> d;
        E e;
        s1<K, V, E, S>.c0 f;
        s1<K, V, E, S>.c0 g;

        h() {
            this.a = s1.this.c.length - 1;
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
                m<K, V, E, S>[] mVarArr = s1.this.c;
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
                Object objD = s1.this.d(e);
                if (objD == null) {
                    return false;
                }
                this.f = new c0(key, objD);
                return true;
            } finally {
                this.c.r();
            }
        }

        s1<K, V, E, S>.c0 c() {
            s1<K, V, E, S>.c0 c0Var = this.f;
            if (c0Var == null) {
                throw new NoSuchElementException();
            }
            this.g = c0Var;
            a();
            return this.g;
        }

        boolean d() {
            E e = this.e;
            if (e == null) {
                return false;
            }
            while (true) {
                this.e = (E) e.getNext();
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
            com.google.common.collect.t.d(this.g != null);
            s1.this.remove(this.g.getKey());
            this.g = null;
        }
    }

    interface i<K, V, E extends i<K, V, E>> {
        int getHash();

        K getKey();

        E getNext();

        V getValue();
    }

    interface j<K, V, E extends i<K, V, E>, S extends m<K, V, E, S>> {
        S a(s1<K, V, E, S> s1Var, int i);

        void b(S s, E e, V v);

        o c();

        E d(S s, E e, E e2);

        o e();

        E f(S s, K k, int i, E e);
    }

    final class k extends s1<K, V, E, S>.h<K> {
        k() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    final class l extends AbstractSet<K> {
        l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            s1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return s1.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return s1.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return s1.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s1.this.size();
        }
    }

    static abstract class m<K, V, E extends i<K, V, E>, S extends m<K, V, E, S>> extends ReentrantLock {
        final s1<K, V, E, S> a;
        volatile int b;
        int c;
        int d;
        volatile AtomicReferenceArray<E> e;
        final AtomicInteger f = new AtomicInteger();

        m(s1<K, V, E, S> s1Var, int i) {
            this.a = s1Var;
            m(q(i));
        }

        static <K, V, E extends i<K, V, E>> boolean n(E e) {
            return e.getValue() == null;
        }

        boolean A(K k, int i, V v, V v2) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (i next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        Object value = next.getValue();
                        if (value != null) {
                            if (!this.a.n().d(v, value)) {
                                return false;
                            }
                            this.c++;
                            E(next, v2);
                            return true;
                        }
                        if (n(next)) {
                            this.c++;
                            i iVarY = y(e, next);
                            int i2 = this.b - 1;
                            atomicReferenceArray.set(length, (E) iVarY);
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
            this.a.f.b(D(), e, v);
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
                i iVarK = k(obj, i);
                if (iVarK != null && iVarK.getValue() != null) {
                    z = true;
                }
                return z;
            } finally {
                r();
            }
        }

        E d(E e, E e2) {
            return (E) this.a.f.d(D(), e, e2);
        }

        void e(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.a.i((i) referencePoll);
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
                this.a.j((a0) referencePoll);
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
                E next = atomicReferenceArray.get(i2);
                if (next != null) {
                    i next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayQ.set(hash, next);
                    } else {
                        i iVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                iVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayQ.set(hash, iVar);
                        while (next != iVar) {
                            int hash3 = next.getHash() & length2;
                            i iVarD = d(next, (i) atomicReferenceArrayQ.get(hash3));
                            if (iVarD != null) {
                                atomicReferenceArrayQ.set(hash3, iVarD);
                            } else {
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.e = atomicReferenceArrayQ;
            this.b = i;
        }

        V h(Object obj, int i) {
            try {
                i iVarK = k(obj, i);
                if (iVarK == null) {
                    return null;
                }
                V v = (V) iVarK.getValue();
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
            for (E e = (E) j(i); e != null; e = (E) e.getNext()) {
                if (e.getHash() == i) {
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

        void o() {
        }

        void p() {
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
                for (i next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 == null) {
                            this.c++;
                            E(next, v);
                            this.b = this.b;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.c++;
                        E(next, v);
                        return v2;
                    }
                }
                this.c++;
                i iVarF = this.a.f.f(D(), k, i, e);
                E(iVarF, v);
                atomicReferenceArray.set(length, (E) iVarF);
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
                for (i next = e2; next != null; next = next.getNext()) {
                    if (next == e) {
                        this.c++;
                        i iVarY = y(e2, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
                        this.b = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        boolean v(K k, int i, a0<K, V, E> a0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (i next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        if (((z) next).getValueReference() != a0Var) {
                            return false;
                        }
                        this.c++;
                        i iVarY = y(e, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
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
                for (i next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(obj, key)) {
                        V v = (V) next.getValue();
                        if (v == null && !n(next)) {
                            return null;
                        }
                        this.c++;
                        i iVarY = y(e, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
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
                i next = e;
                while (true) {
                    boolean z = false;
                    if (next == null) {
                        return false;
                    }
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(obj, key)) {
                        if (this.a.n().d(obj2, next.getValue())) {
                            z = true;
                        } else if (!n(next)) {
                            return false;
                        }
                        this.c++;
                        i iVarY = y(e, next);
                        int i2 = this.b - 1;
                        atomicReferenceArray.set(length, (E) iVarY);
                        this.b = i2;
                        return z;
                    }
                    next = next.getNext();
                }
            } finally {
                unlock();
            }
        }

        E y(E e, E e2) {
            int i = this.b;
            E e3 = (E) e2.getNext();
            while (e != e2) {
                i iVarD = d(e, e3);
                if (iVarD != null) {
                    e3 = (E) iVarD;
                } else {
                    i--;
                }
                e = (E) e.getNext();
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
                for (i next = e; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.a.e.d(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 != null) {
                            this.c++;
                            E(next, v);
                            return v2;
                        }
                        if (n(next)) {
                            this.c++;
                            i iVarY = y(e, next);
                            int i2 = this.b - 1;
                            atomicReferenceArray.set(length, (E) iVarY);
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
    }

    private static final class n<K, V> extends b<K, V> {
        private static final long serialVersionUID = 3;

        n(o oVar, o oVar2, com.google.common.base.i<Object> iVar, com.google.common.base.i<Object> iVar2, int i, ConcurrentMap<K, V> concurrentMap) {
            super(oVar, oVar2, iVar, iVar2, i, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f = l(objectInputStream).i();
            k(objectInputStream);
        }

        private Object readResolve() {
            return this.f;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            o(objectOutputStream);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static abstract class o {
        public static final o STRONG = new a("STRONG", 0);
        public static final o WEAK = new b("WEAK", 1);
        private static final /* synthetic */ o[] $VALUES = $values();

        final enum a extends o {
            a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.s1.o
            com.google.common.base.i<Object> defaultEquivalence() {
                return com.google.common.base.i.c();
            }
        }

        final enum b extends o {
            b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.s1.o
            com.google.common.base.i<Object> defaultEquivalence() {
                return com.google.common.base.i.f();
            }
        }

        private static /* synthetic */ o[] $values() {
            return new o[]{STRONG, WEAK};
        }

        private o(String str, int i) {
            super(str, i);
        }

        public static o valueOf(String str) {
            return (o) Enum.valueOf(o.class, str);
        }

        public static o[] values() {
            return (o[]) $VALUES.clone();
        }

        abstract com.google.common.base.i<Object> defaultEquivalence();

        /* synthetic */ o(String str, int i, a aVar) {
            this(str, i);
        }
    }

    static class p<K, V> extends c<K, V, p<K, V>> implements i {
        private volatile V c;

        static final class a<K, V> implements j<K, V, p<K, V>, q<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            @Override // com.google.common.collect.s1.j
            public o c() {
                return o.STRONG;
            }

            @Override // com.google.common.collect.s1.j
            public o e() {
                return o.STRONG;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public p<K, V> d(q<K, V> qVar, p<K, V> pVar, p<K, V> pVar2) {
                p<K, V> pVarF = f(qVar, pVar.a, pVar.b, pVar2);
                ((p) pVarF).c = ((p) pVar).c;
                return pVarF;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public p<K, V> f(q<K, V> qVar, K k, int i, p<K, V> pVar) {
                return pVar == null ? new p<>(k, i, null) : new b(k, i, pVar);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public q<K, V> a(s1<K, V, p<K, V>, q<K, V>> s1Var, int i) {
                return new q<>(s1Var, i);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void b(q<K, V> qVar, p<K, V> pVar, V v) {
                ((p) pVar).c = v;
            }
        }

        private static final class b<K, V> extends p<K, V> {
            private final p<K, V> d;

            b(K k, int i, p<K, V> pVar) {
                super(k, i, null);
                this.d = pVar;
            }

            @Override // com.google.common.collect.s1.c, com.google.common.collect.s1.i
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public p<K, V> getNext() {
                return this.d;
            }
        }

        /* synthetic */ p(Object obj, int i, a aVar) {
            this(obj, i);
        }

        @Override // com.google.common.collect.s1.i
        public final V getValue() {
            return this.c;
        }

        private p(K k, int i) {
            super(k, i);
            this.c = null;
        }
    }

    static final class q<K, V> extends m<K, V, p<K, V>, q<K, V>> {
        q(s1<K, V, p<K, V>, q<K, V>> s1Var, int i) {
            super(s1Var, i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.s1.m
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public q<K, V> D() {
            return this;
        }
    }

    static class r<K, V> extends c<K, V, r<K, V>> implements z<K, V, r<K, V>> {
        private volatile a0<K, V, r<K, V>> c;

        static final class a<K, V> implements j<K, V, r<K, V>, s<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            @Override // com.google.common.collect.s1.j
            public o c() {
                return o.STRONG;
            }

            @Override // com.google.common.collect.s1.j
            public o e() {
                return o.WEAK;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public r<K, V> d(s<K, V> sVar, r<K, V> rVar, r<K, V> rVar2) {
                if (m.n(rVar)) {
                    return null;
                }
                r<K, V> rVarF = f(sVar, rVar.a, rVar.b, rVar2);
                ((r) rVarF).c = ((r) rVar).c.a(((s) sVar).g, rVarF);
                return rVarF;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public r<K, V> f(s<K, V> sVar, K k, int i, r<K, V> rVar) {
                return rVar == null ? new r<>(k, i, null) : new b(k, i, rVar);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public s<K, V> a(s1<K, V, r<K, V>, s<K, V>> s1Var, int i) {
                return new s<>(s1Var, i);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void b(s<K, V> sVar, r<K, V> rVar, V v) {
                a0 a0Var = ((r) rVar).c;
                ((r) rVar).c = new b0(((s) sVar).g, v, rVar);
                a0Var.clear();
            }
        }

        private static final class b<K, V> extends r<K, V> {
            private final r<K, V> d;

            b(K k, int i, r<K, V> rVar) {
                super(k, i, null);
                this.d = rVar;
            }

            @Override // com.google.common.collect.s1.c, com.google.common.collect.s1.i
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public r<K, V> getNext() {
                return this.d;
            }
        }

        /* synthetic */ r(Object obj, int i, a aVar) {
            this(obj, i);
        }

        @Override // com.google.common.collect.s1.i
        public final V getValue() {
            return this.c.get();
        }

        @Override // com.google.common.collect.s1.z
        public final a0<K, V, r<K, V>> getValueReference() {
            return this.c;
        }

        private r(K k, int i) {
            super(k, i);
            this.c = s1.m();
        }
    }

    static final class s<K, V> extends m<K, V, r<K, V>, s<K, V>> {
        private final ReferenceQueue<V> g;

        s(s1<K, V, r<K, V>, s<K, V>> s1Var, int i) {
            super(s1Var, i);
            this.g = new ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.s1.m
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public s<K, V> D() {
            return this;
        }

        @Override // com.google.common.collect.s1.m
        void o() {
            b(this.g);
        }

        @Override // com.google.common.collect.s1.m
        void p() {
            f(this.g);
        }
    }

    final class t extends s1<K, V, E, S>.h<V> {
        t() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    final class u extends AbstractCollection<V> {
        u() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            s1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return s1.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return s1.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new t();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return s1.this.size();
        }
    }

    static class v<K, V> extends d<K, V, v<K, V>> implements i {
        private volatile V b;

        static final class a<K, V> implements j<K, V, v<K, V>, w<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            @Override // com.google.common.collect.s1.j
            public o c() {
                return o.WEAK;
            }

            @Override // com.google.common.collect.s1.j
            public o e() {
                return o.STRONG;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public v<K, V> d(w<K, V> wVar, v<K, V> vVar, v<K, V> vVar2) {
                K key = vVar.getKey();
                if (key == null) {
                    return null;
                }
                v<K, V> vVarF = f(wVar, key, vVar.a, vVar2);
                ((v) vVarF).b = ((v) vVar).b;
                return vVarF;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public v<K, V> f(w<K, V> wVar, K k, int i, v<K, V> vVar) {
                return vVar == null ? new v<>(((w) wVar).g, k, i, null) : new b(((w) wVar).g, k, i, vVar, null);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public w<K, V> a(s1<K, V, v<K, V>, w<K, V>> s1Var, int i) {
                return new w<>(s1Var, i);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void b(w<K, V> wVar, v<K, V> vVar, V v) {
                ((v) vVar).b = v;
            }
        }

        private static final class b<K, V> extends v<K, V> {
            private final v<K, V> c;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i, v vVar, a aVar) {
                this(referenceQueue, obj, i, vVar);
            }

            @Override // com.google.common.collect.s1.d, com.google.common.collect.s1.i
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public v<K, V> getNext() {
                return this.c;
            }

            private b(ReferenceQueue<K> referenceQueue, K k, int i, v<K, V> vVar) {
                super(referenceQueue, k, i, null);
                this.c = vVar;
            }
        }

        /* synthetic */ v(ReferenceQueue referenceQueue, Object obj, int i, a aVar) {
            this(referenceQueue, obj, i);
        }

        @Override // com.google.common.collect.s1.i
        public final V getValue() {
            return this.b;
        }

        private v(ReferenceQueue<K> referenceQueue, K k, int i) {
            super(referenceQueue, k, i);
            this.b = null;
        }
    }

    static final class w<K, V> extends m<K, V, v<K, V>, w<K, V>> {
        private final ReferenceQueue<K> g;

        w(s1<K, V, v<K, V>, w<K, V>> s1Var, int i) {
            super(s1Var, i);
            this.g = new ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.s1.m
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public w<K, V> D() {
            return this;
        }

        @Override // com.google.common.collect.s1.m
        void o() {
            b(this.g);
        }

        @Override // com.google.common.collect.s1.m
        void p() {
            e(this.g);
        }
    }

    static class x<K, V> extends d<K, V, x<K, V>> implements z<K, V, x<K, V>> {
        private volatile a0<K, V, x<K, V>> b;

        static final class a<K, V> implements j<K, V, x<K, V>, y<K, V>> {
            private static final a<?, ?> a = new a<>();

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            @Override // com.google.common.collect.s1.j
            public o c() {
                return o.WEAK;
            }

            @Override // com.google.common.collect.s1.j
            public o e() {
                return o.WEAK;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public x<K, V> d(y<K, V> yVar, x<K, V> xVar, x<K, V> xVar2) {
                K key = xVar.getKey();
                if (key == null || m.n(xVar)) {
                    return null;
                }
                x<K, V> xVarF = f(yVar, key, xVar.a, xVar2);
                ((x) xVarF).b = ((x) xVar).b.a(((y) yVar).h, xVarF);
                return xVarF;
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public x<K, V> f(y<K, V> yVar, K k, int i, x<K, V> xVar) {
                return xVar == null ? new x<>(((y) yVar).g, k, i) : new b(((y) yVar).g, k, i, xVar);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public y<K, V> a(s1<K, V, x<K, V>, y<K, V>> s1Var, int i) {
                return new y<>(s1Var, i);
            }

            @Override // com.google.common.collect.s1.j
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void b(y<K, V> yVar, x<K, V> xVar, V v) {
                a0 a0Var = ((x) xVar).b;
                ((x) xVar).b = new b0(((y) yVar).h, v, xVar);
                a0Var.clear();
            }
        }

        private static final class b<K, V> extends x<K, V> {
            private final x<K, V> c;

            b(ReferenceQueue<K> referenceQueue, K k, int i, x<K, V> xVar) {
                super(referenceQueue, k, i);
                this.c = xVar;
            }

            @Override // com.google.common.collect.s1.d, com.google.common.collect.s1.i
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public x<K, V> getNext() {
                return this.c;
            }
        }

        x(ReferenceQueue<K> referenceQueue, K k, int i) {
            super(referenceQueue, k, i);
            this.b = s1.m();
        }

        @Override // com.google.common.collect.s1.i
        public final V getValue() {
            return this.b.get();
        }

        @Override // com.google.common.collect.s1.z
        public final a0<K, V, x<K, V>> getValueReference() {
            return this.b;
        }
    }

    static final class y<K, V> extends m<K, V, x<K, V>, y<K, V>> {
        private final ReferenceQueue<K> g;
        private final ReferenceQueue<V> h;

        y(s1<K, V, x<K, V>, y<K, V>> s1Var, int i) {
            super(s1Var, i);
            this.g = new ReferenceQueue<>();
            this.h = new ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.s1.m
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public y<K, V> D() {
            return this;
        }

        @Override // com.google.common.collect.s1.m
        void o() {
            b(this.g);
        }

        @Override // com.google.common.collect.s1.m
        void p() {
            e(this.g);
            f(this.h);
        }
    }

    interface z<K, V, E extends i<K, V, E>> extends i<K, V, E> {
        a0<K, V, E> getValueReference();
    }

    private s1(r1 r1Var, j<K, V, E, S> jVar) {
        this.d = Math.min(r1Var.b(), ImageMetadata.CONTROL_AE_ANTIBANDING_MODE);
        this.e = r1Var.d();
        this.f = jVar;
        int iMin = Math.min(r1Var.c(), 1073741824);
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        while (i5 < this.d) {
            i4++;
            i5 <<= 1;
        }
        this.b = 32 - i4;
        this.a = i5 - 1;
        this.c = h(i5);
        int i6 = iMin / i5;
        while (i3 < (i5 * i6 < iMin ? i6 + 1 : i6)) {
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

    static <K, V> s1<K, V, ? extends i<K, V, ?>, ?> b(r1 r1Var) {
        o oVarE = r1Var.e();
        o oVar = o.STRONG;
        if (oVarE == oVar && r1Var.f() == oVar) {
            return new s1<>(r1Var, p.a.h());
        }
        if (r1Var.e() == oVar && r1Var.f() == o.WEAK) {
            return new s1<>(r1Var, r.a.h());
        }
        o oVarE2 = r1Var.e();
        o oVar2 = o.WEAK;
        if (oVarE2 == oVar2 && r1Var.f() == oVar) {
            return new s1<>(r1Var, v.a.h());
        }
        if (r1Var.e() == oVar2 && r1Var.f() == oVar2) {
            return new s1<>(r1Var, x.a.h());
        }
        throw new AssertionError();
    }

    static int k(int i2) {
        int i3 = i2 + ((i2 << 15) ^ (-12931));
        int i4 = i3 ^ (i3 >>> 10);
        int i5 = i4 + (i4 << 3);
        int i6 = i5 ^ (i5 >>> 6);
        int i7 = i6 + (i6 << 2) + (i6 << 14);
        return i7 ^ (i7 >>> 16);
    }

    static <K, V, E extends i<K, V, E>> a0<K, V, E> m() {
        return (a0<K, V, E>) j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    m<K, V, E, S> c(int i2) {
        return this.f.a(this, i2);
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
        return l(iE).c(obj, iE);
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
                    E next = atomicReferenceArray.get(r13);
                    while (next != null) {
                        V vL = mVar.l(next);
                        boolean z3 = z2;
                        if (vL != null && n().d(obj, vL)) {
                            return true;
                        }
                        next = next.getNext();
                        z2 = z3;
                    }
                }
                j3 += (long) mVar.c;
                z2 = z2;
            }
            boolean z4 = z2;
            if (j3 == j2) {
                return z4;
            }
            i2++;
            j2 = j3;
            z2 = z4;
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
        return k(this.e.e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.i;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.i = gVar;
        return gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return l(iE).h(obj, iE);
    }

    final m<K, V, E, S>[] h(int i2) {
        return new m[i2];
    }

    void i(E e2) {
        int hash = e2.getHash();
        l(hash).u(e2, hash);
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

    /* JADX WARN: Multi-variable type inference failed */
    void j(a0<K, V, E> a0Var) {
        i iVarB = a0Var.b();
        int hash = iVarB.getHash();
        l(hash).v(iVarB.getKey(), hash, a0Var);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.g;
        if (set != null) {
            return set;
        }
        l lVar = new l();
        this.g = lVar;
        return lVar;
    }

    m<K, V, E, S> l(int i2) {
        return this.c[this.a & (i2 >>> this.b)];
    }

    com.google.common.base.i<Object> n() {
        return this.f.e().defaultEquivalence();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k2, V v2) {
        com.google.common.base.s.s(k2);
        com.google.common.base.s.s(v2);
        int iE = e(k2);
        return l(iE).t(k2, iE, v2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k2, V v2) {
        com.google.common.base.s.s(k2);
        com.google.common.base.s.s(v2);
        int iE = e(k2);
        return l(iE).t(k2, iE, v2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return l(iE).w(obj, iE);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k2, V v2, V v3) {
        com.google.common.base.s.s(k2);
        com.google.common.base.s.s(v3);
        if (v2 == null) {
            return false;
        }
        int iE = e(k2);
        return l(iE).A(k2, iE, v2, v3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j2 = 0;
        for (m<K, V, E, S> mVar : this.c) {
            j2 += (long) mVar.b;
        }
        return com.google.common.primitives.g.o(j2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.h;
        if (collection != null) {
            return collection;
        }
        u uVar = new u();
        this.h = uVar;
        return uVar;
    }

    Object writeReplace() {
        return new n(this.f.c(), this.f.e(), this.e, this.f.e().defaultEquivalence(), this.d, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iE = e(obj);
        return l(iE).x(obj, iE, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k2, V v2) {
        com.google.common.base.s.s(k2);
        com.google.common.base.s.s(v2);
        int iE = e(k2);
        return l(iE).z(k2, iE, v2);
    }
}
